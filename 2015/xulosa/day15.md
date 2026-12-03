# 📝 2015 · 15-kun: Science for Hungry People

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day15.html) · [Masala sharti](https://adventofcode.com/2015/day/15)

**Kod:** [Java](../java/src/day15/Day15.java) · [Python](../python/day15.py) · [Go](../go/days/day15.go) · [Rust](../rust/src/days/day15.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Barcha taqsimotlarni sinash yetarli darajada kichik.** 100 qoshiqni 4 ingredientga bo'lishning usullari soni «yulduzlar va to'siqlar» formulasi bilan `C(103, 3) = 176 851`. Misoldagi 2 ingredientda atigi 101 ta. Har birini tekshirish bir necha amal, shuning uchun to'liq qidiruv (brute force) eng oddiy va ishonchli yo'l.
2. **Oxirgi ingredient qolganini oladi.** Birinchi n−1 ingredientga 0 dan qolgan qoshiqlargacha qiymat beriladi, oxirgisiga esa `100 − yig'indi`. Shunda yig'indi doim 100 bo'ladi: tekshirish ham, behuda kombinatsiyalar ham yo'q. Python'da bu rekursiv generator (`splits`), Java/Go/Rust'da rekursiv `best` funksiyasi.
3. **Manfiyni 0 ga aylantirish ko'p retseptni «o'ldiradi».** Demo ma'lumotda 176 851 ta retseptdan **157 722** tasida (≈ 89.2%) kamida bitta yig'indi ≤ 0 va butun ko'paytma 0. Ball faqat to'rttala xususiyat muvozanatda bo'lganda musbat. Eng yaxshisi: Un 12, Shakar 30, Moy 22, Kakao 36 → **6 168 960**.
4. **2-qism: kaloriya ko'paytmaga kirmaydi, u filtr.** Ball avvalgidek hisoblanadi, faqat kaloriyasi 500 bo'lmagan retseptlar tashlab yuboriladi. Demo ma'lumotda bunday retseptlar **496** ta, ulardan **26** tasining bali musbat. Eng yaxshisi 46 / 4 / 29 / 21 → **1 375 920**.
5. **Kaloriya sharti qidiruvni kuchli toraytiradi.** 176 851 ta taqsimotdan atigi 496 tasi aynan 500 kaloriya beradi. Bir xil kaloriyali ingredientlar bo'lsa, bu shartni qo'lda soddalashtirib, qidiruvni yana ham qisqartirish mumkin, lekin umumiy kod istalgan input bilan ishlaydi.
6. **Tezlik va son turi.** Ikkala qism birga Go va Rust'da taxminan 3–6 ms, Python'da esa ≈ 300–400 ms ishlaydi: Python har bir retsept uchun yangi tuple yaratadi va `zip`/`sum` bilan aylanadi. Ball 32 bitlik `int` ga sig'masligi mumkin (masalan 500⁴ ≈ 6,25·10¹⁰), shuning uchun Java'da `long`, Rust'da `i64` ishlatilgan. Go'da `int` 64 bitlik.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
