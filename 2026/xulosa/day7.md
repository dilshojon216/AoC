# 📝 2026 · 7-kun: Lava Flows

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day7.html) · [Masala sharti](https://adventofcode.com/2026/day/7)

**Kod:** [Java](../java/src/day7/Day7.java) · [Python](../python/day7.py) · [Rust](../rust/src/days/day7.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Ko'rsatmalar tartibsiz.** 97 ta qator: 9 ta aniq nuqta, 69 ta siljish, 19 ta «o'rtasida». Nuqta keyinroq yozilganiga tayanishi mumkin, shuning uchun bir marta o'qish yetmaydi.
2. **1-qism: to'lqin bo'lib tarqatish.** Aniq nuqtalardan boshlab, kerakli nuqtalari ma'lum bo'lgan har ko'rsatmani qo'llaymiz va yangi narsa qo'shilmaguncha takrorlaymiz. `SHOVEL` **6**-to'lqinda ochiladi: **2216,2910**.
3. **Bitta nomning bir necha ta'rifi bo'lishi mumkin.** Nom bo'yicha lug'at tuzib, oxirgisini saqlab qolsak, ma'lumot yo'qoladi. Shuning uchun barcha qatorlar saqlanadi.
4. **Nega tarqatish to'xtab qoladi?** Jami 107 ta nomdan oldinga hisob 82 tasini topadi, teskari hisob qo'shilsa ham shu 82 tasini. `X` ular orasida yo'q: uning ta'rif zanjirida o'z ta'rifi yo'q nuqtalar bor (2 ta). Ular faqat boshqa tenglamalar **birgalikda** yechilganda aniqlanadi.
5. **Uchburchak misoli.** `U, V, W` noma'lum, lekin uchala tomonining o'rtasi A, B, C ma'lum bo'lsa, har tenglamada ikkita noma'lum bor, tarqatish boshlana olmaydi. Birga yechilsa: `U = A − B + C`.
6. **2-qism: har ko'rsatma chiziqli tenglama.** `A = (x,y)`, `B − A = (dx,dy)`, `2C − A − B = 0`. Gauss-Jordan usulida yechamiz. `x` va `y` koeffitsientlari bir xil, shuning uchun sistema bir marta yechiladi.
7. **Tub modul bo'yicha hisob.** Kasr sonlar o'rniga 1 000 000 007 modulida ishladik: ½ ham aniq, yaxlitlash xatosi yo'q, tashqi kutubxona kerak emas (JavaScript'da `BigInt` ishlatiladi). Koordinatalar moduldan ancha kichik, shuning uchun natija bir qiymatli tiklanadi.
8. **Hammasini aniqlash shart emas.** 107 nomdan 87 tasi aniqlanadi, qolganlari erkin qoladi. Muhimi, `X` yagona qiymatga ega: **2172,3173** (97-tenglamada aniqlandi).

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
