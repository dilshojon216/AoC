# 📝 2026 · 8-kun: Word Pass

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day8.html) · [Masala sharti](https://adventofcode.com/2026/day/8)

**Kod:** [Java](../java/src/day8/Day8.java) · [Python](../python/day8.py) · [Rust](../rust/src/days/day8.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Satr uchburchak sonlar bo'yicha o'sadi.** N-qadam aynan N ta harf qo'shadi, shuning uchun N qadamdan keyin uzunlik `L + N(N+1)/2` (L: seed uzunligi). Bu yerda L = 6, kerakli o'ringa yetish uchun **43** qadam kifoya: uzunlik 952.
2. **1-qism: shunchaki qurish.** Har qadamda `[n−1 : 2n−1]` bo'lagini teskari qilib oxiriga qo'shamiz. O'rinlar shartda 1 dan sanaladi, koddagi indeks 0 dan, shuning uchun boshlanishdan 1 ayiriladi. Natija: **oiqltniqolll**.
3. **2-qism: qurib bo'lmaydi.** Boshlanish o'rni 100 trillionga suriladi. Bunday satr xotirada taxminan 100 TB joy oladi. Lekin bizga butun satr emas, faqat bir nechta harf kerak.
4. **Harfni orqaga kuzatamiz.** `p` o'rindagi harf yangi yaratilmagan, u oldinroq turgan joydan ko'chirilgan. `m = p − L` bo'lsa, `n(n−1)/2 < m ≤ n(n+1)/2` shartini qanoatlantiruvchi `n` qadamda qo'shilgan. Shu qadamdagi tartibi `k = m − n(n−1)/2`, manba o'rni esa `2n − k` (teskari tartib uchun).
5. **`n` ni sikl bilan emas, formula bilan topamiz.** `n ≈ (√(8m+1) − 1) / 2`. Python'da `isqrt` butun sonlarda aniq ishlaydi. Boshqa tillarda `sqrt` kasr sonda hisoblanadi, shuning uchun natija ikki kichik `while` bilan tekshirib to'g'rilanadi.
6. **O'rin juda tez kichrayadi.** Yangi o'rin `2n` dan kichik, `n` esa `√(2p)` atrofida. 10¹⁴ dan seed ichiga bor-yo'g'i **5–6** ta sakrashda tushamiz. 12 ta harf uchun jami 69 ta sakrash.
7. **Son turlariga e'tibor.** Java'da `long`, Rust'da `u64`, Go'da 64 bitli `int` kerak. JavaScript'ning `Number` turi 2⁵³ gacha butun sonlarni aniq saqlaydi: `8m+1` ≈ 8·10¹⁴ bu chegaradan kichik, `BigInt` shart emas.
8. **2-qism natijasi.** Har harf mustaqil topiladi va ketma-ket ulanadi: **lqioniqioltn**. Formulani kichik o'rinlarda qurilgan satr bilan solishtirib tekshirish mumkin.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
