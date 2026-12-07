# 📝 2016 · 1-kun: No Time for a Taxicab

[⬅️ 2016-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2016/day1.html) · [Masala sharti](https://adventofcode.com/2016/day/1)

**Kod:** [Java](../java/src/day1/Day1.java) · [Python](../python/day1.py) · [Go](../go/days/day1.go) · [Rust](../rust/src/days/day1.rs) · [JavaScript](../javascript/day1)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Yo'nalish bu 0 dan 3 gacha son.** Shimol, Sharq, Janub, G'arb tartibida: o'ngga burilish `+1`, chapga `-1`, `% 4` esa aylanib qaytaradi. 60 ta buyruqning 36 tasi o'ngga, 24 tasi chapga.
2. **Manfiy qoldiqqa e'tibor.** Python'da `-1 % 4 == 3`. Java, Go va JavaScript'da natija `-1` bo'ladi, Rust'ning `usize` turi esa manfiy bo'lolmaydi. Shuning uchun bu tillarda chapga burilish `(d + 3) % 4` deb yoziladi.
3. **Jadval `if` larni almashtiradi.** `MOVES[d]` bir qadamda `x` va `y` qanchaga o'zgarishini beradi, to'rt yo'nalish uchun alohida shart kerak emas.
4. **Manhattan masofasi.** Faqat ko'chalar bo'ylab yuriladi, shuning uchun masofa `|x| + |y|`. Jami 1 293 blok yurilgan bo'lsa ham, oxirgi nuqta (25, 84) startdan atigi **109** blok.
5. **2-qismda har bir blokni sanash kerak.** Yo'llar bo'laklarning o'rtasida kesishadi. Faqat burilish nuqtalarini eslab qolsak, bu ma'lumotda takror umuman topilmasdi.
6. **To'plam (`set`) bilan tekshirish.** «Bu yerda bo'lganmanmi?» savoli to'plamda deyarli bir zumda javob oladi. Birinchi takror 410-blokda, (37, -51) nuqtada: masofa **88**.
7. **Topilmasa, jim `0` qaytarmaymiz.** `raise ValueError` xatoni ochiq aytadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
