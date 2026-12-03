# 📝 2015 · 16-kun: Aunt Sue

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day16.html) · [Masala sharti](https://adventofcode.com/2015/day/16)

**Kod:** [Java](../java/src/day16/Day16.java) · [Python](../python/day16.py) · [Go](../go/days/day16.go) · [Rust](../rust/src/days/day16.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **«Yo'q» ≠ «nol».** Shartning asosiy tuzog'i shu: Sue haqida ro'yxatda yo'q narsa *noma'lum*, 0 emas. Shuning uchun faqat ma'lum 3 ta qiymat tekshiriladi. Agar yo'q narsalarni 0 deb, lentaning 10 tasini ham solishtirsak, 500 ta Sue'dan **birortasi ham** mos kelmaydi: javob umuman topilmaydi.
2. **Filtrlash: «hammasi rost» = birinchi yolg'ongacha.** `all(...)`, Java'dagi `while (ok && p.find())`, Go'dagi `break` va Rust'dagi `.all()` birinchi mos kelmagan qiymatda to'xtaydi. 1-qismda 500 ta Sue'ning 460 tasi birinchi narsadayoq, 36 tasi ikkinchisida, 3 tasi uchinchisida yiqiladi. Jami 1 500 o'rniga atigi 544 ta taqqoslash bajariladi (2-qismda 617 ta).
3. **Qoidani funksiya sifatida uzatish.** Qidiruv (`find`) ikkala qismda bir xil, faqat taqqoslash qoidasi almashadi: Python'da oddiy funksiya, Java'da `BiPredicate<String, Integer>` va `Day16::ranged` metod havolasi, Go'da `func(string, int) bool`, Rust'da `fn(&str, u32) -> bool` ko'rsatkichi. 2-qism uchun yangi sikl yozilmadi, faqat bitta kichik funksiya qo'shildi.
4. **Oraliq qoida javobni butunlay o'zgartiradi.** 1-qism javobi **Sue 213** (`pomeranians: 3, cars: 2, children: 3`) 2-qismda yiqiladi, chunki `pomeranians` endi 3 dan *kam* bo'lishi kerak, 3 &lt; 3 esa yolg'on. Haqiqiy xola **Sue 388** (`trees: 6, goldfish: 1, samoyeds: 2`): 6 > 3 va 1 &lt; 5 rost, samoyeds esa aynan teng.
5. **Javob yagona ekanini tekshirish foydali.** Kod birinchi mos Sue'ni topib to'xtaydi, sahifa esa 500 tasini ham ko'rib chiqadi: har ikki qismda ham faqat bitta Sue mos keladi, demak «birinchisi» va «yagonasi» bir xil. 2-qismda yana 54 ta Sue uchtadan ikkitasiga mos keladi, ya'ni bitta xato taqqoslash belgisi (masalan `>=`) osongina boshqa javob berishi mumkin edi.
6. **Eng ko'p «chiqaruvchi» narsalar.** 1-qismda `cars` 62 ta, `vizslas` 61 ta Sue'ni chiqarib tashlaydi. Aniq tenglik sharti kuchli filtr bo'ladi: Sue'lardagi son 0–10 oralig'ida istalgancha bo'lishi mumkin, mos keladigani esa bitta.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
