# 📝 2015 · 20-kun: Infinite Elves and Infinite Houses

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day20.html) · [Masala sharti](https://adventofcode.com/2015/day/20)

**Kod:** [Java](../java/src/day20/Day20.java) · [Python](../python/day20.py) · [Go](../go/days/day20.go) · [Rust](../rust/src/days/day20.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Savolni teskari ag'daring.** «Bu uyga qaysi elflar keladi?» deb so'rasak, har bir uyning bo'luvchilarini izlash kerak: √n gacha tekshirsak ham javobgacha taxminan **215 million** amal. «Bu elf qaysi uylarga boradi?» deb so'rasak, oddiy **sieve** chiqadi: butun massiv uchun 29 million qo'shish, va bo'lish amali umuman yo'q.
2. **Cheksiz qidiruvga yuqori chegara toping.** N-uyga N-elfning o'zi 10·N sovg'a olib keladi. Demak javob 20 100 000 / 10 dan katta bo'lolmaydi va massiv o'lchami oldindan ma'lum: `limit = target / 10 + 1` = 2 010 001.
3. **Javob «bo'luvchiga boy» son.** 471 240 = 2³ · 3² · 5 · 7 · 11 · 17, uning **192** ta bo'luvchisi bor, yig'indisi 2 021 760. Uy raqami kichik bo'lsa ham, kichik tub sonlarning ko'paytmasi ko'p elfni yig'adi: 20 217 600 sovg'a, ya'ni uy raqamidan 42,9 baravar ko'p.
4. **N-elf o'tgach N-uy tayyor.** N dan katta elf N-uyga bormaydi. Shuning uchun sieve oxirini kutmasdan, har bir qadamda bitta uyni tekshirish mumkin. Sahifadagi animatsiya shunday ishlaydi va rekordlar grafigini yo'l-yo'lakay chizadi.
5. **2-qismda bitta cheklov ishni ham, javobni ham o'zgartiradi.** Ichki sikl endi `elf * 50` dan o'tmaydi: qo'shishlar soni 29 milliondan 8,2 millionga tushadi. 491 400 = 2³ · 3³ · 5² · 7 · 13 uyning 192 bo'luvchisidan 162 tasi (juda kichik raqamli elflar) endi kelmaydi, lekin yo'qotish atigi 2 484 251 sovg'a, qolgan 20 430 949 tasi 20 100 000 dan oshadi.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
