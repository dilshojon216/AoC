# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Rust | 104 ms | 1.0× |
| Python | 414 ms | 4.0× |
| JavaScript | 439 ms | 4.2× |
| Java | 475 ms | 4.6× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **5** | 56 | 27 | 40 |
| [2](xulosa/day2.md) | **3** | 57 | 26 | 39 |
| [3](xulosa/day3.md) | **71** | 73 | 217 | 156 |
| [4](xulosa/day4.md) | **3** | 59 | 31 | 45 |
| [5](xulosa/day5.md) | **8** | 82 | 43 | 53 |
| [6](xulosa/day6.md) | **6** | 79 | 30 | 45 |
| [7](xulosa/day7.md) | **7** | 69 | 40 | 61 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
