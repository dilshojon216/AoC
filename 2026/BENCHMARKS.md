# ⏱ Tezlik solishtiruvi (2026)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2026.svg" alt="2026-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Go | 139 ms | 1.0× |
| Rust | 169 ms | 1.2× |
| JavaScript | 881 ms | 6.3× |
| Java | 962 ms | 6.9× |
| Python | 1,339 ms | 9.6× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **4** | 6 | 55 | 27 | 39 |
| [2](xulosa/day2.md) | **3** | 4 | 52 | 27 | 39 |
| [3](xulosa/day3.md) | 75 | **12** | 73 | 216 | 157 |
| [4](xulosa/day4.md) | **3** | 6 | 63 | 32 | 44 |
| [5](xulosa/day5.md) | **7** | 8 | 73 | 43 | 53 |
| [6](xulosa/day6.md) | **6** | 6 | 84 | 32 | 47 |
| [7](xulosa/day7.md) | **8** | 11 | 84 | 38 | 61 |
| [8](xulosa/day8.md) | 4 | **4** | 60 | 27 | 40 |
| [9](xulosa/day9.md) | **7** | 11 | 94 | 213 | 92 |
| [10](xulosa/day10.md) | **41** | 52 | 224 | 482 | 153 |
| [11](xulosa/day11.md) | **9** | 19 | 99 | 201 | 155 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2026`.
