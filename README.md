# 🎄 Advent of Code

[Advent of Code](https://adventofcode.com) masalalariga yechimlarim. Bir xil masalani bir nechta tilda yechib, tillarni yonma-yon solishtiraman.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3-3776AB?logo=python&logoColor=white)
![Go](https://img.shields.io/badge/Go-1.27-00ADD8?logo=go&logoColor=white)
![Rust](https://img.shields.io/badge/Rust-stable-000000?logo=rust&logoColor=white)

## Natijalar

| Yil | Yechilgan kunlar | Tillar |
|---|---|---|
| [2015](2015) | 1–19 | Java · Python · Go · Rust (8 va 12-kunning ayrim qismlari JavaScript'da ham bor) |
| [2024](2024) | 1–6 | Java |
| [2025](2025) | 1–3 | Java |
| [2026](2026) | 1–3 | Java · Python · Rust |

2015-yil javoblari jadvali: [`2015/answers.md`](2015/answers.md).

## Qiziq masalalar

| Masala | Asosiy g'oya |
|---|---|
| [2015 · 7 — Some Assembly Required](2015/python/day7.py) | Mantiqiy sxemani hisoblash |
| [2015 · 14 — Reindeer Olympics](2015/python/day14.py) | Davriy harakat: simulyatsiya o'rniga formula |
| [2015 · 18 — Like a GIF For Your Yard](2015/rust/src/days/day18.rs) | Conway'ning «Hayot o'yini» |
| [2015 · 19 — Medicine for Rudolph](2015/go/days/day19.go) | CYK parsing bilan eng kam qadam |
| [2026 · 3 — Foggy Forest](2026/rust/src/days/day3.rs) | Vektorni 90° burib, qiya kvadratlarni sanash |

## Tuzilma

```
<yil>/
├── java/src/          Main.java, day<N>/Day<N>.java
│   └── inputs/        input<N>.txt  (barcha tillar shu papkadan o'qiydi)
├── python/            main.py, day<N>.py
├── go/                main.go, days/day<N>.go
└── rust/              src/main.rs, src/days/day<N>.rs
```

## Ishga tushirish

Misol sifatida 2015-yil, 19-kun. 2026 uchun ham buyruqlar bir xil (Go'siz).

```bash
cd 2015

# Python
python3 python/main.py 19

# Go
cd go && go run . 19 && cd ..

# Rust
cd rust && cargo run --release -- 19 && cd ..

# Java (JDK 21+)
cd java
javac -d out $(find src -name '*.java')
echo 19 | java -cp out Main
```

Testlar (shartdagi misollar asosida):

```bash
cd 2015/go   && go test ./...
cd 2015/rust && cargo test
```

## Puzzle input'lar

Advent of Code input'larni ommaga tarqatmaslikni [so'raydi](https://adventofcode.com/about#faq_copying), shuning uchun yangi input'lar repo'ga qo'shilmaydi. Ishga tushirish uchun o'z input'ingizni `<yil>/java/src/inputs/input<N>.txt` ga saqlang.
