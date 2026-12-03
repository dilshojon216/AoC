# 📝 2015 · 1-kun: Not Quite Lisp

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day1.html) · [Masala sharti](https://adventofcode.com/2015/day/1)

**Kod:** [Java](../java/src/day1/Day1.java) · [Python](../python/day1.py) · [Go](../go/days/day1.go) · [Rust](../rust/src/days/day1.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **1-qismga sikl ham kerak emas.** Oxirgi qavat faqat `(` va `)` sonlariga bog'liq, tartibi ahamiyatsiz. Shuning uchun Python'da `text.count("(") - text.count(")")`, Go'da `strings.Count` bir qatorda yechadi. Baribir satr bir marta o'qiladi, ya'ni O(n).
2. **2-qism tartibga bog'liq.** Bu yerda «qachon» degan savol bor, shuning uchun belgilarni ketma-ket yurib, holatni (qavatni) saqlash kerak. −1 ga birinchi tushishda darhol `return` qilinadi, qolgan belgilarni o'qishning keragi yo'q.
3. **Indeks 1 dan sanaladi.** Masala pozitsiyani 1 dan boshlab so'raydi. Python'da `enumerate(text, start=1)`, Go va Rust'da `i + 1`. Java yechimida esa sanagich belgini o'qigandan keyin oshadi va tekshiruv keyingi aylanish boshida turadi, natija bir xil chiqadi. «Bittaga xato» (off-by-one) shu yerda eng oson yo'l qo'yiladigan xato.
4. **Satrni bo'lmasdan o'qish.** Java kodi `line.split("")` bilan har bir belgini alohida `String` qiladi, bu 7000 ta obyekt degani. Go'dagi `for _, ch := range input` yoki Rust'dagi `chars()` qo'shimcha xotirasiz yuradi. Kichik inputda farq sezilmaydi, lekin odat sifatida foydali.
5. **Grafik javobni tekshirishga yordam beradi.** Yo'l −1 chizig'ini 1227-belgida birinchi marta kesib o'tadi, oxirida esa 98-qavatda tugaydi. Ikkala javob ham grafikdan ko'rinib turadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
