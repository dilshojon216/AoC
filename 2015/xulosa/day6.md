# 📝 2015 · 6-kun: Probably a Fire Hazard

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day6.html) · [Masala sharti](https://adventofcode.com/2015/day/6)

**Kod:** [Java](../java/src/day6/Day6.java) · [Python](../python/day6.py) · [Go](../go/days/day6.go) · [Rust](../rust/src/days/day6.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **2D panjarani 1D massivda saqlash.** `index = x * 1000 + y` formulasi bilan million chiroq bitta tekis massivga sig'adi. Bu ro'yxatlar ichidagi ro'yxatlardan ancha tejamli va tezroq (keshga yaxshi tushadi).
2. **To'g'ridan-to'g'ri simulyatsiya yetarli.** 300 ta buyruq, har biri eng ko'pi bilan 10⁶ katak: jami bir necha o'n million amal. Go va Rust buni ~30–90 ms da, sof Python esa ~1 s da bajaradi. Kattaroq bo'lsa, koordinatalarni siqish (coordinate compression) yoki numpy kesimlari (`grid[x1:x2+1, y1:y2+1] += 1`) kerak bo'lardi.
3. **Son turini tanlash muhim.** Java yechimi 2-qismda ham `byte[]` ishlatadi. `byte` ning maksimumi 127, demo ma'lumotda eng yorqin chiroq 38 ga yetadi, shuning uchun javob to'g'ri chiqadi. Boshqa ma'lumotda bu jimgina toshib ketishi mumkin. Portlarda `int` / `u32` ishlatildi.
4. **«0 dan pastga tushmaydi».** Har til buni o'zicha yozadi: Python'da `max(0, v - 1)`, Go'da o'rnatilgan `max`, Rust'da `saturating_sub(1)`. Rust'da oddiy `v - 1` esa 0 da debug rejimida panic beradi.
5. **Qayta ishlatish uchun closure.** Go va Rust versiyalarida panjarani aylanib chiqish bitta funksiya (`applyLights` / `run`). Qism faqat «bitta chiroq bilan nima qilish kerak» degan kichik funksiyani beradi, shuning uchun 1- va 2-qism bir xil sikldan foydalanadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
