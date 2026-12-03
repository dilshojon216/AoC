# 📝 2015 · 7-kun: Some Assembly Required

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day7.html) · [Masala sharti](https://adventofcode.com/2015/day/7)

**Kod:** [Java](../java/src/day7/Day7.java) · [Python](../python/day7.py) · [Go](../go/days/day7.go) · [Rust](../rust/src/days/day7.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Memoizatsiya hamma narsani hal qiladi.** Kesh bo'lmasa, bir sim ko'p marta qayta hisoblanadi va ish hajmi eksponensial o'sadi. Kesh bilan har bir sim faqat bir marta hisoblanadi: demo sxemadagi 339 ta simdan 192 tasi, jami 268 ta chaqiruv. Kesh tegishi (cache hit) bo'lgan joylar animatsiyada halqa bilan ko'rsatilgan.
2. **16 bitli maska tilga qarab har xil.** Python va Java'da butun son 16 bitdan katta, shuning uchun `NOT` va `LSHIFT` dan keyin `& 0xFFFF` qilish shart. Aks holda `~123` manfiy son bo'lib chiqadi. Go'da `uint16`, Rust'da `u16` turi buni o'zi qiladi. Lekin Rust'da `u16 << 16` panic beradi, shuning uchun `checked_shl` ishlatildi.
3. **Java'da operator ustuvorligi.** Asl kodda `a | b & 0xFFFF` yozilgan. `&` amali `|` dan oldin bajariladi, ya'ni bu `a | (b & 0xFFFF)` degani. Bu yerda qiymatlar baribir 16 bitli bo'lgani uchun zarari yo'q, lekin qavssiz yozish xavfli odat.
4. **2-qismda keshni tozalash shart.** `b` o'zgarsa, eski keshdagi barcha qiymatlar eskirgan bo'ladi. Java'da `wires.clear()` qilinadi, portlarda esa har safar yangi kesh yaratiladi. Eskirgan kesh eng ko'p uchraydigan xatolardan biri.
5. **Rekursiya chuqurligi.** Demo sxemada stek eng ko'pi bilan 51 ta chaqiruvgacha chuqurlashadi. Python'ning 1000 lik chegarasi va boshqa tillarning steki bemalol yetadi. Ancha uzunroq zanjirlar uchun topologik saralash yoki o'zimiz boshqaradigan stek ishonchliroq.
6. **Son yoki sim nomi?** Argument ham son (`1 AND x`), ham sim nomi bo'lishi mumkin. Python `isdigit()`, Go `strconv.Atoi`, Rust `parse::<u16>()` natijasiga qaraydi. Java esa `NumberFormatException` ni ushlaydi. Istisnoni tekshiruv uchun ishlatish qimmatroq va o'qish qiyinroq.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
