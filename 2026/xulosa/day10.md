# 📝 2026 · 10-kun: Icy Expanse

[⬅️ 2026-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2026/day10.html) · [Masala sharti](https://adventofcode.com/2026/day/10)

**Kod:** [Java](../java/src/day10/Day10.java) · [Python](../python/day10.py) · [Go](../go/days/day10.go) · [Rust](../rust/src/days/day10.rs) · [JavaScript](../javascript/day10/lib.js)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **1-qism tayinlash masalasi.** Har bir robotdan har bir panohgacha BFS bilan masofani topamiz. Keyin robotlarga panohlarni eng kichik yig'indi beradigan qilib taqsimlaymiz. Robotlar 12 tadan oshmaydi, shuning uchun bitmask DP yetadi (`best[mask]`, 2¹² holat). Venger algoritmi kerak bo'lmadi.
2. **To'qnashuvni qanday hisobga oldik.** Shartda ikki robot bir katakda tura olmaydi, juftlash narxi esa buni hisobga olmaydi. Demak u faqat pastki chegara. Topilgan yo'llarni robotlarga navbatma-navbat bajartirib ko'rdik: hech qayerda tiqilib qolmadi. Pastki chegaraga haqiqiy harakatlar bilan yetildi, shuning uchun javob aniq.
3. **2-qismda bitta buyruq hammaga boradi.** Har bir robot o'z bo'lmasida yuradi. Bo'lma kichik avtomatga o'xshaydi: katakdan 4 yo'nalishda qayerga o'tadi, devor bo'lsa joyida qoladi. Hamma robot bir vaqtda panohda bo'lishi kerak. Bu "sinxronlash so'zi" turidagi masala.
4. **Oddiy BFS yetmadi.** Holat barcha robotlar o'rnidan iborat. 12 robot va 17 katakli bo'lmalarda holatlar soni 17¹² gacha yetadi. To'liq BFS 2 daqiqada ham tugamadi. Bir xil bo'lmalarni birlashtirish ham, avtomatni minimallashtirish ham yordam bermadi.
5. **A* juftlik bahosi bilan.** Har ikki robot uchun "ikkalasi ham panohda bo'lguncha eng kam buyruq" jadvalini maqsaddan orqaga BFS bilan oldindan hisobladik. Har bir holat uchun baho shu jadvallardagi eng katta qiymat: hech bir juftlik bundan tezroq yetib kela olmaydi. Baho izchil, shuning uchun A* topgan javob eng kami. Eng katta hududda ham A* ko'pi bilan 1 346 ta holatni ochdi.
6. **Ustuvorlik navbati o'rniga chelaklar.** Baho izchil bo'lgani uchun f qiymati kamaymaydi. Shuning uchun heap o'rniga f bo'yicha ro'yxatlar ("chelaklar") yetarli. Bu 5 ta tilda bir xil, sodda yoziladi.
7. **Holat kaliti.** Robotlar o'rni aralash asosli songa aylantiriladi (`Σ pos[i] · Π size[j<i]`). 17¹² ≈ 5.8·10¹⁴, bu `long` / `u64` ga sig'adi, JavaScript `Number` ga ham (2⁵³ dan kichik).
8. **Natija.** 1-qism: **41844940800** (52 · 104 · 80 · 124 · 780), 2-qism: **837496800** (30 · 24 · 29 · 70 · 573).

> Animatsiyadagi sonlar o'zimiz tuzgan demo ma'lumotga tegishli.
