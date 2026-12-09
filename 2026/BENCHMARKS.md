# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Go | 81 ms | 1.0× |
| Rust | 129 ms | 1.6× |
| JavaScript | 641 ms | 7.9× |
| Python | 704 ms | 8.7× |
| Java | 734 ms | 9.1× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **8** | 11 | 102 | 37 | 54 |
| [2](xulosa/day2.md) | **5** | 8 | 81 | 35 | 63 |
| [3](xulosa/day3.md) | 80 | **16** | 75 | 222 | 160 |
| [4](xulosa/day4.md) | **4** | 6 | 67 | 35 | 45 |
| [5](xulosa/day5.md) | **8** | 8 | 90 | 48 | 56 |
| [6](xulosa/day6.md) | **6** | 7 | 85 | 33 | 48 |
| [7](xulosa/day7.md) | **8** | 11 | 77 | 41 | 64 |
| [8](xulosa/day8.md) | **4** | 4 | 62 | 28 | 39 |
| [9](xulosa/day9.md) | **7** | 11 | 97 | 226 | 112 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
