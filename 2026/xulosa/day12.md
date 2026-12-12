# 📝 2026 · 12-kun: Unfathomable Workshop

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day12.html) · [Masala sharti](https://adventofcode.com/2026/day/12)

**Kod:** [Java](../java/src/day12/Day12.java) · [Python](../python/day12.py) · [Go](../go/days/day12.go) · [Rust](../rust/src/days/day12.rs) · [JavaScript](../javascript/day12/lib.js)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Xarita hajmi.** 8 marta kengaytirilgach xarita 19¹⁰ × 19¹⁰ katak bo'ladi, uni xotirada qurib bo'lmaydi. Demak, tuzilmaning o'zidan foydalanish kerak.
2. **Oddiy xona = 4 eshik.** Har bir oddiy xonada har devorda bitta eshik bor. Shuning uchun xonani faqat 4×4 masofa jadvali bilan ifodalash yetadi: BFS bilan eshiklar orasidagi eng qisqa yo'lni hisoblaymiz.
3. **Murakkab xona ham xuddi shunday.** Nomlar jadvalidagi har bir nom o'rniga o'sha xonaning jadvalini qo'yamiz. Tugunlar: (katak, eshik). Katak ichida jadval qiymati, qo'shni kataklar orasida 1 qadam. Dijkstra yangi xonaning 4 ta markaziy eshigi orasidagi masofalarni beradi.
4. **Daraja bo'yicha takrorlash.** Barcha xonalar uchun jadvalni 9 marta qayta hisoblaymiz (oddiy xonalardan 8 ta kengayishgacha). Har bir bosqich 36 xona × 4 Dijkstra, millisekundlar ichida tugaydi.
5. **Taxmin: yo'l faqat markaziy eshiklardan o'tadi.** Katta xonalar orasida aslida juda ko'p eshik juftlari bor, lekin biz faqat markaziysini hisobga olamiz. Bu qisqartirish har doim ham to'g'ri emas: o'zimiz tuzgan sinov sxemalarida 2–4 qadamga xato berdi.
6. **Nega baribir ishonamiz.** Shart misolida brute-force bilan 3-kengayishgacha, javob esa 8-kengayishda mos tushdi. Haqiqiy kiritmada 36 xonaning barchasi uchun 2-kengayishgacha brute-force bilan bir xil chiqdi. 8-kengayishda to'g'ridan-to'g'ri tekshirib bo'lmaydi, bu taxminning chegarasi.
7. **Sonlar.** Javob ~10¹⁵, ya'ni 64-bitga va JavaScript `Number` ga (2⁵³ gacha) sig'adi.
8. **Yakuniy kun.** 12-kunda 2-qism yo'q, birinchi yulduzdan keyin ikkinchisi avtomatik beriladi. Natija: **929319119104322**.

> Animatsiyadagi sonlar o'zimiz tuzgan demo ma'lumotga tegishli.
