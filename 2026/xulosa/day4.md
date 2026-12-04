# 📝 2026 · 4-kun: Perilous Pier

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day4.html) · [Masala sharti](https://adventofcode.com/2026/day/4)

**Kod:** [Java](../java/src/day4/Day4.java) · [Python](../python/day4.py) · [Rust](../rust/src/days/day4.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Masala aslida «satrning eng qisqa davri».** `p` mos keladi, agar `i % p` bir xil bo'lgan barcha o'rinlarni bitta rang bilan bo'yab bo'lsa. 1-qismda 3 971 ta qisqa barkod uchun davrlar yig'indisi **8 081**. Shundan 2 119 tasi bitta buyruq bilan chiqadi, 185 tasini esa umuman qisqartirib bo'lmaydi (davr = uzunlik).
2. **Joker belgi qo'shni solishtirishni buzadi.** `r?g` da `p = 1`: `r~?` ham, `?~g` ham mos, lekin `r` va `g` mos emas. «Mos kelish» tranzitiv emas, shuning uchun butun guruhni tekshirish kerak. Faqat `code[i]` bilan `code[i+p]` ni solishtirsak, 870 ta barkodda javob xato chiqadi: 1-qism 6 243 chiqadi (to'g'risi 8 081). 2-qismda bu ma'lumotda javob tasodifan bir xil chiqadi (1 423), ya'ni uzun satr bu xatoni yashirib qoladi. Shu sababli KMP'ning prefiks-funksiyasi ham to'g'ridan to'g'ri ishlamaydi.
3. **2-qism: algoritm o'sha, faqat ma'lumot boshqa.** Qator uzilishlari olib tashlansa, 20 000 belgili bitta barkod qoladi (66,1% i `?`). Aynan o'sha `shortest_period` funksiyasi **1 423** beradi. Funksiyani 1-qismda alohida yozib qo'yganimiz uchun 2-qism bir qator bo'ldi.
4. **Noto'g'ri `p` juda tez fosh bo'ladi.** Eng yomon holat 1 423 × 20 000 ≈ 28 million belgi. Aslida 1 422 ta noto'g'ri `p` uchun jami atigi **10 869** belgi ko'riladi: o'rtacha 8 ta, eng ko'pi 43 ta. Faqat to'g'ri javob butun satrni (20 000 belgi) oxirigacha o'qiydi. Erta to'xtash (early exit) hamma farqni qiladi.
5. **Davr uzunlikni bo'lishi shart emas.** 20 000 / 1 423 ≈ 14,1: oxirgi takror 78 belgida kesiladi. 1-qismda ham 1 146 ta barkodning davri uzunligining bo'luvchisi emas. Faqat bo'luvchilarni sinash xato javob berardi.
6. **Javobni mustaqil tekshirish oson.** Har ustundan bitta ma'lum rangni olib 1 423 belgili buyruqni quramiz (3 ta ustunda hamma belgi `?`, ya'ni rang ixtiyoriy) va uni takrorlab butun satr bilan solishtiramiz. Minimallik esa kichikroq har bir `p` da ziddiyat topilganidan kelib chiqadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
