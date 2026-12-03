# 📝 2015 · 5-kun: Doesn't He Have Intern-Elves For This?

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day5.html) · [Masala sharti](https://adventofcode.com/2015/day/5)

**Kod:** [Java](../java/src/day5/Day5.java) · [Python](../python/day5.py) · [Go](../go/days/day5.go) · [Rust](../rust/src/days/day5.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Har bir qoida alohida funksiya.** «Yaxshi satr» shartini kichik predikatlarga bo'lish (unli, juft harf, taqiq) kodni o'qishni ham, sinashni ham osonlashtiradi. Yakuniy hisob esa oddiy `filter(...).count()`.
2. **Backreference faqat ba'zi tillarda bor.** Java va Python'da 2-qism ikki qatorlik regex: `([a-z]{2}).*\1` va `([a-z]).\1`. Go'ning `regexp` paketi (RE2) va Rust'ning std kutubxonasi buni qo'llamaydi, shuning uchun port qilganda qoidalarni qo'lda, indekslar bilan yozdik.
3. **«Ustma-ust emas» sharti.** `aaa` satrida `aa` ikki marta bor, lekin ular bitta `a` ni bo'lishadi. Shuning uchun ikkinchi juftlikni `i+2` pozitsiyadan qidiramiz. Regex'dagi `.*` ham xuddi shu ishni qiladi: birinchi juftlik iste'mol qilingandan keyin qidiradi.
4. **Murakkablik.** 1-qism har satr uchun O(L). 2-qismdagi oddiy usul O(L²), lekin L = 16 bo'lgani uchun buning ahamiyati yo'q. Katta satrlar uchun juftlik birinchi uchragan joyini `HashMap` da saqlab, O(L) qilish mumkin.
5. **Java'dagi ortiqcha ish.** Asl yechim har chaqiriqda `Pattern.compile` qiladi va 26 ta `"aa".."zz"` satrini `contains` bilan tekshiradi. Natija to'g'ri, lekin regex'ni bir marta kompilyatsiya qilish va qo'shni harflarni bitta sikl bilan solishtirish tezroq. Port qilingan versiyalarda shunday qildik.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
