# 📝 2015 · 24-kun: It Hangs in the Balance

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day24.html) · [Masala sharti](https://adventofcode.com/2015/day/24)

**Kod:** [Java](../java/src/day24/Day24.java) · [Python](../python/day24.py) · [Go](../go/days/day24.go) · [Rust](../rust/src/days/day24.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Shartlar tartibi qidiruv tartibini beradi.** Avval yuk soni eng kam, keyin ko'paytma eng kichik. Shuning uchun o'lchamni 1 dan oshiramiz va birinchi yaroqli o'lchamda to'xtaymiz.
2. **Maqsad og'irlik oldindan ma'lum.** 26 ta yuk yig'indisi 1416: uch guruhda har biri **472**, to'rt guruhda **354**.
3. **Nomzodlar ko'p emas.** 1-qism: o'lchami 4 bo'lgan 14 950 ta kombinatsiyadan yig'indisi mos kelgani **1** ta. 2-qism: o'lcham 3, 2 600 dan **1** ta.
4. **Arzon filtr oldin, qimmat tekshiruv keyin.** Qolgan yuklar teng guruhlarga bo'linishini faqat ko'paytmasi hozirgi eng yaxshisidan kichik nomzodlar uchun tekshirish kifoya.
5. **Bo'linishni to'liq isbotlang.** To'rt guruhda qolgandan bitta mos to'plam topish yetmaydi: qolgan uchtasi ham bo'linishi kerak. Rekursiv `splits` shuni tekshiradi.
6. **Ko'paytma katta bo'ladi.** Javoblar **192 571 752** (guruh: 107, 118, 123, 124) va **1 631 964** (guruh: 107, 123, 124). Kattaroq inputlarda 32 bit yetmaydi, shuning uchun 64 bitli tur ishlatildi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
