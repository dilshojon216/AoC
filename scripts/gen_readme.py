#!/usr/bin/env python3
"""README sahifalari va SVG bannerlarni yaratadi.

Yangi kun yechilganda DAYS lug'atiga bitta qator qo'shing va ishga tushiring:
    python3 scripts/gen_readme.py
"""
import random, subprocess
from pathlib import Path

R = Path(__file__).resolve().parents[1]
# git kuzatayotgan va hali qo'shilmagan (lekin ignore qilinmagan) fayllar
tracked = set(subprocess.check_output(["git", "ls-files", "--cached", "--others", "--exclude-standard"], text=True, cwd=R).splitlines())
SITE = "https://dilshojon216.github.io/AoC"
REPO = "https://github.com/dilshojon216/AoC"

def demo(y, d):
    return f"{SITE}/{y}/day{d}.html" if (R / f"docs/{y}/day{d}.html").exists() else None

# maqolalar: <yil>/maqola/day<N>.md -> scripts/gen_maqola.py -> docs/<yil>/maqola/day<N>.html
def article(y, d):
    return f"{SITE}/{y}/maqola/day{d}.html" if (R / f"{y}/maqola/day{d}.md").exists() else None
def articles(y):
    return sum(1 for d in range(1, size(y) + 1) if article(y, d))
def articles_index(y):
    return f"{SITE}/{y}/maqola/index.html"

# (nomi, yulduzlar, asosiy g'oya)
DAYS = {
 2015: [
  ("Not Quite Lisp",2,"Qavslarni sanash, birinchi marta -1 qavatga tushish"),
  ("I Was Told There Would Be No Math",2,"Quti sirti va lenta uzunligi formulalari"),
  ("Perfectly Spherical Houses in a Vacuum",2,"Tashrif buyurilgan koordinatalar to'plami"),
  ("The Ideal Stocking Stuffer",2,"MD5 xeshini brute force qilish"),
  ("Doesn't He Have Intern-Elves For This?",2,"Satr qoidalari: takrorlar va taqiqlangan juftliklar"),
  ("Probably a Fire Hazard",2,"1000×1000 chiroqlar to'ri"),
  ("Some Assembly Required",2,"Mantiqiy sxema: rekursiya + memoizatsiya"),
  ("Matchsticks",2,"Escape belgilar uzunligini hisoblash"),
  ("All in a Single Night",2,"Barcha marshrutlar permutatsiyasi"),
  ("Elves Look, Elves Say",2,"Look-and-say ketma-ketligi"),
  ("Corporate Policy",2,"Parolni oshirib borish va qoidalarga tekshirish"),
  ("JSAbacusFramework.io",2,"JSON'ni rekursiv aylanib, sonlarni yig'ish"),
  ("Knights of the Dinner Table",2,"Davra stoli: permutatsiyalar"),
  ("Reindeer Olympics",2,"Davriy harakat: 1-qism formula, 2-qism simulyatsiya"),
  ("Science for Hungry People",2,"100 qoshiqning barcha taqsimotlari"),
  ("Aunt Sue",2,"Taqqoslash qoidasini funksiya sifatida uzatish"),
  ("No Such Thing as Too Much",2,"Rekursiya: idishni olamiz yoki olmaymiz"),
  ("Like a GIF For Your Yard",2,"Conway'ning «Hayot o'yini»"),
  ("Medicine for Rudolph",2,"CYK parsing bilan eng kam qadam"),
  ("Infinite Elves and Infinite Houses",2,"Sieve: elflarni uylarga yurgizish"),
  ("RPG Simulator 20XX",2,"Barcha jihoz to'plamlarini sinash"),
  ("Wizard Simulator 20XX",2,"Dijkstra: eng kam mana bilan g'alaba"),
  ("Opening the Turing Lock",2,"Kichik interpretator va Collatz sikli"),
  ("It Hangs in the Balance",2,"Teng guruhlarga bo'lish: kombinatsiyalar"),
  ("Let It Snow",2,"Diagonal indeks va tez daraja ko'tarish"),
 ],
 2016: [
  ("No Time for a Taxicab",2,"Yo'nalish jadvali, Manhattan masofasi, tashriflar to'plami"),
  ("Bathroom Security",2,"Panelni rasm qilib yozish, chegara tekshiruvi"),
 ],
 2024: [
  ("Historian Hysteria",2,"Ikki ro'yxatni saralab solishtirish"),
  ("Red-Nosed Reports",2,"Monotonlik tekshiruvi, bitta elementni olib tashlash"),
  ("Mull It Over",2,"Regex bilan buyruqlarni ajratish"),
  ("Ceres Search",2,"Harflar to'rida so'z qidirish"),
  ("Print Queue",2,"Tartib qoidalari va topologik saralash"),
  ("Guard Gallivant",2,"Yurishni simulyatsiya qilish va halqani aniqlash"),
 ],
 2025: [
  ("Secret Entrance",2,"100 ta raqamli doiraviy qulf: modul arifmetikasi"),
  ("Gift Shop",2,"Takrorlanuvchi naqshli ID'larni topish"),
  ("Lobby",2,"Greedy: tartibni saqlab eng katta k xonali son"),
 ],
 2026: [
  ("Dusty Shed",2,"Chastotalarni sanash (HashMap / Counter)"),
  ("Fulminating Farmland",2,"Siklik masofa va greedy tartiblash"),
  ("Foggy Forest",2,"To'rdagi kvadratlar, vektorni 90° burish"),
  ("Perilous Pier",2,"Joker belgili satrning eng qisqa davri"),
  ("Rhythmic Factory",2,"Holatlar grafida BFS, ekran chegarasi"),
  ("Obscured Airfield",2,"Setka grafi: burchaklardan BFS va koordinatalash"),
  ("Lava Flows",2,"Bog'liqliklarni tarqatish va Gauss-Jordan (mod p)"),
  ("Word Pass",2,"Uchburchak sonlar: harfni qurmasdan orqaga kuzatish"),
  ("Peaceful Parlor",2,"Cheklovlarni tarqatish: simlarni yagona halqaga tiklash"),
  ("Icy Expanse",2,"Tayinlash (bitmask DP) va juftlik bahosi bilan A*"),
  ("Sprawling Warehouse",2,"Dasturni teskari yurgizish: oraliqlar to'plami"),
  ("Unfathomable Workshop",2,"Rekursiv xonalar: eshiklar orasidagi masofalar jadvali"),
 ],
}
YEARS = list(range(2015, 2027))
size = lambda y: 12 if y >= 2025 else 25
LANGS = ["Java", "Python", "Go", "Rust", "JavaScript"]

def files(y, d):
    c = {"Java": [f"java/src/day{d}/Day{d}.java"], "Python": [f"python/day{d}.py"],
         "Go": [f"go/days/day{d}.go"], "Rust": [f"rust/src/days/day{d}.rs"],
         "JavaScript": [f"javascript/day{d}/part_one.js", f"javascript/day{d}/part_two.js"]}
    out = {}
    for lang, paths in c.items():
        hit = [p for p in paths if f"{y}/{p}" in tracked]
        if hit: out[lang] = hit
    return out

def stars(y): return sum(s for _, s, _ in DAYS.get(y, []))
def total(y): return size(y) * 2
def bar(n, m, w=20):
    f = round(n / m * w)
    return "█" * f + "░" * (w - f)

def calendar(y, prefix=""):
    solved = DAYS.get(y, [])
    cells = []
    for d in range(1, size(y) + 1):
        s = solved[d-1][1] if d <= len(solved) else 0
        mark = {2: "⭐⭐", 1: "⭐", 0: "·"}[s]
        cells.append(f"**{d}**<br>{mark}")
    cols = 6 if size(y) == 12 else 7
    rows = [cells[i:i+cols] for i in range(0, len(cells), cols)]
    out = ["|" + " |" * cols, "|" + ":-:|" * cols]
    for r in rows:
        out.append("| " + " | ".join(r + [""] * (cols - len(r))) + " |")
    return "\n".join(out)

def nav(y):
    parts = []
    if y > YEARS[0]: parts.append(f"[← {y-1}](../{y-1})")
    parts.append("[🏠 Bosh sahifa](../README.md)")
    if y < YEARS[-1]: parts.append(f"[{y+1} →](../{y+1})")
    return " · ".join(parts)

def run_block(y):
    langs = {l for d in range(1, len(DAYS[y]) + 1) for l in files(y, d)}
    n = len(DAYS[y])
    out = ["```bash", f"cd {y}", ""]
    runner = f"python3 python/main.py {n}" if f"{y}/python/main.py" in tracked else f"python3 python/day{n}.py"
    if "Python" in langs: out += ["# Python", runner, ""]
    if "Go" in langs: out += ["# Go", f"(cd go && go run . {n})", ""]
    if "Rust" in langs: out += ["# Rust", f"(cd rust && cargo run --release -- {n})", ""]
    if "JavaScript" in files(y, n): out += ["# JavaScript (Node.js)", f"node javascript/day{n}/part_one.js", f"node javascript/day{n}/part_two.js", ""]
    if "Java" in langs: out += ["# Java" + (" (JDK 21+)" if y != 2024 else ""), "cd java", "javac -d out $(find src -name '*.java')", f"echo {n} | java -cp out Main", ""]
    out[-1] = "```"
    return "\n".join(out)

# ---------- yil bannerlari (taqvim bilan) ----------
MONO = "ui-monospace,SFMono-Regular,Menlo,Consolas,monospace"
THEME = {  # (osmon tepa, osmon past, urg'u rangi)
 2015: ("#0b1026", "#1e3a5f", "#7dd3fc"), 2016: ("#1a1033", "#3b2566", "#c4b5fd"), 2017: ("#04221f", "#0f4c45", "#5eead4"),
 2018: ("#241104", "#5a2d0c", "#fdba74"), 2019: ("#05081f", "#141c52", "#a5b4fc"), 2020: ("#062016", "#14532d", "#86efac"),
 2021: ("#031c2b", "#0b4a6f", "#67e8f9"), 2022: ("#1f1503", "#4d3a0a", "#fde047"), 2023: ("#0f172a", "#334155", "#e2e8f0"),
 2024: ("#2a0a12", "#6b1d2e", "#fda4af"), 2025: ("#170b2e", "#4c1d6b", "#f0abfc"), 2026: ("#071a2e", "#0f5132", "#9fe0b0"),
}
def year_svg(y):
    top, low, acc = THEME[y]
    n, st, tt = size(y), stars(y), total(y)
    cols = 6 if n == 12 else 9
    rows = -(-n // cols)
    cw, ch, gap = 92 if n == 12 else 64, 66 if n == 12 else 56, 10
    gw = cols * cw + (cols - 1) * gap
    W = 960; gx = (W - gw) // 2; gy = 158
    H = gy + rows * (ch + gap) + 40
    rnd = random.Random(y)
    o = [f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 {W} {H}" width="{W}" height="{H}" role="img" aria-label="Advent of Code {y}: {st} / {tt} yulduz">',
         f'<defs><linearGradient id="s" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="{top}"/><stop offset="1" stop-color="{low}"/></linearGradient></defs>',
         f'<rect width="{W}" height="{H}" rx="16" fill="url(#s)"/>']
    for _ in range(90):
        o.append(f'<circle cx="{rnd.uniform(8,W-8):.0f}" cy="{rnd.uniform(8,H-30):.0f}" r="{rnd.choice([.7,1,1.3,1.8])}" fill="#fff" opacity=".5"><animate attributeName="opacity" values=".1;.8;.1" dur="{rnd.uniform(2,5):.1f}s" repeatCount="indefinite"/></circle>')
    o.append(f'<path d="M0 {H-22} Q240 {H-44} 480 {H-22} T960 {H-30} V{H-16} Q960 {H} 944 {H} H16 Q0 {H} 0 {H-16} Z" fill="#e8eef7"/>')
    o += [f'<text x="{gx}" y="78" font-family="{MONO}" font-size="60" font-weight="700" fill="#fff">{y}</text>',
          f'<text x="{gx}" y="108" font-family="{MONO}" font-size="18" fill="{acc}">Advent of Code</text>',
          f'<text x="{gx+gw}" y="72" text-anchor="end" font-family="{MONO}" font-size="34" font-weight="700" fill="#ffd54a">★ {st} / {tt}</text>',
          f'<text x="{gx+gw}" y="102" text-anchor="end" font-family="{MONO}" font-size="16" fill="{acc}">{"hali boshlanmagan" if not st else f"{len(DAYS[y])} / {n} kun"}</text>',
          f'<rect x="{gx}" y="126" width="{gw}" height="10" rx="5" fill="#ffffff" opacity=".15"/>']
    if st: o.append(f'<rect x="{gx}" y="126" width="{max(10, gw*st/tt):.0f}" height="10" rx="5" fill="#ffd54a"/>')
    solved = DAYS.get(y, [])
    for d in range(1, n + 1):
        k = solved[d-1][1] if d <= len(solved) else 0
        x = gx + (d-1) % cols * (cw + gap); yy = gy + (d-1) // cols * (ch + gap)
        if k == 2: fill, op, stroke = "#16a34a", ".9", "#86efac"
        elif k == 1: fill, op, stroke = "#a16207", ".9", "#fde047"
        else: fill, op, stroke = "#ffffff", ".07", "#ffffff55"
        o.append(f'<rect x="{x}" y="{yy}" width="{cw}" height="{ch}" rx="9" fill="{fill}" fill-opacity="{op}" stroke="{stroke}" stroke-width="1.5"{"" if k else " stroke-dasharray=\"4 4\""}/>')
        o.append(f'<text x="{x+cw/2}" y="{yy+(28 if k else ch/2+7)}" text-anchor="middle" font-family="{MONO}" font-size="20" font-weight="700" fill="#fff" opacity="{1 if k else .45}">{d}</text>')
        if k: o.append(f'<text x="{x+cw/2}" y="{yy+ch-10}" text-anchor="middle" font-size="16" fill="#ffd54a">{"★"*k}{"☆"*(2-k)}</text>')
    o.append("</svg>")
    return "\n".join(o)

(R / "assets").mkdir(exist_ok=True)
for y in YEARS:
    (R / f"assets/{y}.svg").write_text(year_svg(y))

BADGE = {"Java": ("ED8B00", "openjdk"), "Python": ("3776AB", "python"), "Go": ("00ADD8", "go"), "Rust": ("000000", "rust"), "JavaScript": ("B8A000", "javascript")}
def shield(text, color, logo=None, style="flat-square"):
    extra = f"&logo={logo}&logoColor=white" if logo else ""
    return f"https://img.shields.io/badge/{text}-{color}?style={style}{extra}"
def lang_badge(lang, href):
    c, l = BADGE[lang]
    return f'<a href="{href}"><img src="{shield(lang, c, l)}" alt="{lang}"></a>'

def navbar(y):
    parts = []
    if y > YEARS[0]: parts.append(f'<a href="../{y-1}">⬅️ {y-1}</a>')
    parts.append('<a href="../README.md">🏠 Bosh sahifa</a>')
    if y < YEARS[-1]: parts.append(f'<a href="../{y+1}">{y+1} ➡️</a>')
    return '<p align="center">' + " &nbsp;·&nbsp; ".join(parts) + "</p>"

for y in YEARS:
    st, tt = stars(y), total(y)
    md = [navbar(y), "", f'<p align="center"><img src="../assets/{y}.svg" alt="Advent of Code {y}: {st} / {tt} yulduz" width="100%"></p>', ""]
    if y not in DAYS:
        md += ['<h3 align="center">🌱 Bu yil hali boshlanmagan</h3>', "",
               f'<p align="center"><a href="https://adventofcode.com/{y}"><img src="{shield("Masalalarni_ochish", "16a34a", style="for-the-badge")}" alt="Masalalarni ochish"></a></p>', ""]
    else:
        n = len(DAYS[y])
        langs = [l for l in LANGS if any(l in files(y, d) for d in range(1, n+1))]
        full = sum(1 for _, k, _ in DAYS[y] if k == 2)
        top_badges = [f'<img src="{shield(f"⭐_Yulduzlar-{st}%2F{tt}", "FFC107", style="for-the-badge")}" alt="Yulduzlar">',
                      f'<img src="{shield(f"To%27liq_kunlar-{full}", "16a34a", style="for-the-badge")}" alt="To\'liq kunlar">',
                      f'<img src="{shield(f"Tillar-{len(langs)}", "2563eb", style="for-the-badge")}" alt="Tillar">']
        md += ['<p align="center">' + " ".join(top_badges) + "</p>", ""]
        if articles(y):
            md += [f'<p align="center"><a href="{articles_index(y)}"><img src="{shield(f"📖_Maqolalar-{articles(y)}%2F{len(DAYS[y])}", "b86f00", style="for-the-badge")}" alt="Maqolalar"></a></p>', ""]
        md += ["## 🎁 Yechimlar", "",
               "| Kun | Masala | Holat | Kod | Xulosa | Maqola | Animatsiya |", "|:-:|---|:-:|---|:-:|:-:|:-:|"]
        for d, (name, k, idea) in enumerate(DAYS[y], 1):
            btns = [lang_badge(l, ps[0] if len(ps) == 1 else ps[0].rsplit('/', 1)[0]) for l, ps in files(y, d).items()]
            md.append(f"| **{d:02}** | **[{name}](https://adventofcode.com/{y}/day/{d})**<br><sub>{idea}</sub> | {'⭐'*k}{'☆'*(2-k)} | {' '.join(btns)} | {f'[📝 O‘qish](xulosa/day{d}.md)' if (R / f'{y}/xulosa/day{d}.md').exists() else '—'} | {f'[📖 Maqola]({article(y, d)})' if article(y, d) else '—'} | {f'[▶️ Ko‘rish]({demo(y, d)})' if demo(y, d) else '—'} |")
        md += ["", "## 🚀 Ishga tushirish", "", "<details>", "<summary><b>Buyruqlarni ko'rsatish</b></summary>", "", run_block(y), "", "</details>", "",
               "> [!NOTE]", "> Input'ni `java/src/inputs/input<N>.txt` ga saqlang (yoki `python3 scripts/fetch.py <yil> <kun>`): barcha tillar shu papkadan o'qiydi.", ""]
        if (R / f"{y}/BENCHMARKS.md").exists():
            md += ["## ⏱ Tezlik", "", f'<a href="BENCHMARKS.md"><img src="../assets/benchmark-{y}.svg" alt="{y}-yil tillar tezligi" width="100%"></a>', "", "Batafsil: [BENCHMARKS.md](BENCHMARKS.md)", ""]
        if y == 2015:
            md += ["## 📎 Qo'shimcha", "", "- 📋 [Javoblar jadvali](answers.md)", "- ⏱ [Tillar tezligi solishtiruvi](../BENCHMARKS.md)", "- 🧪 Testlar: `cd go && go test ./...` · `cd rust && cargo test`", ""]
    md += ["---", "", navbar(y), ""]
    (R / str(y) / "README.md").write_text("\n".join(md))

# ---------- banner ----------
random.seed(2015)
W, H = 1200, 320
svg = [f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 {W} {H}" width="{W}" height="{H}" role="img" aria-label="Advent of Code">',
 '<defs><linearGradient id="sky" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#0b1026"/><stop offset="1" stop-color="#1b2a4a"/></linearGradient></defs>',
 f'<rect width="{W}" height="{H}" rx="16" fill="url(#sky)"/>']
for _ in range(140):
    x, y_, r = random.uniform(8, W-8), random.uniform(8, H-70), random.choice([0.8, 1, 1.2, 1.8])
    dur = random.uniform(2, 5)
    svg.append(f'<circle cx="{x:.0f}" cy="{y_:.0f}" r="{r}" fill="#fff" opacity=".6"><animate attributeName="opacity" values=".15;.9;.15" dur="{dur:.1f}s" repeatCount="indefinite"/></circle>')
svg.append(f'<path d="M0 270 Q200 235 420 268 T850 262 T1200 255 V304 Q1200 320 1184 320 H16 Q0 320 0 304 Z" fill="#e8eef7"/>')
def tree(cx, base, s):
    for i, (w, top) in enumerate([(150, 80), (118, 125), (86, 168)]):
        yb = base - i * 52 * s
        svg.append(f'<polygon points="{cx-w*s/2:.0f},{yb:.0f} {cx+w*s/2:.0f},{yb:.0f} {cx},{yb-85*s:.0f}" fill="{["#14532d","#166534","#15803d"][i]}"/>')
    svg.append(f'<rect x="{cx-9*s:.0f}" y="{base:.0f}" width="{18*s:.0f}" height="{22*s:.0f}" fill="#6b4423"/>')
    svg.append(f'<text x="{cx}" y="{base-180*s:.0f}" font-size="{40*s:.0f}" text-anchor="middle" fill="#ffd54a">★</text>')
    for k in range(10):
        lv = k % 3; yy = base - lv*52*s - random.uniform(8, 38)*s; xx = cx + random.uniform(-30, 30)*s
        col = random.choice(["#ffd54a", "#f87171", "#60a5fa"])
        svg.append(f'<circle cx="{xx:.0f}" cy="{yy:.0f}" r="{4*s:.1f}" fill="{col}"><animate attributeName="opacity" values="1;.35;1" dur="{random.uniform(1,2.6):.1f}s" repeatCount="indefinite"/></circle>')
tree(150, 252, 1.0); tree(1050, 246, 1.05); tree(1135, 262, .6); tree(62, 268, .55)
F = "ui-monospace,SFMono-Regular,Menlo,Consolas,monospace"
total_s = sum(stars(y) for y in YEARS)
svg += [f'<text x="600" y="128" text-anchor="middle" font-family="{F}" font-size="64" font-weight="700" fill="#ffffff">Advent of Code</text>',
 f'<text x="600" y="176" text-anchor="middle" font-family="{F}" font-size="26" fill="#9fe0b0">Java · Python · Go · Rust · JavaScript</text>',
 f'<text x="600" y="218" text-anchor="middle" font-family="{F}" font-size="22" fill="#ffd54a">2015 — 2026 · ★ {total_s}</text>',
 '</svg>']
(R / "assets").mkdir(exist_ok=True)
(R / "assets/banner.svg").write_text("\n".join(svg))

# ---------- bosh sahifa ----------
all_t = sum(total(y) for y in YEARS)
def badge(label, color, logo): return f"![{label.split('-')[0]}](https://img.shields.io/badge/{label}-{color}?style=for-the-badge&logo={logo}&logoColor=white)"
md = ['<p align="center"><img src="assets/banner.svg" alt="Advent of Code: Java, Python, Go, Rust, JavaScript" width="100%"></p>', "",
 '<p align="center">', "",
 " ".join([badge("Java-21","ED8B00","openjdk"), badge("Python-3","3776AB","python"), badge("Go-1.27","00ADD8","go"), badge("Rust-stable","000000","rust"), badge("JavaScript-Node","B8A000","javascript")]),
 "", f"[![tests]({REPO}/actions/workflows/ci.yml/badge.svg)]({REPO}/actions/workflows/ci.yml)", "", "</p>", "",
 f'<p align="center"><a href="{SITE}/"><img src="https://img.shields.io/badge/▶️_Animatsiyalarni_ko%27rish-16a34a?style=for-the-badge" alt="Animatsiyalarni ko\'rish"></a></p>', "",
 "[Advent of Code](https://adventofcode.com) masalalariga yechimlarim. Bir xil masalani bir nechta tilda yechib, tillarni yonma-yon solishtiraman.", "",
 "## 📊 Umumiy holat", "", f"`{bar(total_s, all_t, 40)}` **{total_s} / {all_t}** ⭐", "",
 "| Yil | Jarayon | ⭐ | Kunlar | Maqolalar | Tillar |", "|:-:|---|:-:|:-:|:-:|---|"]
for y in reversed(YEARS):
    n = len(DAYS.get(y, []))
    langs = [l for l in LANGS if any(l in files(y, d) for d in range(1, n+1))]
    md.append(f"| [**{y}**]({y}) | `{bar(stars(y), total(y))}` | {stars(y)} / {total(y)} | {n} / {size(y)} | {f'[📖 {articles(y)}]({articles_index(y)})' if articles(y) else '—'} | {' · '.join(langs) if langs else '🌱 hali boshlanmagan'} |")
md += ["", "## 🗓 Taqvimlar", ""]
for y in sorted(DAYS, reverse=True):
    md += ["<details" + (" open" if y == 2026 else "") + ">", f"<summary><b>{y}</b> — {stars(y)} ⭐</summary>", "", f'<a href="{y}"><img src="assets/{y}.svg" alt="{y} taqvimi" width="100%"></a>', "", f"➡️ [{y}-yil sahifasi]({y})", "", "</details>", ""]
# o'lchangan har bir yil bosh sahifada o'zi paydo bo'ladi (yangisi tepada)
bench = []
for y in reversed(YEARS):
    page, svg = ("BENCHMARKS.md", "assets/benchmark.svg") if y == 2015 else (f"{y}/BENCHMARKS.md", f"assets/benchmark-{y}.svg")
    if (R / page).exists() and (R / svg).exists():
        bench += [f"### {y}", "", f'<a href="{page}"><img src="{svg}" alt="{y}-yil kunlari bo\'yicha tillar tezligi" width="100%"></a>', "", f"Batafsil: [{page}]({page})", ""]
if bench: md += ["## ⏱ Tillar tezligi", ""] + bench

# (yil, kun, fayl, asosiy g'oya): DAYS dagi har bir yildan kamida bittasi bo'lishi shart
HIGHLIGHTS = [
 (2026, 7, "2026/python/day7.py", "Gauss-Jordan (mod p)"),
 (2026, 3, "2026/rust/src/days/day3.rs", "Qiya kvadratlarni sanash"),
 (2025, 3, "2025/java/src/day3/Day3.java", "Greedy: eng katta k xonali son"),
 (2024, 5, "2024/java/src/day5/Day5.java", "Topologik saralash"),
 (2016, 1, "2016/go/days/day1.go", "Yo'nalish jadvali va tashriflar to'plami"),
 (2015, 19, "2015/go/days/day19.go", "CYK parsing"),
 (2015, 18, "2015/rust/src/days/day18.rs", "Conway'ning «Hayot o'yini»"),
 (2015, 14, "2015/python/day14.py", "Simulyatsiya o'rniga formula"),
 (2015, 7, "2015/python/day7.py", "Mantiqiy sxemani hisoblash"),
]
forgotten = set(DAYS) - {y for y, *_ in HIGHLIGHTS}
assert not forgotten, f"HIGHLIGHTS ga masala qo'shilmagan yillar: {sorted(forgotten)}"
md += ["## 💡 Qiziq masalalar", "", "| Masala | Asosiy g'oya |", "|---|---|"]
for y, d, path, idea in HIGHLIGHTS:
    assert (R / path).exists(), path
    md.append(f"| [{y} · {d} — {DAYS[y][d-1][0]}]({path}) | {idea} |")
md += ["", "## 🗂 Tuzilma", "", "```", "<yil>/", "├── README.md          yil sahifasi", "├── maqola/           maqolalar manbasi: day<N>.md", "├── xulosa/           texnik qaydlar: day<N>.md",
 "├── java/src/          Main.java, day<N>/Day<N>.java", "│   └── inputs/        input<N>.txt", "├── python/            main.py, day<N>.py",
 "├── go/                main.go, days/day<N>.go", "├── rust/              src/main.rs, src/days/day<N>.rs", "└── javascript/        day<N>/part_one.js, part_two.js", "docs/                  sayt (GitHub Pages): animatsiyalar va <yil>/maqola/", "scripts/               gen_readme.py, gen_maqola.py, bench.py", "tests/                 shartdagi misollar", "```", "",
 "Har bir yilni ishga tushirish buyruqlari o'sha yil sahifasida. README'larni yangilash: `python3 scripts/gen_readme.py`, maqolalar sahifalarini: `python3 scripts/gen_maqola.py`.", "",
 "## 🔒 Puzzle input'lar", "",
 "Advent of Code input'larni ommaga tarqatmaslikni [so'raydi](https://adventofcode.com/about#faq_copying), shuning uchun yangi input'lar repo'ga qo'shilmaydi.", ""]
(R / "README.md").write_text("\n".join(md))
print("jami", total_s, "/", all_t, {y: stars(y) for y in DAYS})
