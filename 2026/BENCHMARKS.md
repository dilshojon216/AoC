# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Go | 190 ms | 1.0× |
| Rust | 197 ms | 1.0× |
| Java | 1,068 ms | 5.6× |
| JavaScript | 1,139 ms | 6.0× |
| Python | 1,866 ms | 9.8× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **5** | 6 | 58 | 27 | 39 |
| [2](xulosa/day2.md) | 4 | **4** | 49 | 26 | 39 |
| [3](xulosa/day3.md) | 71 | **12** | 74 | 223 | 159 |
| [4](xulosa/day4.md) | **4** | 6 | 64 | 34 | 43 |
| [5](xulosa/day5.md) | **7** | 8 | 71 | 43 | 52 |
| [6](xulosa/day6.md) | **6** | 7 | 82 | 32 | 48 |
| [7](xulosa/day7.md) | **8** | 10 | 82 | 40 | 61 |
| [8](xulosa/day8.md) | **3** | 4 | 60 | 26 | 38 |
| [9](xulosa/day9.md) | **7** | 10 | 93 | 217 | 92 |
| [10](xulosa/day10.md) | **42** | 53 | 198 | 522 | 175 |
| [11](xulosa/day11.md) | **9** | 19 | 100 | 201 | 137 |
| [12](xulosa/day12.md) | **31** | 52 | 137 | 475 | 256 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
