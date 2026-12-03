# 📝 2025 · 1-kun: Secret Entrance

[⬅️ 2025-yil](../README.md) · [Masala sharti](https://adventofcode.com/2025/day/1) · [Java kodi](../java/src/day1/Day1.java)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Doiraviy raqamlash modul arifmetikasi bilan.** `((pos % 100) + 100) % 100` manfiy sonlarda ham 0..99 oralig'ini beradi: Java'da `%` manfiy qoldiq qaytarishi mumkin.
2. **2-qismda har bir qadamni simulyatsiya qilish shart emas.** `value / 100` to'liq aylanishlar soni, qolgan qismi esa 0 dan ko'pi bilan bir marta o'tadi.
3. **Chegara holatlari muhim.** Chapga burilganda 0 dan boshlansa, o'sha nol qayta sanalmasligi kerak: shart `startPos > 0 && startPos <= qoldiq`.
