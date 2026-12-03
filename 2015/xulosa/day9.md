# 📝 2015 · 9-kun: All in a Single Night

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day9.html) · [Masala sharti](https://adventofcode.com/2015/day/9)

**Kod:** [Java](../java/src/day9/Day9.java) · [Python](../python/day9.py) · [Go](../go/days/day9.go) · [Rust](../rust/src/days/day9.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Bu kichik Travelling Salesman masalasi.** Umumiy holda u NP-qiyin, lekin n = 8 da to'liq qidiruv atigi 8! = 40 320 marshrut × 7 qo'shish. Bu soniyaning ulushida tugaydi. Kirish hajmiga qarab algoritm tanlash AoC'ning asosiy ko'nikmasi.
2. **Bitta o'tishda ikkala javob.** Min va max'ni bitta tsiklda yangilab boramiz. Go va Rust'dagi rekursiya `best` / `worst` ni birga hisoblaydi. Python'da `min()` va `max()` generatorni ikki marta aylantiradi, bu soddaroq, lekin ishni ikki baravar qiladi.
3. **Hamma marshrutni xotirada saqlash shart emas.** Java yechimi avval 40 320 ta `ArrayList` quradi, keyin uzunliklar ro'yxatini, keyin stream bilan min/max oladi. Python'dagi `yield` generator, Go va Rust'dagi rekursiv DFS esa faqat joriy yo'lni saqlaydi: xotira O(n).
4. **Kalit turi muhim.** Java'da masofa `"A->B"` satr kaliti bilan, ya'ni har bir qadamda yangi satr yig'ib qidiriladi. Python'da tuple `(a, b)`, Go'da `[2]string` massiv kalit. Rust'da shaharlarni indekslarga o'girib, `dist[i][j]` jadvalidan foydalandik: hash ham, satr ham yo'q.
5. **Simmetriya va kesish.** Har bir marshrut teskari yo'nalishda yana bir marta uchraydi (A→B→C va C→B→A bir xil uzunlik). Gistogrammadagi har bir ustun shuning uchun juft sonda. Kattaroq n uchun yarmini tashlash yoki «joriy yig'indi allaqachon eng yaxshisidan katta bo'lsa to'xtash» (branch and bound) qo'l keladi. Kattaroq n uchun esa Held-Karp DP: O(n² · 2ⁿ).
6. **Tartib tillarda har xil.** Python `permutations(sorted(...))` leksikografik tartibda beradi. Java `HashSet` dan olgani uchun tartibi boshqacha. Javob o'zgarmaydi, lekin «birinchi topilgan eng qisqa marshrut» har xil bo'lishi mumkin. Animatsiya saralangan, leksikografik tartibda yuradi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
