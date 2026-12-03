# 📝 2015 · 23-kun: Opening the Turing Lock

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day23.html) · [Masala sharti](https://adventofcode.com/2015/day/23)

**Kod:** [Java](../java/src/day23/Day23.java) · [Python](../python/day23.py) · [Go](../go/days/day23.go) · [Rust](../rust/src/days/day23.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Interpretator = dastur sanagichi + registrlar + sikl.** `i` ko'rsatma raqamini saqlaydi, har buyruq qadamni (`step`) belgilaydi. 40 qatorli dastur uchun bundan boshqa narsa kerak emas.
2. **Nomga aldanmang.** `jio` «jump if odd» emas, «jump if **one**»: faqat registr aynan 1 bo'lsa sakraydi. Eng mashhur xato shu.
3. **Dastur nima qilayotganini o'qing.** Boshi katta son yasaydi (1-qismda **66**, 2-qismda **329**), oxiridagi sikl esa Collatz ketma-ketligi: juft bo'lsa yarmi, toq bo'lsa 3a+1. `b` shu qadamlar sonini sanaydi.
4. **Bitta boshlang'ich qiymat butun yo'lni almashtiradi.** `a = 0`: 166 ta ko'rsatma, `b = 27`. `a = 1`: 302 ta ko'rsatma, `b = 50`.
5. **Registr hajmini o'ylang.** `a` yo'lda **1 672** gacha ko'tariladi. Bu yerda 32 bit yetadi, lekin Collatz cho'qqisi oldindan noma'lum, shuning uchun `long` / `u64` xavfsiz tanlov.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
