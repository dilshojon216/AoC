# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Go | 104 ms | 1.0× |
| Rust | 188 ms | 1.8× |
| Python | 991 ms | 9.6× |
| JavaScript | 1,053 ms | 10.2× |
| Java | 2,898 ms | 27.9× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **7** | 9 | 149 | 49 | 73 |
| [2](xulosa/day2.md) | 7 | **5** | 84 | 55 | 69 |
| [3](xulosa/day3.md) | 102 | **19** | 138 | 359 | 342 |
| [4](xulosa/day4.md) | **12** | 18 | 244 | 104 | 106 |
| [5](xulosa/day5.md) | 16 | **13** | 213 | 117 | 125 |
| [6](xulosa/day6.md) | 20 | **9** | 1,658 | 147 | 115 |
| [7](xulosa/day7.md) | **14** | 17 | 277 | 92 | 143 |
| [8](xulosa/day8.md) | **9** | 12 | 134 | 68 | 80 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
