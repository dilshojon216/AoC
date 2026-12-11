# 📝 2026 · 11-kun: Sprawling Warehouse

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day11.html) · [Masala sharti](https://adventofcode.com/2026/day/11)

**Kod:** [Java](../java/src/day11/Day11.java) · [Python](../python/day11.py) · [Go](../go/days/day11.go) · [Rust](../rust/src/days/day11.rs) · [JavaScript](../javascript/day11/lib.js)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Regex'siz o'qish.** Qatorning 3-so'zi buyruq turini aytadi: `acc` bo'lsa `acc + X`, son bo'lsa `X - acc`. Shart doim `if` so'zidan keyin keladi. So'zlarga bo'lish yetarli.
2. **1-qism oddiy simulyatsiya.** 2026 dan boshlab qatorlarni tepadan pastga bajaramiz, shart bajarilmasa qatorni o'tkazib yuboramiz.
3. **Sonlar kattaligi.** Kiritmadagi sonlar ~10¹⁴ gacha. Bu 64-bitga ham, JavaScript `Number` ga ham (2⁵³ gacha aniq) sig'adi, BigInt kerak emas.
4. **2-qismda teskari yurish.** Javoblar soni 10¹⁴ tartibida, ularni birma-bir tekshirib bo'lmaydi. Shuning uchun maqsaddan, ya'ni [2026, 2026] oraliqdan boshlab, dasturni oxiridan boshiga yurgizamiz va "qaysi qiymatlar bu yerga olib keladi" degan oraliqlar to'plamini saqlaymiz.
5. **Bitta buyruqning teskarisi.** `acc + X` oraliqni −X ga suradi. `X - acc` uni ag'daradi: [a, b] → [X−b, X−a]. Shartli qatorda ikki qism birlashadi: shart bajarilmaydigan zonada oraliq o'zgarmaydi, bajariladigan zonada surilgan yoki ag'darilgani olinadi.
6. **Birlashtirish muhim.** Har bir shart oraliqlar sonini ko'pi bilan 2 barobar oshiradi. Yonma-yon oraliqlarni har qadamda birlashtirganimiz uchun eng ko'pi 90 364 ta bo'ldi, Rust'da yechim bir necha millisekundda tugaydi.
7. **"Cheksiz" chegara.** Shart zonalari bir tomondan ochiq. Ularni 10¹⁸ bilan, JavaScript'da esa aniqlik yo'qolmasligi uchun 2⁵⁰ bilan cheklaymiz. Javob chekli chiqdi: hech bir oraliq shu chegaraga tegmadi.
8. **Tekshiruv.** Topilgan oraliqlardan tasodifiy 2000 tasining chetlari va o'rtasini oldinga yurgizib ko'rdik, hammasi 2026 berdi. Natija: 1-qism **223195049**, 2-qism **193748001368218**.

> Animatsiyadagi sonlar o'zimiz tuzgan demo ma'lumotga tegishli.
