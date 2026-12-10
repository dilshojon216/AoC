# ⏱ Tezlik solishtiruvi (2016)

[🏠 Bosh sahifa](../README.md) · [📅 Yil sahifasi](README.md)

<img src="../assets/benchmark-2016.svg" alt="2016-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Rust | 11 ms | 1.0× |
| Go | 13 ms | 1.2× |
| Python | 103 ms | 9.4× |
| JavaScript | 124 ms | 11.4× |
| Java | 218 ms | 20.0× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python | JavaScript |
|:-:|--:|--:|--:|--:|--:|
| [1](xulosa/day1.md) | **5** | 7 | 112 | 53 | 61 |
| [2](xulosa/day2.md) | **5** | 6 | 106 | 49 | 64 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 15 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator, JavaScript (Node.js).
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Yechimlar juda qisqa ishlaydi, shuning uchun vaqtning katta qismi dasturni ishga tushirishga ketadi.
- Qayta o'lchash: `python3 scripts/bench.py 2016`.
