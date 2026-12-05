# 📝 2026 · 5-kun: Rhythmic Factory

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day5.html) · [Masala sharti](https://adventofcode.com/2026/day/5)

**Kod:** [Java](../java/src/day5/Day5.java) · [Python](../python/day5.py) · [Rust](../rust/src/days/day5.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Masala aslida grafda kenglik bo'yicha qidiruv (BFS).** Tugun: ekrandagi son. Qirra: bitta tugma. 1-qismda 9 ta tugma bilan ko'pi bilan 3 bosishning 820 xil ketma-ketligi bor, lekin ular atigi **78** xil songa olib boradi. Yig'indi: **22 473**. Uch bosishda hech bir son 9 999 dan oshmaydi (eng kattasi 1 352), shuning uchun bu ma'lumotda ekran chegarasi 1-qismga ta'sir qilmasdi.
2. **Faqat yangi sonlardan davom etamiz.** Son birinchi marta chiqqan qatlam uning eng qisqa yo'li. Keyinroq yana chiqsa, undan boshlanadigan hamma narsa allaqachon ko'rilgan. Shuning uchun `seen` to'plami ham takrorni yo'qotadi, ham ishni kamaytiradi.
3. **2-qism: «necha marta» o'rniga «necha xil holat».** Bosishlar cheksiz, ammo ekranda ko'pi bilan 10 000 xil son bo'ladi, demak qidiruv albatta tugaydi. **6 883** ta songa yetiladi (3 117 tasiga umuman yetib bo'lmaydi), yig'indisi **30 414 900**. Jami 61 947 ta bosish hisoblanadi: har bir son uchun 9 tadan.
4. **«Tugma ishlamaydi» degani qirqish emas.** Natija 9 999 dan oshsa, ekran eski qiymatda qoladi va natija tashlab yuboriladi (26 740 marta). Agar uni `min(r, 9999)` qilsak, yo'q joydan yangi holatlar paydo bo'lishi mumkin. Bu ma'lumotda qirqish 30 424 899 beradi, to'g'risi esa 30 414 900.
5. **Eng uzoq son.** Eng chuqur qatlam 12-bosish, eng keng qatlam esa 7-bosish (2 025 ta yangi son). 6 341 soniga kamida 12 marta bosish kerak: `[4]` `[4]` `[/7]` `[8]` `[*6]` `[oct]` `[8]` `[/7]` `[oct]` `[oct]` `[oct]` `[0->3]`.
6. **Sonlar ustida matn amallari.** `A->B`, `oct` va qo'shib yozish eng oson matn orqali bajariladi, keyin natija yana songa aylantiriladi. Boshdagi nollar shu paytda tushib qoladi. Bu ma'lumotda 2-qismda bunday holat chiqmaydi, lekin kod uni ham to'g'ri ishlaydi.
7. **Javobni mustaqil tekshirish.** BFS'siz usul: to'plamdagi *hamma* songa hamma tugmani bosamiz va to'plam o'zgarmay qolguncha takrorlaymiz. Sekinroq, lekin sodda, va u ham 30 414 900 beradi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
