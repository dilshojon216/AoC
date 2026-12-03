# 📝 2015 · 22-kun: Wizard Simulator 20XX

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day22.html) · [Masala sharti](https://adventofcode.com/2015/day/22)

**Kod:** [Java](../java/src/day22/Day22.java) · [Python](../python/day22.py) · [Go](../go/days/day22.go) · [Rust](../rust/src/days/day22.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **O'yin ham graf.** Tugun: (HP, mana, boss HP, uchta ta'sir taymeri). Qirra: tanlangan sehr, narxi sarflangan mana. «Eng kam mana» savoli eng qisqa yo'l savoliga aylanadi.
2. **Dijkstra birinchi g'alabani eng arzoni qiladi.** Navbatdan holatlar sarflangan mana bo'yicha chiqadi, shuning uchun boss yiqilgan birinchi holat javob. 1-qismda atigi **4 265** ta har xil holat ochildi.
3. **Ko'rilgan holatni tashlab yuboring.** Bir xil holatga qimmatroq yo'l bilan qayta kelishdan foyda yo'q. `seen` to'plami qidiruvni portlashdan saqlaydi.
4. **Qoidalar tartibi eng ko'p xato manbai.** Ta'sirlar ikkala navbat boshida ham ishlaydi; taymer shu paytda kamayadi, shuning uchun oxirgi navbatida tugagan sehrni darrov qayta qilish mumkin.
5. **Qiyin rejim narxni oshiradi.** 1-qism: **1269** mana, 9 ta sehr (Poison × 3, Recharge × 2, Magic Missile × 2, Drain × 1, Shield × 1). 2-qism: **1362** mana, 10 ta sehr (Magic Missile × 3, Poison × 3, Recharge × 2, Shield × 2), ochilgan holatlar 3 974 ta.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
