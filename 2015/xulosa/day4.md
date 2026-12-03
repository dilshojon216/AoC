# 📝 2015 · 4-kun: The Ideal Stocking Stuffer

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day4.html) · [Masala sharti](https://adventofcode.com/2015/day/4)

**Kod:** [Java](../java/src/day4/Day4.java) · [Python](../python/day4.py) · [Go](../go/days/day4.go) · [Rust](../rust/src/days/day4.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Bu brute force, va bu normal.** Kriptografik hashning maqsadi natijani oldindan bilib bo'lmasligi. Shuning uchun yagona yo'l: sinash. 5 ta nol uchun o'rtacha 16⁵ ≈ 1 million, 6 ta nol uchun 16⁶ ≈ 16,8 million urinish kerak. Demo kalitda omad kelgan: 561 957 va 765 181.
2. **2-qism 1-qismdan davom etadi.** 6 ta nol bilan boshlangan hash, albatta, 5 ta nol bilan ham boshlanadi. Demak 2-qism javobi 1-qism javobidan kichik bo'lolmaydi va qidiruvni o'sha yerdan boshlash mumkin. Java yechimi 2-qismni 0 dan qaytadan boshlaydi, ya'ni 561 957 ta hashni ikki marta hisoblaydi.
3. **Hex satr yasamaslik.** Java har bir hashni `String.format("%02x")` bilan 32 belgili satrga aylantiradi. Go va Rust esa baytlarning o'zini tekshiradi: 5 ta nol = birinchi ikki bayt 0 va uchinchi baytning yuqori yarmi 0. Bu hech qanday satr ajratmaydi.
4. **Hasherni qayta ishlatish.** Kalit qismi har safar bir xil, shuning uchun Python `base.copy()`, Rust esa `base.clone()` qiladi va faqat sonni qo'shadi. Go'da bufer qayta ishlatiladi (`strconv.AppendInt`). Shuning uchun Go va Rust Python'dan bir necha barobar tez tugaydi.
5. **Kutubxona farqi.** Python va Go'da MD5 standart kutubxonada bor (`hashlib`, `crypto/md5`). Rust'da tashqi `md-5` crate kerak bo'ldi. Bu sahifadagi animatsiya uchun MD5 oddiy JavaScript'da qayta yozildi va Node'ning `crypto` moduli bilan solishtirib tekshirildi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
