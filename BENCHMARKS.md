# ⏱ Tezlik solishtiruvi (2015)

[🏠 Bosh sahifa](README.md)

<img src="assets/benchmark.svg" alt="2015-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Rust | 382 ms | 1.0× |
| Go | 551 ms | 1.4× |
| Python | 6,287 ms | 16.5× |
| Java | 7,098 ms | 18.6× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python |
|:-:|--:|--:|--:|--:|
| [1](2015) | **4** | 10 | 66 | 29 |
| [2](2015) | **4** | 5 | 50 | 25 |
| [3](2015) | **4** | 4 | 95 | 29 |
| [4](2015) | 166 | **154** | 5,235 | 464 |
| [5](2015) | **4** | 4 | 65 | 26 |
| [6](2015) | **31** | 83 | 204 | 1,223 |
| [7](2015) | **3** | 4 | 63 | 24 |
| [8](2015) | **3** | 4 | 52 | 24 |
| [9](2015) | **5** | 9 | 134 | 87 |
| [10](2015) | **31** | 120 | 131 | 1,794 |
| [11](2015) | **16** | 42 | 94 | 592 |
| [12](2015) | **4** | 7 | 69 | 28 |
| [13](2015) | 43 | **18** | 313 | 89 |
| [14](2015) | **4** | 5 | 52 | 29 |
| [15](2015) | **6** | 8 | 73 | 415 |
| [16](2015) | **4** | 5 | 67 | 27 |
| [17](2015) | **4** | 5 | 63 | 35 |
| [18](2015) | **28** | 44 | 103 | 1,198 |
| [19](2015) | **17** | 23 | 167 | 149 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 3 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator.
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Java'ning 4-kundagi katta vaqti asosan MD5 baytlarini har safar `String.format` bilan satrga aylantirishdan.
- Qayta o'lchash: `python3 scripts/bench.py`.
