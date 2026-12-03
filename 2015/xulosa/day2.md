# 📝 2015 · 2-kun: I Was Told There Would Be No Math

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day2.html) · [Masala sharti](https://adventofcode.com/2015/day/2)

**Kod:** [Java](../java/src/day2/Day2.java) · [Python](../python/day2.py) · [Go](../go/days/day2.go) · [Rust](../rust/src/days/day2.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Avval parse, keyin hisob.** Har bir qator `split("x")` bilan uchta songa aylanadi. Python'da `parse()`, Go'da `day2Boxes()`, Rust'da `boxes()` iteratori shu ishni bitta joyda bajaradi, ikkala qism uni qayta ishlatadi. Java yechimi faylni ikki marta ochib, parse'ni takrorlaydi.
2. **Uchta tomon yetarli.** Qutining 6 tomoni bor, lekin ular juft-juft teng: `lw, wh, hl`. Shuning uchun yuza `2·(lw+wh+hl)`, zaxira esa shu uchtadan eng kichigi.
3. **Avval misolni tekshiring.** 2-qismdagi eski formula `l*w*h + (l+w+h)` ishonchli ko'rinadigan, lekin noto'g'ri javob bergan. `2x3x4` misoli 34 berishi kerak edi, eski formula esa 33 berardi. Shu bir qatorlik tekshiruv xatoni darhol ko'rsatgan bo'lardi. Hozir Rust'dagi `#[cfg(test)]` testlari 34 va 14 ni tekshiradi.
4. **Saralash hiylasi.** Eng kichik ikki o'lchamni topishning oson yo'li uchala sonni saralash: `l, w, h = sorted(...)`. Shunda eng kichik tomon `l·w`, eng kichik perimetr `2·(l+w)` bo'ladi.
5. **Son turi.** Jami 3 922 127 atrofida, bu `int` ga bemalol sig'adi. Rust'da baribir `u64` ishlatildi, chunki hajmlar yig'indisi tez o'sadi va AoC'da toshib ketish (overflow) jim xato beradi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
