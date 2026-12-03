# 📝 2015 · 14-kun: Reindeer Olympics

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day14.html) · [Masala sharti](https://adventofcode.com/2015/day/14)

**Kod:** [Java](../java/src/day14/Day14.java) · [Python](../python/day14.py) · [Go](../go/days/day14.go) · [Rust](../rust/src/days/day14.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **1-qism uchun simulyatsiya shart emas, formula yetadi.** Harakat davriy: `sikl = f + r`. `t` soniyada `t / sikl` ta to'liq sikl (har birida `f` soniya uchish) va oxirgi chala siklda `min(t % sikl, f)` soniya uchish bor. Masofa = shu soniyalar × tezlik. Bu O(bug'ular) va poyga 2503 yoki milliard soniya bo'lsa ham bir xil tez.
2. **2-qism esa har bir soniyani talab qiladi.** Ochko «kim hozir oldinda» degan savolga bog'liq va peshqadam o'zgarib turadi, shuning uchun yopiq formula yo'q. Har soniya uchun formula bilan masofani hisoblaymiz: 2503 × 9 ≈ 22 500 amal, bir zumda tugaydi. Masofani har soniyada qaytadan hisoblash o'rniga uchayotganlarga `speed` qo'shib borish ham mumkin, lekin formulani qayta ishlatish 1-qism bilan bir xil kod va xato qilish ehtimoli kam.
3. **Durang: «hammasi» 1 ochko oladi.** Avval `lead = max(dists)` topiladi, keyin `d == lead` bo'lgan har biriga ochko beriladi. `argmax` / «birinchi topilgan eng katta» faqat bittasini qaytaradi va javob jim noto'g'ri chiqadi. Misolda durang faqat 1 marta (521-soniya), demo ma'lumotda esa 16 marta bo'ladi, birinchisi 1-soniyada.
4. **«Har soniya oxirida» → sikl 1 dan t gacha.** `t = 0` da hamma 0 km da, ya'ni hamma «peshqadam». 0 dan boshlasak, har bir bug'u bitta ortiqcha ochko oladi (off-by-one). Shuning uchun Python'da `range(1, t + 1)`, Java/Go'da `s = 1; s <= t`, Rust'da `1..=t`.
5. **Masofa g'olibi va ochko g'olibi har xil bo'lishi mumkin.** Demo ma'lumotda 1-qismni **Yulduz** yutadi (10360 km), lekin u 698 ochko oladi. **Ayoz** esa 10350 km uchgan bo'lsa ham, poyganing katta qismida oldinda bo'lgani uchun 1813 ochko bilan 2-qismni yutadi. Natija faqat oxirgi holatga emas, butun yo'lga bog'liq.
6. **O'qish (parsing) ikki xil yo'l bilan.** Java, Python va Go regex ishlatadi. Rust esa qatorni bo'shliqlar bo'yicha bo'lib, 3-, 6- va 13-so'zlarni oladi: format qat'iy bo'lganda bu oddiyroq va tashqi kutubxona kerak emas.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
