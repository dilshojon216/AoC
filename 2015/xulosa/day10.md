# 📝 2015 · 10-kun: Elves Look, Elves Say

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day10.html) · [Masala sharti](https://adventofcode.com/2015/day/10)

**Kod:** [Java](../java/src/day10/Day10.java) · [Python](../python/day10.py) · [Go](../go/days/day10.go) · [Rust](../rust/src/days/day10.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Satrni qayta-qayta qo'shish O(n²).** Eski Java versiyasi `result = result + count + digit` qilardi. Java'da satr o'zgarmas, shuning uchun har bir qo'shishda butun satr yangidan nusxalanadi. 50-qadamda 4,7 million belgili satr uchun bu trillionlab nusxalash degani, 2-qism tugamasdi. `StringBuilder` bilan har bir qadam O(n) bo'ldi.
2. **Har tilning «bufer»i.** Python'da qismlarni ro'yxatga yig'ib, oxirida bitta `"".join(out)`. Go'da `[]byte` va `append`, Rust'da `Vec<u8>` va `push`, ikkalasida ham `with_capacity` / `make(..., 0, 2n)` bilan oldindan joy ajratiladi. Natija: Rust ~40 ms, Go ~120 ms, Python ~1,8 s.
3. **Run-length encoding.** Algoritm ikki ko'rsatkich (i, j) bilan ishlaydi: `j` bir xil raqamlar oxirigacha yuguradi, keyin `i = j`. Har bir belgi bir marta ko'riladi. Rust'da buni tayyor `chunk_by` qiladi.
4. **Raqamlar 3 dan oshmaydi.** Agar boshlang'ich qatorda 4 ta bir xil raqam ketma-ket bo'lmasa, keyin ham hech qachon bo'lmaydi. Shuning uchun guruh uzunligi doim bitta raqam (1, 2 yoki 3). Rust versiyasi `b'0' + len` bilan raqam yozadi, `to_string()` ajratmasi yo'q.
5. **Eksponensial o'sish va Conway doimiysi.** Uzunlik har qadamda λ ≈ 1,3036 baravar oshadi (grafikda to'g'ri chiziq, chunki shkala logarifmik). demo qatorda 50-qadamda 4,7 million bayt, 60-qadamda esa ~66 million bo'lardi. Faqat oxirgi ikki qatorni xotirada saqlash kifoya.
6. **2-qism 1-qismdan davom etadi.** Java yechimi 40-natijani qayta ishlatib, yana 10 qadam qo'shadi. Bizning `play(text, 50)` esa boshidan hisoblaydi, oddiyroq, lekin 40 qadam ikki marta bajariladi. Tezlik muhim bo'lsa, oraliq natijani saqlab qo'yish kerak.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
