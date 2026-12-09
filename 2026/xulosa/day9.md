# 📝 2026 · 9-kun: Peaceful Parlor

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day9.html) · [Masala sharti](https://adventofcode.com/2026/day/9)

**Kod:** [Java](../java/src/day9/Day9.java) · [Python](../python/day9.py) · [Go](../go/days/day9.go) · [Rust](../rust/src/days/day9.rs) · [JavaScript](../javascript/day9/lib.js)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Bu cheklovlarni tarqatish masalasi.** Har bir `.` katak 6 ta shakldan biri bo'lishi mumkin. Qo'shni katakka qarab ba'zilari mumkin emas: to'siqqa yoki chetga ulanib bo'lmaydi, ulanish esa har doim ikki tomonlama bo'lishi kerak.
2. **1-qism: faqat bitta shakl qolgan katakni to'ldiramiz.** Katak o'zgarsa, uning noaniq qo'shnilari yangi ma'lumot oladi, shuning uchun ularni navbatga qaytaramiz. Navbat bo'shaguncha davom etamiz. Bu yerda qidiruv va taxmin yo'q, faqat aniq xulosalar.
3. **Navbat qayta ko'rishni kamaytiradi.** Butun taxtani qayta-qayta aylanish o'rniga faqat o'zgargan katakning qo'shnilarini tekshiramiz. Zanjir bo'ylab tarqalish shunday tez ishlaydi.
4. **Narx formulasi.** Katak narxi `asos × (1 + qator + 1000 × ustun)`. Ustun koeffitsiyenti katta bo'lgani uchun yig'indi 10 xonali son bo'ladi, `int` (32 bit) yetmaydi: Java'da `long`, Rust'da `i64` kerak.
5. **2-qism: butun taxta bitta halqa.** Har bir katakning ruxsat etilgan ulanishlari to'plamini saqlaymiz. Ulanish 4 bitli son (yuqori 1, past 2, chap 4, o'ng 8), to'plam esa 16 bitli maska. Qo'shni bilan kelishuv shunda bir necha bit amali bilan tekshiriladi.
6. **Halqa qoidasi hal qiluvchi.** Faqat qo'shnilar bilan kelishuv yetmaydi, chunki u bir nechta kichik halqani ham ruxsat beradi. Yo'lning ikki uchi yonma-yon turib qolsa, ularni ulab bo'lmaydi: bu halqani barcha kataklar kirmay yopadi. Yo'llarni DSU (union-find) bilan yig'ib, shu qoidani qo'llaymiz.
7. **Haqiqiy kirishda qidiruv kerak bo'lmadi.** 19 020 ta katakdan 1 994 tasi 1-qismdan keyin ham noaniq edi. Halqa qoidasi qo'shilgach, hammasi tarqatishning o'zi bilan aniq bo'ldi. Qoidasiz birinchi urinishim (oddiy qidiruv) bir necha daqiqada ham tugamadi.
8. **Xavfsizlik tekshiruvi.** Kod xato bilan to'xtaydi, agar ziddiyat bo'lsa, barcha katakni qamramagan halqa yopilsa yoki tarqatishdan keyin ham noaniq katak qolsa. Noto'g'ri javob chiqarmaydi.
9. **Natija.** 1-qism: **7959231091**, 2-qism: **8720442845**.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
