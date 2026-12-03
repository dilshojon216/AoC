# ⏱ Tezlik solishtiruvi (2015)

[🏠 Bosh sahifa](README.md)

<img src="assets/benchmark.svg" alt="2015-yil kunlari bo'yicha tillar tezligi" width="100%">

## Jami

| Til | Jami vaqt | Eng tez tilga nisbatan |
|---|--:|--:|
| Rust | 872 ms | 1.0× |
| Go | 906 ms | 1.0× |
| Java | 9,371 ms | 10.7× |
| Python | 18,632 ms | 21.4× |

## Kunlar bo'yicha (ms)

| Kun | Rust | Go | Java | Python |
|:-:|--:|--:|--:|--:|
| [1](2015) | **8** | 10 | 67 | 32 |
| [2](2015) | **5** | 7 | 80 | 36 |
| [3](2015) | **5** | 6 | 94 | 37 |
| [4](2015) | 158 | **156** | 6,016 | 496 |
| [5](2015) | **5** | 6 | 120 | 34 |
| [6](2015) | **39** | 93 | 264 | 1,453 |
| [7](2015) | **6** | 6 | 87 | 32 |
| [8](2015) | **4** | 6 | 102 | 30 |
| [9](2015) | **8** | 13 | 207 | 118 |
| [10](2015) | **36** | 139 | 198 | 2,401 |
| [11](2015) | **21** | 50 | 164 | 791 |
| [12](2015) | **6** | 8 | 96 | 39 |
| [13](2015) | 50 | **25** | 440 | 115 |
| [14](2015) | **7** | 7 | 78 | 39 |
| [15](2015) | **7** | 8 | 110 | 511 |
| [16](2015) | **5** | 7 | 98 | 37 |
| [17](2015) | **5** | 6 | 87 | 40 |
| [18](2015) | **31** | 59 | 113 | 1,629 |
| [19](2015) | **26** | 36 | 283 | 218 |
| [20](2015) | 410 | 222 | **180** | 10,254 |
| [21](2015) | **6** | 6 | 95 | 42 |
| [22](2015) | **8** | 10 | 128 | 57 |
| [23](2015) | **5** | 5 | 89 | 36 |
| [24](2015) | **8** | 9 | 91 | 120 |
| [25](2015) | **5** | 6 | 82 | 33 |

## Qanday o'lchandi

- Butun jarayon vaqti, ya'ni ishga tushish (masalan, JVM) ham kiradi. 3 marta o'lchab, mediana olingan.
- Rust `--release`, Go `go build`, Java JDK 21, Python (CPython) interpretator.
- Kompyuter: Darwin arm64.
- Yechimlar bir xil optimallashtirilmagan: bu tillarning o'zidan ko'ra shu repo'dagi kodlarni solishtiradi.
- Java'ning 4-kundagi katta vaqti asosan MD5 baytlarini har safar `String.format` bilan satrga aylantirishdan.
- Qayta o'lchash: `python3 scripts/bench.py`.
