# 📝 2016 · 2-kun: Bathroom Security

[⬅️ 2016-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2016/day2.html) · [Masala sharti](https://adventofcode.com/2016/day/2)

**Kod:** [Java](../java/src/day2/Day2.java) · [Python](../python/day2.py) · [Go](../go/days/day2.go) · [Rust](../rust/src/days/day2.rs) · [JavaScript](../javascript/day2)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Tugma = koordinata.** Panelni `(qator, ustun)` to'riga aylantiramiz. `U` qatorni 1 ga kamaytiradi, `D` oshiradi, `L` va `R` esa ustunni o'zgartiradi. 1-kundagi yo'nalish jadvali shu yerda ham ishlaydi.
2. **Avval yangi joyni hisobla, keyin tekshir.** Yangi koordinata panel ichida bo'lsagina o'tamiz, aks holda joyida qolamiz. Burchaklar uchun alohida shart kerak emas, bitta tekshiruv hammasini qamrab oladi.
3. **Holat qatorlar orasida saqlanadi.** Har bir qator 5 dan emas, oldingi qator tugagan tugmadan boshlanadi. Qator tugagach, o'sha tugma kodga yoziladi.
4. **Formuladan ma'lumotga.** 1-qismda raqamni `qator * 3 + ustun + 1` formulasi bilan topish mumkin edi. 2-qismdagi romb shaklidagi panel bunday formulaga tushmaydi. Shuning uchun panelni rasm (satrlar ro'yxati) qilib yozdik: bo'sh joy `" "` tugma yo'qligini bildiradi. Endi ikkala qism bitta `press(text, pad)` funksiyasidan foydalanadi, farq faqat panelda.
5. **Chegara tekshiruvi har tilda boshqacha.** Python va JavaScript'da manfiy indeks xavfli: Python'da `pad[-1]` oxirgi qatorni qaytaradi, shuning uchun `0 <=` tekshiruvi shart. JavaScript'da `pad[-1]` qiymati `undefined` bo'ladi, `?.` bilan tekshirish qulay. Rust'da `usize` manfiy bo'lolmaydi: `wrapping_sub(1)` juda katta son beradi va `get()` uni `None` sifatida rad etadi.
6. **Javob son emas, satr.** 2-qism kodida `A`–`D` harflari bor, 1-qismda ham kod `0` bilan boshlanishi mumkin edi. Shuning uchun natija satr sifatida yig'iladi.

> Animatsiyadagi sonlar o'zimiz tuzgan demo ma'lumotga tegishli.
