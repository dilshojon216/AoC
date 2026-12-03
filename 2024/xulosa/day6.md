# 📝 2024 · 6-kun: Guard Gallivant

[⬅️ 2024-yil](../README.md) · [Masala sharti](https://adventofcode.com/2024/day/6) · [Java kodi](../java/src/day6/Day6.java)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Halqa — takrorlangan holat.** Katakning o'zi emas, `(katak, yo'nalish)` juftligi takrorlansa, qorovul abadiy aylanadi.
2. **Nomzodlarni qisqartirish.** Yangi to'siq faqat asl yo'ldagi katakka qo'yilsa ta'sir qiladi, qolgan kataklarni sinash shart emas.
3. **Holatni massivda saqlash tez.** Satr yasab `HashSet` ga solish o'rniga `boolean[balandlik × kenglik × 4]` ishlatiladi.
4. **Topilgan xato.** Avvalgi kodda halqani aniqlash yo'q edi: to'siq halqa hosil qilsa, dastur tugamasdi.
