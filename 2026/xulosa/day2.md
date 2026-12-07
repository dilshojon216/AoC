# 📝 2026 · 2-kun: Fulminating Farmland

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day2.html) · [Masala sharti](https://adventofcode.com/2026/day/2)

**Kod:** [Java](../java/src/day2/Day2.java) · [Python](../python/day2.py) · [Rust](../rust/src/days/day2.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Masofa = davriy farq, nol bo'lsa 6.** Nuqtalar 6 ta rangdan iborat halqa. Robot `cur` o'rinda, keyingi kerakli rang `next` o'rinda bo'lsa, masofa `(next − cur) mod 6`. Natija 0 chiqsa, bu «shu rangga o'tish» emas, balki «shu rangning *keyingi* nuqtasiga» o'tish, ya'ni to'liq sikl: 6. `vvvvvv` misoli buni ko'rsatadi: birinchi `v` qizildan 5 qadam, qolgan beshtasi 6 dan: 5 + 5 × 6 = 35. Demo ma'lumotdagi 1 000 ta sakrashning 184 tasi (18,4%) aynan 6 masofali, ya'ni shunday, ya'ni ketma-ket ikki marta bir xil rang.
2. **Modulo har tilda o'z tuzog'i bilan.** Python'da `%` doim manfiy bo'lmagan natija beradi, shuning uchun `(next − cur) % 6 or 6` yetadi. Java'da `%` manfiy bo'lishi mumkin (`−1 % 6 = −1`), shuning uchun `Math.floorMod` ishlatilgan. Rust'da indekslar `usize`, `next − cur` manfiy bo'lsa dastur panic qiladi, shuning uchun avval `n` qo'shiladi: `(next + n − cur) % n`. Go va JavaScript'da ham manfiy qoldiq chiqadi, u yerda `(next − cur + 6) % 6` yozilgan.
3. **1-qismdagi sakrashlar taqsimoti.** Demo ma'lumotda masofa 1 dan 6 gacha: 177, 138, 158, 167, 176, 184 marta. O'rtacha 3579 / 1000 ≈ 3,58. Masofa 6 faqat bir xil rang ketma-ket kelganda chiqadi.
4. **Nega «eng uzoqni tanlash» noaniqlikka olib kelmaydi.** Istalgan joydan 6 ta rangning masofalari aynan 1, 2, 3, 4, 5, 6 bo'ladi, har biri bir martadan. Shuning uchun qolgan ranglar orasida eng katta masofa doim **bitta** rangda bo'ladi: durang yo'q, tanlov yagona. Kod ham shunday: Python'da `max(left, key=…)`, Java'da `d > bestDist`, Rust'da `max_by_key`.
5. **Tartiblangan dasturning shakli: deyarli hammasi 6.** Demo ma'lumotda ranglar soni: r 217, o 204, y 182, v 177, g 140, b 80. Greedy tartibda 995 ta sakrash 6 masofali, 5 ta sakrash 5 masofali. Jami 5 995. Har bir sakrash ko'pi bilan 6 bo'lgani uchun mutlaq yuqori chegara 1000 × 6 = 6 000. O'rtacha 6,00 qadam, 1-qismdagi 3,58 ga nisbatan +2 416 (+67,5%).
6. **2-qismda tartib kerak emas, faqat sonlar kerak.** Buyruqlarni qayta tartiblash mumkin ekan, dasturning o'zi emas, har rang necha marta uchrashi muhim. Shuning uchun Python `Counter`, Java, Go va Rust esa 6 elementli massiv, JavaScript `Map` ishlatadi. Har qadamda 6 ta rangni ko'rib chiqamiz: jami 1 000 × 6 = 6 000 amal atrofida, bir zumda tugaydi. Hamma misollar to'rtala natija bilan mos: `obbvb` 16, `roygbv` 11, `vbgyor` 30, `vvvvvv` 35 (1-qism) va `rybryb` 32, `vrvbvg` 33, `groovyyoyo` 55, `roygbvroygbvroygbv` 103 (2-qism).

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
