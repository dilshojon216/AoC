---
title: "Eng koʻp va eng kam: chastota sanashning ikki yuzi"
seriya: "Advent of Code 2026 — har kuni bitta masala"
kun: 1
date: 2026-12-12
tags: [advent-of-code, algoritmlar, hash-map, chastota, python, go, rust, java, javascript]
---

# Eng koʻp va eng kam: chastota sanashning ikki yuzi

*Advent of Code 2026 · 1-kun: Dusty Shed*

## 2026 seriyasi haqida

Advent of Code 2025-yildan beri 25 kun emas, 12 kun davom etadi. 2026-yilda ham 12 ta masala chiqdi va men ularning hammasini yechdim. Bu safar beshta tilda: Python, Go, Rust, Java va JavaScript.

[2015 seriyasi](../../2015/maqola/index.html) kabi har bir maqolada quyidagilar bor:

- masala nima soʻrayapti;
- oddiy tilda tushuntirish;
- yechim;
- beshta til bir xil gʻoyani qanday turlicha yozadi;
- bu gʻoya hayotda qayerda ishlaydi.

<!-- TODO(Dilshodjon): shu yerga 2-3 jumla — 2026 ni yechish sizga qanday boʻldi: qaysi kun eng qiyin boʻldi, qaysi tilda birinchi yechdingiz, nima yangi oʻrgandingiz. Bu izoh saytda koʻrinmaydi, matnni oddiy paragraf qilib yozing. -->

---

## Masala: changli omborxona

Shimoliy qutbda ob-havo yomonlashdi va samolyotlar uchmay qoldi. Elflarga 12-dekabrgacha Rojdestvo uchun jihozlar kerak. Zaxira reja shunday: eski temir yoʻl tarmogʻi boʻylab poyezd yuradi va siz uning ehtiyot qismlarini yigʻishingiz kerak.

Birinchi bekat — changli omborxona. U yerda konteynerlarning ID raqamlari roʻyxati bor, har qatorda bitta son. Har bir ID nimani anglatishi yozilgan qaydlar esa yoʻqolgan.

**1-qism:** roʻyxatda **eng koʻp** uchraydigan uchta ID ni toping va ularni bir-biriga koʻpaytiring.

**2-qism:** endi **eng kam** uchraydigan uchta ID ni koʻpaytiring.

Misol: `57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76`

| ID | Necha marta |
|:-:|:-:|
| 57 | 6 |
| 43 | 5 |
| 76 | 4 |
| 78 | 3 |
| 45 | 2 |
| 55 | 1 |

1-qism: 57 × 43 × 76 = **186 276**. 2-qism: 55 × 45 × 78 = **193 050**.

---

## Oddiy tilda

Maktabda sinf saylovini eslang. Oʻqituvchi bitta-bitta qogʻozni ochadi va doskaga nomlarni yozib, har birining yoniga chiziqcha qoʻyadi: Ali — IIII, Vali — II. Oxirida chiziqchalarni sanaydi va gʻolib tayyor.

Bu yerda muhim bir narsa bor. Oʻqituvchi roʻyxatni **bir marta** oʻqib chiqadi. Har bir nom uchun qogʻozlar uyumini qayta-qayta varaqlamaydi. Doskadagi jadval — uning xotirasi.

Dasturlashda bunday jadval **hash map** (yoki lugʻat) deyiladi: kalit — nom, qiymat — nechta chiziqcha. Masalaning hammasi shu jadvalni toʻldirib, keyin tartiblashdan iborat.

---

## Yechim: bir marta oʻqi, jadvalni toʻldir

Python'da buning uchun tayyor vosita bor — `Counter`:

```python
from collections import Counter

def count_ids(data):
    return Counter(int(line) for line in data if line.strip())

def solution1(data):
    counts = count_ids(data)
    return product(value for value, _ in counts.most_common(3))
```

`Counter` roʻyxatni bir marta oʻqiydi va har bir ID necha marta uchraganini yozib boradi. `most_common(3)` esa eng koʻp uchragan uchtasini qaytaradi.

2-qism uchun yangi algoritm kerak emas. Jadval oʻsha, faqat uni teskari tartibda saralaymiz:

```python
def solution2(data):
    counts = count_ids(data)
    least3 = sorted(counts.items(), key=lambda kv: kv[1])[:3]
    return product(value for value, _ in least3)
```

Sanash va koʻpaytirish alohida funksiyalarga ajratilgani uchun 2-qism bitta qatorga tushdi. Bu kichik masalaning eng katta saboqlaridan biri: **yaxshi boʻlingan kod ikkinchi savolga deyarli tekin javob beradi.**

<!-- animatsiya -->

---

## Diqqat: teng ochkolar

Masala jimgina bir narsani taxmin qiladi: 3- va 4-oʻrinlarda bir xil son turmaydi. Agar 76 ham, 78 ham 4 martadan uchraganida, «eng koʻp uchtasi» degan savolning ikki xil javobi boʻlardi.

Bu kichik tafsilot emas. Tillar tenglikni turlicha hal qiladi. Masalan, Rust'ning `HashMap` i elementlarni har ishga tushirishda boshqa tartibda beradi. Shuning uchun teng sonlar boʻlsa, Rust dasturi bir kuni bitta javobni, ertasi boshqasini chiqarishi mumkin. Mening maʼlumotlarimda chegarada tenglik yoʻq ekanini tekshirib qoʻydim.

---

## Beshta til, bitta gʻoya

Hamma tillarda gʻoya bir xil: lugʻat, sanash, saralash. Farq faqat yozuvda:

| Til | Sanash |
|---|---|
| Python | `Counter(ids)` |
| Java | `counts.merge(id, 1, Integer::sum)` |
| Rust | `*counts.entry(id).or_insert(0) += 1` |
| Go | `map` + roʻyxat, `counts[i].count++` |
| JavaScript | `counts.set(id, (counts.get(id) ?? 0) + 1)` |

Rust `entry` API orqali ishni aniq yozdiradi: «kalit boʻlmasa, 0 qoʻy, keyin bittaga oshir».

Go versiyasi esa bir qadam koʻproq ish qiladi va bu ataylab qilingan. Go'da `map` ni aylanib chiqish tartibi har safar **ataylab tasodifiy** qilinadi, shunda dasturchi tartibga tayanib qolmaydi. Shuning uchun Go kodi ID larni birinchi uchragan tartibida alohida roʻyxatda saqlaydi, `map` esa faqat "bu ID roʻyxatning qayerida?" degan savolga javob beradi. Keyin `SortStableFunc` bilan barqaror saralanadi, yaʼni teng sonlar oʻz tartibini saqlaydi. Natijada teng ochkolar boʻlsa ham, Go har gal bir xil javob beradi.

Yana bir tafsilot: uchta uch xonali sonning koʻpaytmasi milliardga yaqinlashadi. Bu oddiy 32 bitli `int` chegarasiga juda yaqin. Shuning uchun Java va Rust versiyalarida `long` / `i64` ishlatilgan. AoC'da bu odat koʻp marta asqatadi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Eng koʻp signal beradigan qurilmalar

Suv hisoblagichlari yoki sensorlar tarmogʻida har bir qurilma xatolik signalini yuborib turadi. Dispetcherni ikki savol qiziqtiradi.

Birinchisi — **eng koʻp** signal yuborgan uchta qurilma qaysi? Ehtimol, ular nosoz yoki notoʻgʻri sozlangan. Bu 1-qismning oʻzi.

Ikkinchisi qiziqroq — **eng kam** xabar yuborgan qurilmalar qaysi? Har soatda maʼlumot yuborishi kerak boʻlgan hisoblagich bir kunda faqat ikki marta yuborgan boʻlsa, ehtimol uning batareyasi tugayapti yoki aloqasi yomon. Jim qolgan qurilma koʻpincha eng koʻp gapirayotganidan xavfliroq. Bu esa 2-qism.

### 2. Reyting jadvallari va Redis

Oʻyindagi reyting jadvalini, saytdagi eng koʻp oʻqilgan maqolalarni yoki doʻkondagi eng koʻp sotilgan mahsulotlarni tasavvur qiling. Ularda millionlab yozuv boʻladi va natija har soniyada yangilanadi. Har safar butun roʻyxatni qayta saralash juda qimmatga tushadi.

Redis'da buning uchun **sorted set** degan tuzilma bor. `ZINCRBY` buyrugʻi elementning hisobini bittaga oshiradi. `ZREVRANGE` esa eng yuqoridagilarni oladi. Bu 1-kunning sanoat versiyasi: jadval xotirada doim tartiblangan holda turadi.

### 3. Hamma narsani saralash shartmi?

Bizning misolda turli ID lar bir necha yuzta, shuning uchun butun roʻyxatni saralash bemalol yetadi. Lekin turli elementlar millionta boʻlsa-yu, sizga faqat eng yaxshi uchtasi kerak boʻlsa, boshqa yoʻl bor: **heap** (uyum). U "eng yaxshi k tasini" doim yonida saqlaydi va qolganlarini saralamaydi. Python'da bu `heapq.nlargest(3, ...)`. Million element orasidan uchtasini topish uchun hammasini tartiblash — bitta kitobni topish uchun butun kutubxonani alifbo boʻyicha qayta terish bilan barobar.

---

## Xulosa

- **Bir marta oʻqing, jadvalni toʻldiring.** Sanash masalalarida lugʻat (hash map) birinchi qurol.
- **Eng kam ham eng koʻp kabi muhim.** Jim qolgan qurilma, kam sotilgan mahsulot, kam tashrif buyurilgan sahifa — koʻpincha eng qiziq maʼlumot shu yerda.
- **Tenglikni oldindan oʻylang.** "Birinchi uchta" degan savol chegarada teng sonlar boʻlsa, noaniq boʻlib qoladi.
- **Kodni yaxshi boʻling.** Sanash alohida funksiyada boʻlgani uchun 2-qism bitta qatorga tushdi.

---

**Sizga savol:** tizimingizda qaysi qurilma yoki foydalanuvchi "jim" qolganini qanday bilasiz? Buni avtomatik tekshiradigan biror narsa bormi?

*Keyingi maqola — 2-kun: oltita rangli halqa, `%` belgisi va manfiy sonlar tuzogʻi.*
