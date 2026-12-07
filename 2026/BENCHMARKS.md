# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Go | 60 ms | 1.0× |
| Rust | 103 ms | 1.7× |
| Python | 419 ms | 7.0× |
| JavaScript | 446 ms | 7.5× |
| Java | 465 ms | 7.8× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **5** | 7 | 52 | 26 | 40 |
| [2](xulosa/day2.md) | **3** | 10 | 60 | 26 | 40 |
| [3](xulosa/day3.md) | 70 | **12** | 73 | 221 | 163 |
| [4](xulosa/day4.md) | **4** | 5 | 50 | 33 | 42 |
| [5](xulosa/day5.md) | 8 | **8** | 80 | 43 | 52 |
| [6](xulosa/day6.md) | **6** | 7 | 80 | 32 | 47 |
| [7](xulosa/day7.md) | **8** | 11 | 70 | 38 | 63 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
