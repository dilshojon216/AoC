# 📝 2026 · 6-kun: Obscured Airfield

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day6.html) · [Masala sharti](https://adventofcode.com/2026/day/6)

**Kod:** [Java](../java/src/day6/Day6.java) · [Python](../python/day6.py) · [Rust](../rust/src/days/day6.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Faqat ulanishlar berilgan.** 81 ta chiroq: 9×9 setka (9² = 81). Ro'yxatda 73 ta qator va 144 ta sim bor. Har sim bitta tomondan yozilgan, shuning uchun grafni ikki tomonlama qilib o'qiymiz. Raqamlar aralash, shu sababli joyni raqamdan emas, faqat tuzilmadan topamiz.
2. **Burchak: ulanishi 2 ta bo'lgan chiroq.** Ichki chiroqda 4, chetdagida 3, burchakdagida 2 ta sim bor. Bu ma'lumotda: 49 ta ichki, 28 ta chet (4·(9−2)), 4 ta burchak.
3. **Masofa joyni oshkor qiladi (BFS).** Setkada burchakdan qadamlar soni |Δx| + |Δy| ga teng. Markaz (4, 4) har burchakdan aynan **8** qadam narida turadi. To'rt burchakdan BFS qilib, hammasida 8 chiqqan chiroqni topamiz: **10**.
4. **Nechta burchak kerak?** Birinchi burchakdan 8 qadamdagilar butun diagonal (9 ta). Qarama-qarshi burchak shu diagonalni takrorlaydi (9 ta), yangi narsa bermaydi. Yonma-yon burchak diagonalni **1** ta chiroqqa tushiradi. Kodda to'rttasi ham tekshiriladi (sodda va xavfsiz), lekin yonma-yon ikkitasi ham yetardi.
5. **2-qism: masofadan koordinata.** A burchakdan masofa `dA = x + y`, yonma-yon B burchakdan `dB = (8 − x) + y`. Ikkisidan `x = (dA − dB + 8) / 2` va `y = (dA + dB − 8) / 2`. Surat doim juft, shuning uchun koordinatalar butun chiqadi.
6. **Yo'nalishni uchta nuqta aniqlaydi.** A burchakni tanlash o'zboshimcha, shu sababli setka burilgan yoki ko'zgudagidek chiqishi mumkin (8 xil holat). Bir to'g'ri chiziqda yotmaydigan uchta nuqta 2×2 matritsani bir qiymatli beradi. Bu ma'lumotda `M = [[0, -1], [-1, 0]]`, determinant -1. Sakkiz holatni sinash o'rniga chiziqli tenglamani yechdik.
7. **Javobni mustaqil tekshirish.** Matritsa butun sonlardan iborat va M·Mᵀ = I: bu haqiqiy burish yoki ko'zgu. Sakkiz holatdan uch nuqtaga mos keladiganini topib qo'llasak ham 777-chiroq **23,56** ga tushadi. Markaz uchun: (4, 4) joydagi chiroq ham 10.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
