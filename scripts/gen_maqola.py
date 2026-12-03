#!/usr/bin/env python3
"""<yil>/maqola/day<N>.md maqolalarini docs/<yil>/maqola/day<N>.html sahifalariga aylantiradi.

Dizayn animatsiya sahifalari (docs/<yil>/day<N>.html) bilan bir xil: IBM Plex, amber/koʻk.
Maqola ichida `<!-- animatsiya -->` qatori shu kunning animatsiyasi bilan almashtiriladi.

Talab:   pip install markdown pygments
Ishlash: python3 scripts/gen_maqola.py            # barcha yillar
         python3 scripts/gen_maqola.py 2015 1     # bitta maqola
"""
import html
import math
import re
import sys
from pathlib import Path

import markdown
from pygments.formatters import HtmlFormatter

ROOT = Path(__file__).resolve().parents[1]
REPO = "https://github.com/dilshojon216/AoC/tree/main"
WORDS_PER_MIN = 180  # oʻzbekcha texnik matn uchun


def split_frontmatter(text: str) -> tuple[dict, str]:
    meta = {}
    if text.startswith("---\n"):
        head, text = text[4:].split("\n---\n", 1)
        for line in head.splitlines():
            key, _, value = line.partition(":")
            meta[key.strip()] = value.strip().strip('"')
    return meta, text


def body_html(md_text: str, year: int, day: int) -> str:
    # Sarlavha va undan keyingi havolalar qatori shablonning oʻzida chiziladi
    md_text = re.sub(r"\A\s*# .*\n(\s*\*.*\*\n)?(\s*\[▶️.*\n)?\s*(---\n)?", "", md_text)
    embed = (
        f'<figure class="anim"><iframe src="../day{day}.html" loading="lazy" '
        f'title="{year} · {day}-kun animatsiyasi"></iframe>'
        f'<figcaption>Animatsiya: <a href="../day{day}.html">toʻliq ekranda ochish ↗</a></figcaption></figure>'
    )
    md_text = md_text.replace("<!-- animatsiya -->", embed)
    return markdown.markdown(
        md_text,
        extensions=["fenced_code", "tables", "codehilite", "sane_lists"],
        extension_configs={"codehilite": {"guess_lang": False, "css_class": "hl"}},
    )


def render(path: Path, prev_day: int | None, next_day: int | None) -> str:
    year, day = int(path.parts[-3]), int(re.search(r"\d+", path.stem).group())
    meta, md_text = split_frontmatter(path.read_text(encoding="utf-8"))
    words = len(re.sub(r"```.*?```", "", md_text, flags=re.S).split())
    minutes = max(1, math.ceil(words / WORDS_PER_MIN))
    title = html.escape(meta.get("title", f"{day}-kun"))
    series = html.escape(meta.get("seriya", f"Advent of Code {year}"))
    tags = [t.strip() for t in meta.get("tags", "").strip("[]").split(",") if t.strip()]
    nav = []
    if prev_day:
        nav.append(f'<a class="prev" href="day{prev_day}.html"><small>Oldingi</small>{prev_day}-kun</a>')
    if next_day:
        nav.append(f'<a class="next" href="day{next_day}.html"><small>Keyingi</small>{next_day}-kun</a>')
    code_css = HtmlFormatter(style="friendly").get_style_defs(".hl")
    code_css_dark = HtmlFormatter(style="monokai").get_style_defs(":root[data-theme=dark] .hl")
    return TEMPLATE.format(
        title=title, series=series, year=year, day=day, minutes=minutes,
        date=html.escape(meta.get("date", "")),
        tags="".join(f"<span>#{html.escape(t)}</span>" for t in tags),
        body=body_html(md_text, year, day), nav="".join(nav), repo=f"{REPO}/{year}",
        code_css=code_css, code_css_dark=code_css_dark,
    )


def build(year: int, only_day: int | None = None) -> None:
    src = ROOT / str(year) / "maqola"
    days = sorted(int(re.search(r"\d+", p.stem).group()) for p in src.glob("day*.md"))
    out = ROOT / "docs" / str(year) / "maqola"
    out.mkdir(parents=True, exist_ok=True)
    for i, d in enumerate(days):
        if only_day and d != only_day:
            continue
        prev_day = days[i - 1] if i > 0 else None
        next_day = days[i + 1] if i + 1 < len(days) else None
        page = render(src / f"day{d}.md", prev_day, next_day)
        (out / f"day{d}.html").write_text(page, encoding="utf-8")
        print(f"docs/{year}/maqola/day{d}.html")
    build_list(year, src, days, out)
    link_from_home(year, len(days))


def build_list(year: int, src: Path, days: list[int], out: Path) -> None:
    """docs/<yil>/maqola/index.html — yilning barcha maqolalari roʻyxati."""
    items = []
    for d in days:
        meta, md_text = split_frontmatter((src / f"day{d}.md").read_text(encoding="utf-8"))
        words = len(re.sub(r"```.*?```", "", md_text, flags=re.S).split())
        minutes = max(1, math.ceil(words / WORDS_PER_MIN))
        items.append(
            f'<a class="item" href="day{d}.html"><span class="n">{d:02d}</span>'
            f'<span><b>{html.escape(meta.get("title", f"{d}-kun"))}</b>'
            f'<small>{minutes} daqiqa oʻqish · {html.escape(meta.get("date", ""))}</small></span></a>'
        )
    (out / "index.html").write_text(
        LIST_TEMPLATE.format(year=year, count=len(days), items="".join(items)), encoding="utf-8"
    )
    print(f"docs/{year}/maqola/index.html")


def link_from_home(year: int, count: int) -> None:
    """Bosh sahifadagi yil sarlavhasiga maqolalar havolasini qoʻyadi (qayta ishlatilsa yangilaydi)."""
    home = ROOT / "docs" / "index.html"
    if not home.exists():
        return
    text = home.read_text(encoding="utf-8")
    link = (f'<a class="maqola-link" href="{year}/maqola/index.html" '
            f'style="margin-left:12px;font-size:.6em;color:#ffd54a">📝 Maqolalar ({count})</a>')
    text = re.sub(rf'<a class="maqola-link" href="{year}/maqola/index.html"[^>]*>.*?</a>', "", text)
    text, n = re.subn(rf"(<h2>{year} <small>[^<]*</small>)", rf"\1{link}", text, count=1)
    if n:
        home.write_text(text, encoding="utf-8")
        print("docs/index.html")


TEMPLATE = """<!doctype html>
<html lang="uz">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>{title} · AoC {year}</title>
<meta name="description" content="{series} — {day}-kun">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;800&family=Source+Serif+4:ital,opsz,wght@0,8..60,400;0,8..60,600;1,8..60,400&family=IBM+Plex+Mono:wght@400;600&display=swap">
<style>
:root {{
  --bg: #f6f8f9; --ink: #1b2328; --muted: #5b6871; --line: #d5dce1; --panel: #eceff2;
  --amber: #b86f00; --amber-soft: #f3dfbf; --cold: #2d6c8c;
  /* IBM Plex Serif oʻzbekcha ʻ ni keng boʻshliq bilan chizadi, shuning uchun Source Serif 4 */
  --display: "Inter", system-ui, sans-serif;
  --sans: "Inter", system-ui, sans-serif;
  --serif: "Source Serif 4", Georgia, serif;
  --mono: "IBM Plex Mono", ui-monospace, Menlo, monospace;
}}
:root[data-theme=dark] {{
  --bg: #13181c; --ink: #e5eaed; --muted: #93a1aa; --line: #2b353c; --panel: #1b2227;
  --amber: #f0a83a; --amber-soft: #3a2d17; --cold: #6db2d3; color-scheme: dark;
}}
* {{ box-sizing: border-box; }}
html {{ scroll-behavior: smooth; }}
body {{ margin: 0; background: var(--bg); color: var(--ink); font: 21px/1.7 var(--serif); }}
#progress {{ position: fixed; top: 0; left: 0; height: 3px; width: 0; background: var(--amber); z-index: 9; }}
header.top {{ display: flex; justify-content: space-between; align-items: center;
  max-width: 980px; margin: 0 auto; padding: 18px 24px; font: 600 14px var(--sans); }}
header.top a {{ color: var(--ink); text-decoration: none; letter-spacing: .04em; }}
button.theme {{ background: none; border: 1px solid var(--line); border-radius: 99px; color: var(--ink);
  padding: 6px 12px; font: 13px var(--sans); cursor: pointer; }}
main {{ max-width: 700px; margin: 0 auto; padding: 24px 24px 80px; }}
.kicker {{ font: 600 13px var(--sans); color: var(--amber); text-transform: uppercase; letter-spacing: .12em; }}
h1.title {{ font: 800 clamp(38px, 6.5vw, 58px)/1.1 var(--display); margin: 14px 0 18px; letter-spacing: -.02em; }}
.meta {{ display: flex; flex-wrap: wrap; gap: 6px 16px; font: 14px var(--sans); color: var(--muted);
  padding-bottom: 22px; border-bottom: 1px solid var(--line); margin-bottom: 36px; }}
.meta a {{ color: var(--cold); }}
article h2 {{ font: 600 29px/1.25 var(--sans); margin: 56px 0 14px; letter-spacing: -.01em; }}
article h3 {{ font: 600 22px/1.3 var(--sans); margin: 36px 0 10px; }}
article p, article li {{ margin: 0 0 22px; }}
article li {{ margin-bottom: 8px; }}
article a {{ color: var(--cold); text-underline-offset: 3px; }}
article strong {{ font-weight: 600; }}
article hr {{ border: 0; text-align: center; margin: 48px 0; }}
article hr::after {{ content: "· · ·"; color: var(--muted); letter-spacing: .6em; font-size: 22px; }}
article code {{ font: .82em var(--mono); background: var(--panel); padding: 2px 6px; border-radius: 4px; }}
.hl {{ background: var(--panel) !important; border-radius: 10px; margin: 0 -24px 26px; padding: 2px 24px;
  border-left: 3px solid var(--amber); overflow-x: auto; }}
.hl pre {{ margin: 16px 0; font: 15px/1.6 var(--mono); }}
.hl code {{ background: none; padding: 0; font-size: inherit; }}
table {{ width: 100%; border-collapse: collapse; font: 16px var(--sans); margin: 0 0 26px; }}
th, td {{ text-align: left; padding: 10px 12px; border-bottom: 1px solid var(--line); }}
th {{ color: var(--muted); font-weight: 600; font-size: 13px; text-transform: uppercase; letter-spacing: .06em; }}
blockquote {{ margin: 0 0 26px; padding: 4px 22px; border-left: 3px solid var(--amber);
  background: var(--amber-soft); border-radius: 0 10px 10px 0; }}
figure.anim {{ margin: 8px -24px 34px; }}
figure.anim iframe {{ width: 100%; height: 620px; border: 1px solid var(--line); border-radius: 12px; background: var(--panel); }}
figure.anim figcaption {{ font: 14px var(--sans); color: var(--muted); text-align: center; margin-top: 8px; }}
.tags {{ display: flex; flex-wrap: wrap; gap: 8px; margin: 48px 0 28px; }}
.tags span {{ font: 13px var(--sans); background: var(--panel); color: var(--muted); padding: 5px 12px; border-radius: 99px; }}
nav.pager {{ display: flex; justify-content: space-between; gap: 16px; border-top: 1px solid var(--line); padding-top: 24px; }}
nav.pager a {{ font: 600 18px var(--sans); color: var(--ink); text-decoration: none; }}
nav.pager small {{ display: block; font-weight: 400; font-size: 13px; color: var(--muted); }}
nav.pager .next {{ margin-left: auto; text-align: right; }}
@media (max-width: 640px) {{ body {{ font-size: 18px; }} .hl, figure.anim {{ margin-left: 0; margin-right: 0; }} }}
{code_css}
{code_css_dark}
</style>
</head>
<body>
<div id="progress"></div>
<header class="top">
  <a href="../../index.html">AoC · {year}</a>
  <button class="theme" id="theme">◐ Rejim</button>
</header>
<main>
  <div class="kicker">{series} · {day}-kun</div>
  <h1 class="title">{title}</h1>
  <div class="meta">
    <span>{date}</span><span>· {minutes} daqiqa oʻqish</span>
    <a href="../day{day}.html">▶️ Animatsiya</a>
    <a href="https://adventofcode.com/{year}/day/{day}">Masala sharti</a>
    <a href="{repo}">Kod</a>
  </div>
  <article>
{body}
  </article>
  <div class="tags">{tags}</div>
  <nav class="pager">{nav}</nav>
</main>
<script>
const root = document.documentElement, KEY = "aoc-theme";
try {{ const t = localStorage.getItem(KEY); if (t) root.dataset.theme = t; }} catch (e) {{}}
if (!root.dataset.theme && matchMedia("(prefers-color-scheme: dark)").matches) root.dataset.theme = "dark";
document.getElementById("theme").onclick = () => {{
  root.dataset.theme = root.dataset.theme === "dark" ? "light" : "dark";
  try {{ localStorage.setItem(KEY, root.dataset.theme); }} catch (e) {{}}
}};
const bar = document.getElementById("progress");
addEventListener("scroll", () => {{
  const max = root.scrollHeight - innerHeight;
  bar.style.width = (max > 0 ? scrollY / max * 100 : 0) + "%";
}}, {{ passive: true }});
</script>
</body>
</html>
"""

LIST_TEMPLATE = """<!doctype html>
<html lang="uz">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Maqolalar · AoC {year}</title>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;800&display=swap">
<style>
:root {{ --bg: #f6f8f9; --ink: #1b2328; --muted: #5b6871; --line: #d5dce1; --amber: #b86f00; }}
@media (prefers-color-scheme: dark) {{ :root {{ --bg: #13181c; --ink: #e5eaed; --muted: #93a1aa; --line: #2b353c; --amber: #f0a83a; }} }}
body {{ margin: 0; background: var(--bg); color: var(--ink); font: 18px/1.5 "Inter", system-ui, sans-serif; }}
main {{ max-width: 760px; margin: 0 auto; padding: 32px 24px 80px; }}
a.home {{ color: var(--muted); text-decoration: none; font-size: 14px; }}
h1 {{ font: 800 clamp(38px, 6.5vw, 56px)/1.1 "Inter", system-ui, sans-serif; letter-spacing: -.02em; margin: 18px 0 6px; }}
p.lead {{ color: var(--muted); margin: 0 0 32px; }}
a.item {{ display: flex; gap: 20px; align-items: baseline; padding: 18px 0; border-top: 1px solid var(--line);
  color: var(--ink); text-decoration: none; }}
a.item:hover b {{ color: var(--amber); }}
a.item .n {{ font: 600 15px "Inter", system-ui, sans-serif; color: var(--amber); min-width: 28px; }}
a.item b {{ display: block; font-size: 21px; font-weight: 600; }}
a.item small {{ color: var(--muted); font-size: 14px; }}
</style>
</head>
<body>
<main>
  <a class="home" href="../../index.html">← Advent of Code</a>
  <h1>{year} · Maqolalar</h1>
  <p class="lead">Har kuni bitta masala: mohiyati, yechimi, toʻrt tildagi kodi va hayotdagi qoʻllanishi. {count} ta maqola.</p>
  {items}
</main>
</body>
</html>
"""

if __name__ == "__main__":
    args = [int(a) for a in sys.argv[1:]]
    if args:
        build(args[0], args[1] if len(args) > 1 else None)
    else:
        for year_dir in sorted(ROOT.glob("20[0-9][0-9]")):
            if (year_dir / "maqola").is_dir():
                build(int(year_dir.name))
