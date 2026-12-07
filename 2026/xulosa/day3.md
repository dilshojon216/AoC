# 📝 2026 · 3-kun: Foggy Forest

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day3.html) · [Masala sharti](https://adventofcode.com/2026/day/3)

**Kod:** [Java](../java/src/day3/Day3.java) · [Python](../python/day3.py) · [Rust](../rust/src/days/day3.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **To'rt burchakni qidirmang, ikkitasini tanlang.** 1 121 daraxtdan to'rttasini tanlash ≈ 65 milliard variant. Kvadrat esa bitta tomoni bilan to'liq aniqlanadi, shuning uchun juftlik tanlab, qolgan ikki burchakni **hisoblab** tekshirish yetadi. 1-qismda bir qatordagi juftliklar atigi 5 290 ta, ulardan 3 775 tasida pastki qator xarita ichida. 2-qismda tartiblangan juftliklar 1 121 × 1 120 = 1 255 520 ta.
2. **90 gradusga burish: `(dr, dc) → (dc, −dr)`.** Tomon vektori `p → q` bo'lsa, qolgan burchaklar `q + (dc, −dr)` va `p + (dc, −dr)`. Faqat butun sonlar: ildiz, burchak yoki kasr kerak emas, shuning uchun yaxlitlash xatosi ham yo'q. 1 255 520 juftlikdan faqat 43 210 tasida (3,4%) uchinchi burchak daraxt bo'lib chiqadi, to'rtinchisini ham topganlari 3 236 ta.
3. **4 marta sanash tuzog'i.** Har bir kvadratning to'rtta tomoni bir xil yo'nalishda aylanadi va har biri alohida `(p, q)` juftlik sifatida uchraydi. Demak xom hisob 3 236, javob esa 3 236 / 4 = **809**. 1-qismda bunday muammo yo'q: har kvadratning faqat bitta *yuqori* tomoni bor (`a < b`).
4. **Qidirish tez bo'lsin: to'r yoki `set`.** «Shu katakda daraxt bormi?» savoli millionlab marta beriladi. 2-qismda Python va Rust daraxtlar to'plamidan (`set` / `HashSet`) qidiradi, Java, Go va JavaScript esa to'rdan indeks bilan o'qiydi, hammasi O(1). Chegaradan chiqish: to'plamda yo'q koordinata o'z-o'zidan «daraxt emas», indeks bilan o'qiydigan tillarda esa avval chegara tekshiriladi. 1-qismda Java va Rust `below` xaritadan chiqishi bilan `break` qiladi.
5. **Bu o'rmonda «sun'iy ekish» izi bor.** Demo xarita 120×120, daraxt zichligi 7,8%. Daraxtlar tasodifiy sochilgan bo'lsa, to'rga parallel kvadratlar taxminan 568 820 × p⁴ ≈ **21** ta bo'lardi, bu yerda **95**. Hamma burilishlar bo'yicha kutilma 17 278 800 × p⁴ ≈ 635, haqiqatda 809. Demo xaritaga kvadratlar ataylab «ekilgan», farq shundan.
6. **Qiya kvadratlar ham ko'p.** 809 tadan 95 tasi to'rga parallel (1-qism bilan aynan mos bo'lishi yaxshi tekshiruv), 714 tasi qiya. Misollar bilan ham mos: 7×7 xaritada 5 ta parallel va 1 ta «romb», jami 6.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
