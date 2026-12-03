# 📝 2015 · 18-kun: Like a GIF For Your Yard

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day18.html) · [Masala sharti](https://adventofcode.com/2015/day/18)

**Kod:** [Java](../java/src/day18/Day18.java) · [Python](../python/day18.py) · [Go](../go/days/day18.go) · [Rust](../rust/src/days/day18.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Hamma bir vaqtda yangilanadi: yangi to'r kerak.** Har bir chiroq *eski* holatga qarab hisoblanadi, natija alohida to'rga yoziladi. Agar shu to'rning o'zida joyida o'zgartirsak, keyingi chiroqlar allaqachon yangilangan qo'shnilarni ko'radi. Demo ma'lumotda bunday «joyida» yangilash 100 qadamdan keyin **3 912** beradi, to'g'ri javob esa **1 061**. Xato jim o'tadi: kod ishlaydi, faqat javob boshqa.
2. **Chegaradan tashqari = o'chiq.** Chetdagi chiroqlarda 5 ta, burchakdagilarda 3 ta qo'shni bor. Java va Go indeksni `0 ≤ r < n` bilan tekshiradi, Rust `saturating_sub` / `min` bilan diapazonni qisqartiradi, Python esa to'plam ishlatadi: tashqaridagi koordinata to'plamda yo'q, demak avtomatik «o'chiq».
3. **Yoniq chiroqlar tez kamayadi, keyin barqarorlashadi.** Boshida 5 023 ta yoniq (deyarli yarmi). 1-qadamdan keyin 2 774 ta qoladi, 10-qadamda 1 857, 50-qadamda 1 080. 100 qadam davomida jami 52 685 marta chiroq yondi va 56 647 marta o'chdi. Eng kam soni 45-qadamda: 969 ta.
4. **To'rtta buzilgan chiroq butun natijani o'zgartiradi.** Demo ma'lumotda boshida 3 ta burchak yoniq, 1 tasi o'chiq. Shuning uchun 2-qism 5 024 dan boshlanadi. Bu kichik farq qo'shnilarga, ular o'z qo'shnilariga tarqaladi. 100-qadamda 1-qismda 1 061, 2-qismda 1 070: farq 9. Burchaklarni har qadamdan *keyin* ham yoqish kerak, aks holda qoida ularni o'chirib qo'yadi.
5. **Tuzilma tezlikni belgilaydi.** Python yechimi yoniq chiroqlarni `set` ichida `(r, c)` juftlari sifatida saqlaydi: har bir qo'shni tekshiruvi tuple yaratadi va hash hisoblaydi. Ikki qism birga taxminan 1,3 s oladi. Java/Go/Rust oddiy `bool` massivdan foydalanadi: Rust ~25 ms, Go ~58 ms. Har qadamda 10 000 × 8 = 80 000 tekshiruv, 100 qadamda 8 million.
6. **Bitta funksiya, bitta bayroq.** Ikkala qism ham bir xil `run` funksiyasidan foydalanadi, faqat `stuck_corners` / `stuckCorners` bayrog'i farq qiladi. 2-qism uchun «Hayot o'yini» qoidasining o'zi o'zgarmaydi, faqat har qadamdan keyin 4 ta katak majburan yoqiladi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
