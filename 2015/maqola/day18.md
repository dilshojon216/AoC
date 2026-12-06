---
title: "Chiroqlar toʻri va Hayot oʻyini: eski toʻrdan oʻqib, yangisiga yozish"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 18
date: 2026-12-18
tags: [advent-of-code, algoritmlar, hayot-oyini, hujayraviy-avtomat, simulyatsiya, double-buffering, python, go, rust, java]
---

# Chiroqlar toʻri va Hayot oʻyini: eski toʻrdan oʻqib, yangisiga yozish

*Advent of Code 2015 · 18-kun: Like a GIF For Your Yard*

## Masala: hovlidagi jonli chiroqlar

6-kunda chiroqlarni buyruq bilan yoqib-oʻchirgan edik. Endi hovlida 100 × 100 chiroqdan iborat toʻr bor va ular **oʻzlari** yonib-oʻchadi. Har bir chiroq atrofidagi 8 ta qoʻshnisiga qaraydi: yuqori, past, chap, oʻng va toʻrt diagonal.

Qoida ikki qatordan iborat:

- **yoniq** chiroq 2 yoki 3 ta qoʻshnisi yoniq boʻlsa, yoniq qoladi, aks holda oʻchadi;
- **oʻchiq** chiroq aynan 3 ta qoʻshnisi yoniq boʻlsa, yonadi, aks holda oʻchiq qoladi.

Muhim shart: hamma chiroq **bir vaqtda** yangilanadi. Toʻrdan tashqaridagi "qoʻshnilar" oʻchiq deb hisoblanadi. Shuning uchun chetdagi chiroqda 5 ta, burchakdagisida esa atigi 3 ta qoʻshni bor.

Masaladagi misol 6 × 6 toʻr (`#` — yoniq, `.` — oʻchiq):

```
.#.#.#
...##.
#....#
..#...
#.#..#
####..
```

| Qadam | 0 | 1 | 2 | 3 | 4 |
|---|--:|--:|--:|--:|--:|
| Yoniq chiroqlar | 15 | 11 | 8 | 4 | 4 |

**1-qism:** 100 qadamdan keyin nechta chiroq yoniq? Misolda 4 qadamdan keyin — 4 ta.

**2-qism:** maʼlum boʻladiki, toʻrt burchakdagi chiroq buzilgan va **doim yoniq**. Qoida ularga taʼsir qilmaydi. Misolda boshida 2 ta burchak oʻchiq edi, ular yonadi va 15 emas, 17 ta yoniq chiroq bilan boshlanadi. 5 qadamdan keyin ham 17 ta yoniq.

---

## Oddiy tilda

Sinfda 36 oʻquvchi 6 qator boʻlib oʻtiribdi. Oʻqituvchi aytadi: "Atrofingizdagilardan aynan uchtasi qoʻl koʻtargan boʻlsa, siz ham koʻtaring. Ikki yoki uchtasi koʻtargan boʻlsa va sizning qoʻlingiz tepada boʻlsa, tushirmang. Qolgan hollarda qoʻl pastda".

Endi tasavvur qiling, oʻquvchilar navbat bilan, birinchi partadan boshlab qaror qilishyapti. Birinchi oʻquvchi qoʻlini tushirdi. Ikkinchisi qaraydi va qoʻshnisining qoʻli **allaqachon** pastda. U endi eski holatni emas, yangi holatni koʻryapti. Natija butunlay boshqacha chiqadi.

Toʻgʻri usul — oʻqituvchi avval sinfni **suratga oladi**. Har bir oʻquvchi faqat suratga qaraydi, oʻz qarorini qogʻozga yozadi. Keyin hamma bir vaqtda qogʻozdagidek qiladi. 18-kunning butun siri shu: **eski holatdan oʻqiymiz, yangi holatni alohida joyga yozamiz**.

Bu oʻyinni matematik John Horton Conway oʻylab topgan. Uni koʻpchilikka Martin Gardner 1970-yil oktyabrida Scientific American jurnalidagi oʻz ustunida tanishtirgan. Oʻyin "Hayot" (Game of Life) deb ataladi: yoniq katak — "tirik hujayra", oʻchiq — "oʻlik". Ikki qoʻshni — yolgʻizlik, toʻrtta va undan koʻp — tiqilinch, aynan uchta — tugʻilish.

---

## 1-qism: bitta qadam qanday yasaladi

Python yechimi toʻrni ikki oʻlchamli massiv emas, **toʻplam** (set) sifatida saqlaydi: unda faqat yoniq chiroqlarning `(qator, ustun)` juftlari bor.

```python
def step(on, rows, cols):
    nxt = set()                                   # yangi toʻr — alohida joy
    for r in range(rows):
        for c in range(cols):
            n = sum((r + dr, c + dc) in on        # eski toʻrdan oʻqiymiz
                    for dr in (-1, 0, 1) for dc in (-1, 0, 1) if dr or dc)
            if n == 3 or (n == 2 and (r, c) in on):
                nxt.add((r, c))
    return nxt
```

Bu yerda uchta narsa bor.

**Qoʻshnilarni sanash.** `dr` va `dc` — qator va ustun boʻyicha siljish: −1, 0 yoki +1. Ularning 9 ta kombinatsiyasidan `(0, 0)` — chiroqning oʻzi, uni `if dr or dc` chiqarib tashlaydi. Qolgan 8 tasi — qoʻshnilar.

**Chegara.** `(r + dr, c + dc) in on` toʻr chetida `(-1, 3)` kabi koordinatani soʻraydi. Bunday juft toʻplamda hech qachon yoʻq, demak u avtomatik "oʻchiq". Toʻplamning bu qulayligi chegarani alohida tekshirishdan qutqaradi.

**Qoida bitta qatorda.** `n == 3` — chiroq qanday holatda boʻlishidan qatʼi nazar yonadi (tugʻiladi yoki tirik qoladi). `n == 2 and (r, c) in on` — ikki qoʻshni faqat yoniq chiroqni ushlab turadi. Ikki qatorli qoida bitta mantiqiy ifodaga sigʻdi.

Eng muhimi — `nxt`. Hisoblash `on` dan oʻqiydi, natija `nxt` ga yoziladi va `on` qadam oxirigacha oʻzgarmaydi. Bu usul grafikada **ikki bufer** (double buffering) deb ataladi: bitta bufer oʻqish uchun, ikkinchisi yozish uchun.

Agar shu qoidani bitta toʻrning ichida, joyida yangilasak nima boʻladi? Misoldagi toʻrda 4 qadamdan keyin toʻgʻri javob 4, joyida yangilangan variant esa **17** beradi. Kod xatosiz ishlaydi, hech qanday ogohlantirish yoʻq — faqat javob notoʻgʻri. Bunday xatolar eng xavflisi.

100 ta qadam esa oddiy sikl:

```python
for _ in range(steps):
    on = step(on, rows, cols)
```

---

## 2-qism: buzilgan burchaklar

Qoida oʻzgarmaydi. Faqat toʻrtta katak doim yoniq boʻlishi kerak:

```python
corners = {(0, 0), (0, cols - 1), (rows - 1, 0), (rows - 1, cols - 1)}
on |= corners                                    # boshida ham
for _ in range(steps):
    on = step(on, rows, cols) | corners          # har qadamdan keyin ham
```

`|` — toʻplamlar birlashmasi: ikkalasidagi barcha elementlar. Bu yerda ikki joy bor va ikkalasi ham kerak. Faqat boshida yoqsak, qoida birinchi qadamdayoq burchakni oʻchirib qoʻyishi mumkin: burchakda atigi 3 qoʻshni bor, ular kamdan-kam yoniq turadi. Faqat qadamdan keyin yoqsak, birinchi qadam notoʻgʻri boshlangʻich holatdan hisoblanadi.

Toʻrtta chiroqning farqi kichik koʻrinadi, lekin u qoʻshnilarga, ular esa oʻz qoʻshnilariga tarqaladi. Misolda 1-qismda chiroqlar 4 tagacha kamaygan edi, 2-qismda esa 5 qadamdan keyin ham 17 ta yoniq. Hayot oʻyinining tabiati shunday: kichik oʻzgarish butun manzarani oʻzgartiradi.

Kodda ikkala qism bitta `run` funksiyasini chaqiradi, faqat `stuck_corners` bayrogʻi farq qiladi. **Bayroq** (flag) — xatti-harakatni yoqib-oʻchiradigan `True`/`False` parametr.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Uchta til (Java, Go, Rust) toʻrni `bool` qiymatlarning ikki oʻlchamli massivi sifatida saqlaydi. Python esa yoniqlar toʻplamini. Bu tanlov tezlikni belgiladi:

| Til | Toʻr | Vaqt (ikki qism birga) |
|---|---|--:|
| Rust | `Vec<Vec<bool>>` | 31 ms |
| Go | `[][]bool` | 59 ms |
| Java | `boolean[][]` | 113 ms |
| Python | `set` ichida `(r, c)` juftlari | 1 629 ms |

Har bir qadamda 10 000 katak × 8 qoʻshni = 80 000 tekshiruv, 100 qadamda 8 million, ikki qismda 16 million. Python'da har bir tekshiruv yangi juft (tuple) yaratadi va uning **hash** qiymatini hisoblaydi — toʻplamda qidirish uchun kerak boʻlgan raqamli "barmoq izi". Massivda esa bu oddiy indeks boʻyicha oʻqish.

Chegarani tekshirish har tilda boshqacha:

- **Java** va **Go** har bir qoʻshni uchun `0 ≤ rr < n` va `0 ≤ cc < n` ni tekshiradi;
- **Rust** diapazonning oʻzini qisqartiradi: `r.saturating_sub(1)..=(r + 1).min(n - 1)`. `saturating_sub` 0 dan pastga tushmaydigan ayirish: `0 - 1` xato emas, 0 beradi. Shunda tashqaridagi koordinata umuman koʻrib chiqilmaydi;
- **Python** hech narsa tekshirmaydi: tashqaridagi juft toʻplamda yoʻq.

Java qoidani boshqacha yozgan: `g[r][c] ? (n == 2 || n == 3) : n == 3`. Bu masala matnidagi ikki qatorga aynan mos keladi va oʻqish oson. Mantiqan u Python'dagi `n == 3 or (n == 2 and ...)` bilan bir xil.

Halol aytish kerak: toʻrttala til ham "ikki bufer"ni toʻliq ishlatmaydi. Har qadamda **yangi** toʻr yaratiladi va eskisi tashlanadi — 100 qadamda 100 marta 10 000 katakli xotira ajratiladi. Haqiqiy ikki buferda faqat ikkita toʻr boʻladi va ular har qadamda oʻrin almashadi. 100 × 100 da bu sezilmaydi: Java'dagi 113 ms ning katta qismi JVM ishga tushishi. Lekin oʻyin yoki video bilan ishlovchi kodda bu farq katta.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Yongʻin, epidemiya va toshqin modellari

Hayot oʻyini **hujayraviy avtomatlar** (cellular automata) oilasiga kiradi: katakchalar toʻri, har bir katak qoʻshnilariga qarab oʻz holatini oʻzgartiradi. Shu sxema bilan oʻrmon yongʻini modellashtiriladi: katak "daraxt", "yonmoqda" yoki "kul" boʻladi, yonayotgan qoʻshni ehtimol bilan daraxtni yondiradi. Epidemiya modelida esa "sogʻlom → yuqtirgan → tuzalgan". Suv toshqini ham soddalashtirilgan holda shunday koʻriladi: katak balandligi va qoʻshnidagi suv sathiga qarab suv oqib oʻtadi. Hammasida qoida bir xil: avval butun toʻrning eski holatidan oʻqiladi, keyin yangisi yoziladi.

### 2. Ekran va ikki bufer

Kompyuter oʻyinlari va grafik dasturlar ekranni aynan shunday chizadi. Bitta bufer ekranda koʻrsatiladi, keyingi kadr esa ikkinchi, koʻrinmas buferda chiziladi. Kadr tayyor boʻlganda buferlar almashadi. Aks holda foydalanuvchi yarim chizilgan kadrni — yuqorisi yangi, pasti eski rasmni — koʻrib qolardi. Bu 18-kundagi "joyida yangilash" xatosining vizual koʻrinishi.

### 3. Datchiklardan yaxlit surat

IoT tizimda Modbus orqali qurilmaning registrlari ketma-ket oʻqiladi: suv sathi, bosim, nasos holati. Agar ogohlantirish qoidasi oʻqish davomida ishga tushsa, u bir qismi yangi, bir qismi eski qiymatlarni koʻradi. Masalan, "sath yuqori, lekin nasos oʻchiq" degan notoʻgʻri holat paydo boʻladi, aslida nasos bir soniya oldin yongan. Toʻgʻri usul — barcha registrlarni avval bitta **snapshot**ga (bir lahzalik nusxaga) yigʻish, qoidalarni faqat shu nusxa ustida tekshirish. Bu ham "eski toʻrdan oʻqib, yangisiga yozish".

---

## Xulosa

- **Hamma bir vaqtda yangilansa, natijani alohida joyga yozing.** Joyida yangilash misolda 4 oʻrniga 17 beradi va hech qanday xato chiqarmaydi.
- **Chegaradan tashqari — oʻchiq.** Toʻplam, diapazonni qisqartirish yoki aniq tekshiruv: usul tilga qarab tanlanadi, lekin qoida bitta.
- **Majburiy holatni har qadamda qayta qoʻllang.** Burchaklar boshida ham, har qadamdan keyin ham yoqiladi.
- **Maʼlumot tuzilmasi tezlikni belgilaydi.** Bir xil algoritm Python'da `set` bilan 1,6 s, Rust'da oddiy massiv bilan 31 ms.

---

**Sizga savol:** tizimingizda bir nechta qiymat ketma-ket oʻqilib, keyin birga tekshiriladigan joy bormi? Tekshiruv yaxlit suratga qaraydimi yoki oʻqish davom etayotgan maʼlumotga?

*Keyingi maqola — 19-kun: Rudolf uchun dori, molekula grammatikasi va CYK algoritmi.*
