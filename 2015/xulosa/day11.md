# 📝 2015 · 11-kun: Corporate Policy

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day11.html) · [Masala sharti](https://adventofcode.com/2015/day/11)

**Kod:** [Java](../java/src/day11/Day11.java) · [Python](../python/day11.py) · [Go](../go/days/day11.go) · [Rust](../rust/src/days/day11.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **Satr = 26 lik sanoq tizimidagi son.** Parolni oshirish oddiy «+1 va ko'chirish»: o'ngdan boshlab `z` ni `a` qilamiz va chapga o'tamiz, birinchi `z` bo'lmagan harfni oshirib to'xtaymiz. Python'da satr o'zgarmas, shuning uchun `list` ga aylantirdik. Go va Rust'da baytlar massivini joyida o'zgartirish tabiiy. Java versiyasi buni rekursiya va `substring` bilan qiladi: ishlaydi, lekin har qadamda yangi satrlar yaratiladi.
2. **Kesib tashlash katta yutuq beradi.** `i`, `o`, `l` qatnashgan parol hech qachon yaroqli emas. Shuning uchun `ghijklmn` dagi `i` ni topib, bir sakrashda `ghjaaaaa` ga o'tamiz. Aks holda millionlab foydasiz nomzodni tekshirgan bo'lardik. Oshirishda ham shu harflar darrov o'tkazib yuboriladi: alifbo 26 emas, amalda 23 harfli bo'ladi.
3. **Oddiy brute force yetarli.** Ikkala qism uchun ham bir necha yuz ming nomzod tekshiriladi (aniq soni sahifadagi sanagichda). Har bir tekshiruv 8 ta harf ustida O(1) ish, shuning uchun hatto Python ham bir soniya atrofida tugatadi, Go va Rust esa ancha tez. Murakkab matematik «keyingi parolni hisoblash» shart emas.
4. **Funksiya nomi xato bo'lsa, kod chalg'itadi.** Java'dagi `isValidPassword` aslida parol *yaroqsiz* bo'lsa `true` qaytaradi, shuning uchun `while (isValidPassword(...))` «yaroqsiz ekan, davom et» degani. Portda nomni to'g'riladik: `is_valid` rost ma'noni beradi, sikl esa `while not is_valid(...)`.
5. **«Ikki xil juftlik»ni regex bilan tekshirish nozik.** Java'dagi `(\w)\1.*(\w)\2` juftliklar ustma-ust tushmasligini `.*` orqali ta'minlaydi, lekin ular *har xil* bo'lishini talab qilmaydi (`aaxaa` ham o'tadi). Python/Go/Rust'da topilgan juftlik harflarini to'plamga yig'ib, kamida 2 tasi borligini tekshirdik. Ko'p inputlarda ikkala yondashuv bir xil javob beradi, lekin har doim emas.
6. **2-qism: avval bir qadam oshirish kerak.** 1-qism javobi o'zi yaroqli, shuning uchun to'g'ridan-to'g'ri qidirsak, o'sha parolni qaytaramiz. Shu sabab `next_password` avval `increment` qiladi, keyin tekshiradi. 2-qism esa shunchaki `next_password(next_password(x))`.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
