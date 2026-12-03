# 📝 2015 · 25-kun: Let It Snow

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day25.html) · [Masala sharti](https://adventofcode.com/2015/day/25)

**Kod:** [Java](../java/src/day25/Day25.java) · [Python](../python/day25.py) · [Go](../go/days/day25.go) · [Rust](../rust/src/days/day25.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Koordinatani tartib raqamiga aylantiring.** `d = satr + ustun − 1` diagonal, undan oldin `d(d−1)/2` ta katak. (1997, 1955) uchun indeks = **7 805 180**.
2. **Takroriy ko'paytirish = daraja.** `kod(n) = birinchi × ko'paytuvchi^(n−1) mod M`. Jadvalni to'ldirish shart emas.
3. **Tez daraja ko'tarish.** Ko'rsatkich **23** bitli: 7 805 179 ta ko'paytirish o'rniga ko'pi bilan 46 ta amal.
4. **Har qadamda mod oling.** M taxminan 25 bit, ikki sonning ko'paytmasi 64 bitga sig'adi. Python'da `pow(a, e, M)`, Java'da `modPow` tayyor.
5. **Formulani kichik kataklarda tekshiring.** Diagonal bo'ylab to'ldirilgan uchburchakda indekslar 1, 2, 3, … ketma-ket chiqishi kerak. Javob: **7 242 382**.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
