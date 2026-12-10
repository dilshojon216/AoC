# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Go | 113 ms | 1.0× |
| Rust | 152 ms | 1.3× |
| JavaScript | 704 ms | 6.2× |
| Java | 838 ms | 7.4× |
| Python | 1,118 ms | 9.9× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **5** | 5 | 53 | 27 | 38 |
| [2](xulosa/day2.md) | **4** | 4 | 50 | 25 | 38 |
| [3](xulosa/day3.md) | 69 | **11** | 71 | 216 | 154 |
| [4](xulosa/day4.md) | **4** | 5 | 60 | 33 | 43 |
| [5](xulosa/day5.md) | **7** | 7 | 70 | 42 | 52 |
| [6](xulosa/day6.md) | **6** | 6 | 80 | 32 | 46 |
| [7](xulosa/day7.md) | **8** | 10 | 82 | 38 | 60 |
| [8](xulosa/day8.md) | **3** | 4 | 62 | 27 | 37 |
| [9](xulosa/day9.md) | **7** | 10 | 93 | 208 | 89 |
| [10](xulosa/day10.md) | **40** | 50 | 217 | 470 | 147 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
