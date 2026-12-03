# 📝 2015 · 13-kun: Knights of the Dinner Table

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day13.html) · [Masala sharti](https://adventofcode.com/2015/day/13)

**Kod:** [Java](../java/src/day13/Day13.java) · [Python](../python/day13.py) · [Go](../go/days/day13.go) · [Rust](../rust/src/days/day13.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Bu «davra» ko'rinishidagi kommivoyajer masalasi.** Mehmonlar soni kichik (odatda 8 ta), shuning uchun barcha tartiblarni sinab chiqish (brute force) eng oddiy va ishonchli yo'l. 8 kishida 7! = 5 040 ta, «Me» bilan 8! = 40 320 ta tartib. Har birini hisoblash O(n), bir zumda tugaydi.
2. **Simmetriyadan foydalanish.** Davra stolini aylantirsak, qo'shnilar o'zgarmaydi. Shuning uchun birinchi mehmonni joyida qoldirib, faqat qolganlarini almashtiramiz: n! o'rniga (n−1)! tartib. Python/Go/Rust shunday qiladi. Java versiyasi esa barcha n! tartibni xotirada ro'yxat qilib yaratadi. Javob bir xil, lekin ish n marta ko'p. Ko'zgu simmetriyasini (soat yo'nalishi va teskarisi) ham hisobga olsak, yana 2 marta kamaytirish mumkin.
3. **Yo'naltirilgan bahoni juftlik bahosiga aylantirish.** `happy[a][b]` va `happy[b][a]` har xil. Lekin yonma-yon o'tirganda ikkalasi ham qo'shiladi. Shuning uchun stolning har bir «qirrasi» qiymati `a→b + b→a`. Java har bir kishi uchun chap va o'ng qo'shnini qo'shadi, biz esa har bir juftlikni bir marta ikkala yo'nalishda qo'shamiz. Natija bir xil.
4. **Java'dagi 1-xato: `matches()` va qator oxiridagi nuqta.** Regex `…sitting next to (\w+)` bilan tugaydi, qatorlar esa `.` bilan. `matches()` butun qatorning mos kelishini talab qiladi, shuning uchun birorta ham qator o'qilmadi va javob 0 chiqdi. `find()` ga almashtirildi. Python'da regex oxiriga `\.` qo'shildi.
5. **Java'dagi 2-xato: kalit formati mos emas edi.** Baxt jadvali `Map<String,Integer>` da satr kalit bilan saqlangan, lekin `put` bir ko'rinishda, `getOrDefault` boshqa ko'rinishda yasalgan. Natijada har bir qidiruv 0 qaytargan va xato jim o'tib ketgan. Endi ikkalasi ham `name + " -> " + neighbour`. Portda bunday xato tug'ilmasligi uchun tuzilmali kalit ishlatildi: Python'da `(a, b)` tuple, Go'da `[2]string`, Rust'da `(String, String)`.
6. **2-qism deyarli bepul.** «Me» uchun jadvalga yozuv qo'shish shart emas: `get(..., 0)` / Go map'ning nol qiymati / `unwrap_or(&0)` yo'q kalitni 0 deb oladi. Shunchaki ro'yxatga yana bir ism qo'shiladi. Javob odatda kamayadi (misolda 330 → 286), chunki «Me» eng yaxshi juftliklardan birini ajratib yuboradi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
