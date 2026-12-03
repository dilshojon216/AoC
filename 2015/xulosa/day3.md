# 📝 2015 · 3-kun: Perfectly Spherical Houses

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day3.html) · [Masala sharti](https://adventofcode.com/2015/day/3)

**Kod:** [Java](../java/src/day3/Day3.java) · [Python](../python/day3.py) · [Go](../go/days/day3.go) · [Rust](../rust/src/days/day3.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **To'plam (set) takrorlarni o'zi tashlaydi.** Har bir uyni nechta sovg'a olganini sanash shart emas, faqat «bo'lganmi?» degan savol bor. Shuning uchun koordinatalarni `set` / `HashSet` ga qo'shib, oxirida uning hajmini olamiz. Vaqt O(n), xotira esa turli uylar soniga teng.
2. **Kalit turi muhim.** Java yechimi koordinatani `"3x-5"` satriga aylantiradi. Bu ishlaydi, lekin har qadamda yangi satr yaratiladi. Python'da `(x, y)` kortej, Go'da `struct{x, y int}`, Rust'da `(i32, i32)` to'g'ridan-to'g'ri hash qilinadi: tezroq va xato qilish qiyinroq.
3. **Yo'nalishlar jadvali.** Python'dagi `MOVES = {"^": (0, 1), ...}` lug'ati to'rtta `if` ni bitta qidiruvga almashtiradi. Go va Rust'da `switch` / `match` ham xuddi shunday aniq ishlaydi.
4. **2-qism: bo'lish va birlashtirish.** Juft indekslar Santaga, toqlari Robo-Santaga tegishli. Python'da bu `text[0::2]` va `text[1::2]`, Rust'da `step_by(2)` va `skip(1).step_by(2)`. Ikki yo'l mustaqil, shuning uchun ularni ketma-ket yurib, bitta umumiy to'plamga yozsak bo'ladi (animatsiyada aynan shunday). Natija to'plamlar birlashmasi.
5. **Boshlang'ich uy ham hisob.** (0, 0) uyi yurishdan oldin sovg'a oladi, shuning uchun to'plam bo'sh emas, shu nuqta bilan boshlanadi. `>` misolida javob 1 emas, 2 bo'lishining sababi shu.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
