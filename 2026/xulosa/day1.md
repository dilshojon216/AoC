# 📝 2026 · 1-kun: Dusty Shed

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day1.html) · [Masala sharti](https://adventofcode.com/2026/day/1)

**Kod:** [Java](../java/src/day1/Day1.java) · [Python](../python/day1.py) · [Rust](../rust/src/days/day1.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Chastota sanash, hash map bilan.** Ro'yxatdan bir marta o'tib, har bir ID ni lug'atda sanaymiz. Bunga O(n) vaqt ketadi. Har tilda buning tayyor vositasi bor: Python'da `Counter`, Java'da `merge(..., Integer::sum)`, Rust'da `entry().or_insert(0)`.
2. **Top-k va bottom-k.** 1 988 ta qatorda 631 ta turli ID bor. Shuning uchun ularni saralash (O(m log m)) bemalol yetadi. Kattaroq ma'lumotda heap (`heapq.nlargest`, O(m log k)) qulay. Sonlar kichik bo'lsa (bu yerda ≤ 9), sonlar bo'yicha bucket qilish ham mumkin.
3. **Teng ochkolarni tekshirish kerak.** Agar 3-o'rin va 4-o'rinda bir xil son bo'lsa, javob noaniq bo'lib qoladi. Demo ma'lumotda chegara: 1-qismda 7 va 6, 2-qismda 1 va 2, ya'ni tenglik yo'q. Bu muhim, chunki tillar tenglikni har xil hal qiladi. Masalan, Rust'ning `HashMap` tartibi har ishga tushirishda o'zgaradi.
4. **Qayta ishlatiladigan kod.** 2-qism yangi algoritm emas: o'sha `counts` lug'ati, faqat teskari tartibda saralanadi. Sanash va «birinchi 3 tasini ko'paytirish» alohida funksiyalarga chiqarilgani uchun 2-qism bir qatorga tushdi.
5. **Avval misolda sinash.** Misolning javoblari (186 276 va 193 050) kod to'g'riligini bir zumda tasdiqlaydi. Rust'da bu `cargo test` sifatida yozib qo'yilgan.
6. **Son turi.** Uchta 3 xonali sonning ko'paytmasi 999³ ≈ 10⁹ dan oshmaydi va `int` ga sig'adi. Lekin chegaraga yaqin, shuning uchun `long` / `i64` ishlatildi. AoC'da bu odat ko'p marta asqatadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
