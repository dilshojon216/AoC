# 📝 2024 · 5-kun: Print Queue

[⬅️ 2024-yil](../README.md) · [Masala sharti](https://adventofcode.com/2024/day/5) · [Java kodi](../java/src/day5/Day5.java)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Qoidalar yo'naltirilgan graf hosil qiladi.** `X|Y` qoidasi «X dan Y ga qirra» degani. Har bir sahifa uchun oldin va keyin keladiganlar `Map<Integer, Set<Integer>>` da saqlanadi.
2. **Tekshirish oson, tuzatish uchun topologik saralash kerak.** Noto'g'ri ro'yxatlar Kahn algoritmi bilan tartiblanadi: oldidan hech narsa kutmayotgan sahifa navbatga qo'yiladi.
3. **Faqat shu ro'yxatdagi sahifalar hisobga olinadi.** Kirish darajasi butun grafdan emas, joriy ro'yxatdagi qirralardan sanaladi.
