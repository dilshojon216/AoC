# 📝 2015 · 19-kun: Medicine for Rudolph

[⬅️ 2015-yil](../README.md) · [▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day19.html) · [Masala sharti](https://adventofcode.com/2015/day/19)

**Kod:** [Java](../java/src/day19/Day19.java) · [Python](../python/day19.py) · [Go](../go/days/day19.go) · [Rust](../rust/src/days/day19.rs)

## Xulosa: bu masaladan nimalarni o'rgandik

1. **1-qismda to'plam (set) takrorlarni o'zi yo'qotadi.** Demo ma'lumotda 512 ta almashtirish qilinadi, lekin natijaning faqat 504 tasi har xil: 8 tasi takror. Masalan `KoTa` bo'lagida `Ko => KoMi` va `Ta => MiTa` ikkalasi ham `KoMiTa` beradi. Bitta molekula eng ko'pi bilan 2 xil yo'l bilan hosil bo'ladi.
2. **Uchrashlarni bittalab surib qidirish kerak.** Keyingi qidiruv `i + len(from)` dan emas, `i + 1` dan boshlanadi, shunda ustma-ust tushadigan uchrashlar ham yo'qolmaydi. Va qoida atrofdagi belgilarga qaramaydi: `H2O` da faqat `H` almashadi.
3. **2-qismda ochko'z (greedy) qisqartirish kafolat bermaydi.** Molekulani qoidalarni teskari qo'llab `e` gacha qisqartirish oson ko'rinadi, lekin noto'g'ri tanlov yarim yo'lda tiqilib qolishga olib keladi. Ortga qaytadigan qidiruv (DFS) esa holatlar soni portlab ketgani uchun katta molekulada juda sekin bo'lishi mumkin.
4. **Qoidalar = grammatika, demak CYK.** Har bir qoidaning chap tomoni bitta belgi, ya'ni bu kontekstsiz grammatika. CYK har bir bo'lak uchun «uni qaysi belgidan, necha qadamda yasash mumkin» deb eslab qoladi va minimumni kafolatlaydi. Uzun o'ng tomonlar zanjirga bo'linadi: narx 1 faqat birinchi bo'g'inda.
5. **O(n³) qo'rqinchli ko'rinadi, lekin jadval deyarli bo'sh.** 230 atom uchun 2 027 795 ta bo'linish bor, ulardan atigi 1 631 tasida ikkala tomon ham bo'sh emas. Uzunligi 2 va undan katta 26 335 katakning 404 tasi to'ladi, demo ma'lumotda bir katakda eng ko'pi bilan 4 ta belgi bor.
6. **Formulalar faqat maxsus tuzilishda ishlaydi.** Ba'zi inputlarda «ochuvchi, ajratuvchi va yopuvchi» atomlar soniga asoslangan qisqa formula mavjud. Ammo u inputning maxsus tuzilishiga tayanadi va shartdagi HOH misolida ishlamaydi. CYK ikkala holatda ham to'g'ri.

> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.
