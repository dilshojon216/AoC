# 📝 2015 · 12-kun: JSAbacusFramework.io

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day12.html) · [Masala sharti](https://adventofcode.com/2015/day/12)

**Kod:** [Java](../java/src/day12/Day12.java) · [Python](../python/day12.py) · [Go](../go/days/day12.go) · [Rust](../rust/src/days/day12.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **1-qismga JSON parser kerak emas.** Sonlar qayerda turganining ahamiyati yo'q, shuning uchun matndan `-?\d+` regex bilan hamma sonni olib qo'shish yetadi. Bu bitta o'tish, O(n). Faqat minus belgisini unutmaslik kerak: `\d+` o'zi manfiy sonlarni musbat qilib qo'shib yuboradi.
2. **2-qismga esa tuzilma kerak.** «Qaysi obyekt ichida?» degan savol paydo bo'ldi, demak daraxtni rekursiv (DFS) aylanish kerak. Qoida faqat obyektlarga tegishli: `[1,"red",5]` massivi to'liq hisobga olinadi, `{"c":"red","b":2}` esa ichidagi hamma narsa bilan 0 ga aylanadi. Demo ma'lumotda 979 ta konteyner va 2 886 ta qiymat bor, chuqurlik atigi 7, shuning uchun rekursiya xavfsiz.
3. **Tillar orasidagi eng katta farq: standart kutubxona.** Python'da `json.loads` + `isinstance`, Go'da `encoding/json` + `switch v := node.(type)` yetarli bo'ldi. Rust'ning standart kutubxonasida JSON yo'q (serde tashqi crate), Java versiyasi ham kutubxonasiz yozilgan. Shuning uchun ikkalasida `pos` ko'rsatkichli ~60 qatorlik kichik rekursiv o'quvchi bor: har bir belgi turi (`{`, `[`, `"`, raqam) o'z funksiyasiga boradi.
4. **Oqimli o'quvchi «red» obyektni baribir oxirigacha o'qishi shart.** Python va Go butun daraxtni xotiraga olgan, shuning uchun `"red"` ni ko'rishi bilan 0 qaytaradi. Java/Rust o'quvchisi esa matn ustida yuradi: obyekt ichidan erta chiqib ketsa, `pos` noto'g'ri joyda qoladi. Shuning uchun u `red = true` deb belgilab qo'yadi, obyektni `}` gacha o'qiydi va faqat shundan keyin yig'indini tashlab yuboradi.
5. **Go'dagi kichik nozikliklar.** `encoding/json` hamma sonni `float64` qilib beradi. Butun sonlar 2⁵³ gacha aniq saqlanadi, bu inputga yetarli, lekin buni bilish kerak. `map` ni aylanish tartibi esa tasodifiy. Shunga qaramay `"red"` topilishi bilan 0 qaytarish to'g'ri: natija tartibga bog'liq emas, chunki bunday obyektning yig'indisi baribir tashlab yuboriladi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
