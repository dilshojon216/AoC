# 📝 2015 · 8-kun: Matchsticks

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day8.html) · [Masala sharti](https://adventofcode.com/2015/day/8)

**Kod:** [Java](../java/src/day8/Day8.java) · [Python](../python/day8.py) · [Go](../go/days/day8.go) · [Rust](../rust/src/days/day8.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Bir o'tishli skaner — eng ishonchli yo'l.** Satrni chapdan o'ngga bir marta o'qib, `\` ko'rsak keyingi belgiga qarab 2 yoki 4 qadam sakraymiz. Har bir belgi aynan bir marta ko'riladi, shuning uchun hech narsa ikki marta talqin qilinmaydi. Vaqt O(umumiy uzunlik).
2. **Ketma-ket `replaceAll` tuzog'i.** Java yechimi uchta almashtirishni ketma-ket bajaradi va oxirida qo'lda tuzatish kiritadi. Sababini bitta qator ko'rsatadi: `"demoqator\\xcezabc"`. Birinchi almashtirish `\\` ni `\` ga aylantiradi, keyin hosil bo'lgan `\xce` ni uchinchi almashtirish «hex escape» deb yana qisqartiradi. Natijada 3 belgi ortiqcha yo'qoladi. Almashtirishning natijasi keyingi almashtirishning kirishi bo'lib qolmasligi kerak.
3. **2-qismga dekodlash shart emas.** Kodlash har bir `"` va `\` uchun bitta belgi qo'shadi, atrofga esa 2 ta qo'shtirnoq. Demak farq = `2 + count('"') + count('\\')`. Yangi satrni qurmasdan, faqat sanab chiqish yetadi.
4. **Trim qilingan input xavfsiz.** Runner butun faylni `strip()` qiladi, lekin har bir qator `"` bilan boshlanib tugagani uchun faqat oxirgi `\n` ketadi. Go va Rust'da baribir har bir qatorni alohida `TrimSpace` / `trim()` qildik: Windows'dagi `\r` uzunlikni bittaga buzib yuborardi.
5. **Baytlar va belgilar.** Input faqat ASCII, shuning uchun Go'da `len(line)` va Rust'da `line.len()` (baytlar soni) belgilar soniga teng. `\x9c` kabi kodlar ham faylda 4 ta oddiy ASCII belgi. UTF-8 bo'lganda bu tenglik buzilardi.
6. **Rust'dagi `match` qulayligi.** `match (body[i], body.get(i + 1))` uchta holatni bitta ifodada ajratadi. `get` chegaradan chiqib ketishdan himoya qiladi, Python'da esa `body[i + 1]` to'g'ri input'ga ishonadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
