# 📝 2015 · 21-kun: RPG Simulator 20XX

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day21.html) · [Masala sharti](https://adventofcode.com/2015/day/21)

**Kod:** [Java](../java/src/day21/Day21.java) · [Python](../python/day21.py) · [Go](../go/days/day21.go) · [Rust](../rust/src/days/day21.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Qidiruv fazosini avval sanab chiqing.** 5 qurol × 6 zirh varianti × 22 uzuk to'plami = atigi **660** ta jihoz to'plami. Bunday hajmda aqlli algoritm shart emas: hammasini sinash eng ishonchli yo'l.
2. **«Ixtiyoriy» narsani nol narsa bilan almashtiring.** Zirhsiz holatni `(0, 0, 0)` degan bepul zirh qilib qo'ysak, kodda alohida `if` qolmaydi.
3. **Jangni simulyatsiya qilmang, hisoblang.** Har ikki tomonga kerakli zarbalar soni `ceil(hp / zarar)`. O'yinchi birinchi uradi, shuning uchun tenglik ham g'alaba.
4. **Qimmat bo'lgani yutadi degani emas.** Eng arzon g'alaba **91** tilla (zarar 7, zirh 3), eng qimmat mag'lubiyat **158** tilla (zarar 9, zirh 0). Eng arzon g'alabadan qimmatroq, lekin baribir yutqazadigan **46** ta to'plam bor: pul qaysi ko'rsatkichga ketgani muhim.
5. **Ikkinchi qism ko'pincha bitta shartning teskarisi.** `min` o'rniga `max`, `wins` o'rniga `not wins`. Qidiruvni funksiyaga ajratsak, 2-qism bir necha qator.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
