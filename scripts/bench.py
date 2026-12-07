#!/usr/bin/env python3
"""Bir yil yechimlarining turli tillardagi tezligini o'lchaydi.

Har bir (kun, til) juftligi uchun butun jarayonning ishlash vaqti (ishga tushish bilan birga)
bir necha marta o'lchanadi va mediana olinadi. Tillar javoblari bir-biriga mos kelishi ham
tekshiriladi. Puzzle input'lar <yil>/java/src/inputs/ da bo'lishi kerak.

Ishga tushirish:  python3 scripts/bench.py [yil]      (yil berilmasa 2015)
Natija:           2015: BENCHMARKS.md va assets/benchmark.svg
                  boshqa yil: <yil>/BENCHMARKS.md va assets/benchmark-<yil>.svg
"""
import math
import os
import platform
import re
import shutil
import statistics
import subprocess
import sys
import tempfile
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
NAME = sys.argv[1] if len(sys.argv) > 1 else "2015"
YEAR = ROOT / NAME
# faqat shu yilda ishga tushiruvchisi bor tillar o'lchanadi
ENTRY = {"Rust": "rust/Cargo.toml", "Go": "go/main.go", "Java": "java/src/Main.java",
         "Python": "python/main.py", "JavaScript": "javascript/main.js"}
LANGS = [lang for lang, path in ENTRY.items() if (YEAR / path).exists()]
# Rust ba'zi kunlarda "x,y" javobini bitta songa jamlaydi: (yil, kun) -> ko'paytiruvchi
PACKED = {("2026", 6): 1000, ("2026", 7): 1_000_000}
COLORS = {"Rust": "#dea584", "Go": "#00add8", "Java": "#ed8b00", "Python": "#4b8bbe", "JavaScript": "#f1e05a"}
RUNS = 3 if NAME == "2015" else 15  # qisqa yechimlarda shovqin ko'p, ko'proq o'lchaymiz


def tool(name: str) -> str:
    java_home = os.environ.get("JAVA_HOME")
    if java_home and (Path(java_home) / "bin" / name).exists():
        return str(Path(java_home) / "bin" / name)
    return shutil.which(name) or sys.exit(f"{name} topilmadi")


def build(tmp: Path) -> dict:
    # (buyruq, ishchi papka, kun stdin orqali beriladimi)
    runners = {}
    if "Rust" in LANGS:
        subprocess.run([tool("cargo"), "build", "-q", "--release", "--target-dir", str(tmp / "rust")],
                       cwd=YEAR / "rust", check=True)
        rust_bin = next(p for p in (tmp / "rust" / "release").iterdir()
                        if p.is_file() and os.access(p, os.X_OK) and not p.suffix)
        runners["Rust"] = ([str(rust_bin)], YEAR / "rust", False)
    if "Go" in LANGS:
        subprocess.run([tool("go"), "build", "-o", str(tmp / "go-aoc"), "."], cwd=YEAR / "go", check=True)
        runners["Go"] = ([str(tmp / "go-aoc")], YEAR / "go", False)
    if "Java" in LANGS:
        classes = tmp / "java"
        sources = [str(p) for p in (YEAR / "java" / "src").rglob("*.java")]
        subprocess.run([tool("javac"), "-encoding", "UTF-8", "-d", str(classes), *sources], check=True)
        runners["Java"] = ([tool("java"), "-cp", str(classes), "Main"], YEAR / "java", True)
    if "Python" in LANGS:
        runners["Python"] = ([sys.executable, "-B", "main.py"], YEAR / "python", False)
    if "JavaScript" in LANGS:
        runners["JavaScript"] = ([tool("node"), "main.js"], YEAR / "javascript", False)
    return runners


def measure(runner, day: int):
    command, cwd, via_stdin = runner
    times, output = [], ""
    for _ in range(RUNS):
        start = time.perf_counter()
        done = subprocess.run(command if via_stdin else [*command, str(day)], cwd=cwd,
                              input=f"{day}\n", capture_output=True, text=True, timeout=600)
        times.append((time.perf_counter() - start) * 1000)
        if done.returncode:
            sys.exit(f"{command[0]} day {day}: {done.stderr[-500:]}")
        output = done.stdout
    answers = tuple(m.strip() for m in re.findall(r"(?:Part ?[12]|PART-[12])\s*:\s*(.+)", output))
    return statistics.median(times), answers


def chart(results: dict, days: list) -> str:
    width, left, top, plot_h = 960, 70, 90, 320
    plot_w = width - left - 20
    peak = max(results[l][d] for l in LANGS for d in days)
    low, high = 0, math.ceil(math.log10(peak))
    y = lambda ms: top + plot_h - (math.log10(max(ms, 1)) - low) / (high - low) * plot_h
    mono = "ui-monospace,SFMono-Regular,Menlo,Consolas,monospace"
    out = [f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 {width} 460" width="{width}" height="460" font-family="{mono}">',
           f'<rect width="{width}" height="460" rx="16" fill="#0b1026"/>',
           f'<text x="24" y="34" font-size="20" font-weight="700" fill="#fff">Advent of Code {NAME}: ishlash vaqti (ms, logarifmik shkala)</text>']
    for i, lang in enumerate(LANGS):
        out.append(f'<rect x="{24 + i * 110}" y="50" width="14" height="14" rx="3" fill="{COLORS[lang]}"/>'
                   f'<text x="{44 + i * 110}" y="62" font-size="13" fill="#cbd5e1">{lang}</text>')
    for power in range(low, high + 1):
        gy = y(10 ** power)
        out.append(f'<line x1="{left}" x2="{width - 20}" y1="{gy:.1f}" y2="{gy:.1f}" stroke="#ffffff22"/>'
                   f'<text x="{left - 8}" y="{gy + 4:.1f}" text-anchor="end" font-size="12" fill="#94a3b8">{10 ** power:,}</text>')
    group = plot_w / len(days)
    bar = group * .8 / len(LANGS)
    for i, day in enumerate(days):
        x0 = left + i * group + group * .1
        for j, lang in enumerate(LANGS):
            ms = results[lang][day]
            out.append(f'<rect x="{x0 + j * bar:.1f}" y="{y(ms):.1f}" width="{bar - 1:.1f}" height="{top + plot_h - y(ms):.1f}" '
                       f'fill="{COLORS[lang]}"><title>{day}-kun {lang}: {ms:.0f} ms</title></rect>')
            if len(days) <= 5:  # kam kun bo'lsa, ustun ustiga qiymat sig'adi
                out.append(f'<text x="{x0 + j * bar + bar / 2:.1f}" y="{y(ms) - 6:.1f}" text-anchor="middle" font-size="12" fill="#fff">{ms:.0f}</text>')
        out.append(f'<text x="{x0 + group * .4:.1f}" y="{top + plot_h + 18}" text-anchor="middle" font-size="12" fill="#cbd5e1">{day}</text>')
    out.append(f'<text x="{width / 2}" y="448" text-anchor="middle" font-size="12" fill="#94a3b8">kun</text></svg>')
    return "\n".join(out)


def main() -> None:
    days = sorted(int(p.stem[3:]) for p in (YEAR / "python").glob("day*.py"))
    if NAME != "2015":  # yechilgan kun belgisi: xulosa yozilgan (shablon kunlar o'lchanmaydi)
        days = [d for d in days if (YEAR / "xulosa" / f"day{d}.md").exists()]
    missing = [d for d in days if not (YEAR / "java" / "src" / "inputs" / f"input{d}.txt").exists()]
    if missing:
        sys.exit(f"input yo'q: {missing}")
    results = {lang: {} for lang in LANGS}
    mismatches = []
    with tempfile.TemporaryDirectory() as tmp:
        runners = build(Path(tmp))
        for day in days:
            answers = {}
            for lang in LANGS:
                results[lang][day], answers[lang] = measure(runners[lang], day)
                factor = PACKED.get((NAME, day))
                if factor:
                    answers[lang] = tuple(
                        str(int(a.split(",")[0]) * factor + int(a.split(",")[1])) if "," in a else a
                        for a in answers[lang])
                print(f"day {day:2} {lang:10} {results[lang][day]:9.1f} ms  {answers[lang]}", flush=True)
            if len(set(answers.values())) != 1 or len(answers["Rust"]) != 2:
                mismatches.append((day, answers))
    old = NAME == "2015"
    svg = "benchmark.svg" if old else f"benchmark-{NAME}.svg"
    up = "" if old else "../"
    (ROOT / "assets" / svg).write_text(chart(results, days))
    totals = {lang: sum(results[lang].values()) for lang in LANGS}
    fastest = min(totals.values())
    md = [f"# ⏱ Tezlik solishtiruvi ({NAME})", "", f"[🏠 Bosh sahifa]({up}README.md)" + ("" if old else " · [📅 Yil sahifasi](README.md)"), "",
          f'<img src="{up}assets/{svg}" alt="{NAME}-yil kunlari bo\'yicha tillar tezligi" width="100%">', "",
          "## Jami", "", "| Til | Jami vaqt | Eng tez tilga nisbatan |", "|---|--:|--:|"]
    md += [f"| {l} | {totals[l]:,.0f} ms | {totals[l] / fastest:.1f}× |" for l in sorted(LANGS, key=totals.get)]
    md += ["", "## Kunlar bo'yicha (ms)", "", "| Kun | " + " | ".join(LANGS) + " |", "|:-:|" + "--:|" * len(LANGS)]
    for day in days:
        best = min(results[l][day] for l in LANGS)
        cells = [f"**{results[l][day]:,.0f}**" if results[l][day] == best else f"{results[l][day]:,.0f}" for l in LANGS]
        md.append(f"| [{day}]({'2015' if old else f'xulosa/day{day}.md'}) | " + " | ".join(cells) + " |")
    md += ["", "## Qanday o'lchandi", "",
           f"- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. {RUNS} marta o'lchab, mediana olingan.",
           "- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator" + (", JavaScript (Node.js)." if "JavaScript" in LANGS else "."),
           f"- Kompyuter: {platform.system()} {platform.machine()}.",
           "- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.",
           "- Java'ning 4-kundagi katta vaqti asosan MD5 baytlarini har safar `String.format` bilan satrga aylantirishdan." if old else
           "- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.",
           f"- Qayta o'lchash: `python3 scripts/bench.py{'' if old else ' ' + NAME}`.", ""]
    ((ROOT if old else YEAR) / "BENCHMARKS.md").write_text("\n".join(md))
    print("jami:", {l: round(v) for l, v in totals.items()})
    print("javoblar mos emas:" if mismatches else "barcha tillarda javoblar mos", mismatches or "")


if __name__ == "__main__":
    main()
