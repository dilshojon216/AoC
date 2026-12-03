# 📝 2015 · 17-kun: No Such Thing as Too Much

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day17.html) · [Masala sharti](https://adventofcode.com/2015/day/17)

**Kod:** [Java](../java/src/day17/Day17.java) · [Python](../python/day17.py) · [Go](../go/days/day17.go) · [Rust](../rust/src/days/day17.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **«Olamiz yoki olmaymiz» rekursiyasi.** Har bir idish uchun ikki shox bor: olsak, `left` idish hajmiga kamayadi va keyingi idishga o'tamiz; olmasak, `left` o'zgarmaydi. `left == 0` bo'lsa, bitta usul topildi. Bu «subset sum» masalasining sanash ko'rinishi.
2. **Kesish (pruning) ishni 17 barobar kamaytiradi.** Kesishsiz daraxtda 2²¹ − 1 = 2 097 151 ta chaqiruv bo'lardi (2²⁰ = 1 048 576 ta to'plam). `left < 0` bo'lganda va 150 ga yetganda darrov qaytish tufayli demo ma'lumotda atigi **120 267** ta chaqiruv bo'ladi: 60 133 tasi shoxlanadi, 29 644 tasi to'lib ketib kesiladi, 29 431 tasida idishlar tugaydi, 1 059 tasi aynan 150 ga tushadi.
3. **Bir xil o'lchamli idishlar alohida sanaladi.** Demo ma'lumotda 18 va 23 litrlik idishlardan ikkitadan bor. Rekursiya idishlarni o'lchami emas, **indeksi** bo'yicha tanlaydi, shuning uchun ular avtomatik ravishda alohida hisoblanadi. Agar faqat o'lchamlar to'plamini sanasak, 1059 o'rniga 617 chiqardi va javob xato bo'lardi.
4. **2-qism uchun qidiruvni qaytadan yozish shart emas.** Xuddi shu rekursiyaga `used` (nechta idish olingani) parametri qo'shiladi va har bir topilgan yo'l `ways[used]` ga yoziladi. Demo ma'lumotda `ways` = [0, 0, 0, 0, 22, 217, 482, 295, 43, 0, …]. Eng kam idish soni 4 ta, ular bilan 22 ta usul bor. Eng ko'pi 8 ta idish.
5. **1-qism javobi = `ways` yig'indisi.** 22 + 217 + 482 + 295 + 43 = 1059. Ya'ni bitta qidiruv ikkala javobni beradi, sahifa ham ikkalasini bitta yurishda hisoblaydi.
6. **Tartib ham muhim.** Idishlarni kattadan kichikka saralasak, chaqiruvlar soni 84 635 ta bo'ladi, kichikdan kattaga saralasak 230 511 ta (asl tartibda 120 267). Javob o'zgarmaydi, faqat ish hajmi o'zgaradi. 20 ta idish uchun bu farq sezilmaydi, lekin kattaroq inputda ahamiyatli bo'ladi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
