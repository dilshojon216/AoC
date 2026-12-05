---
title: "100 qoshiq va eng mazali pechenye: qachon hammasini sinash toʻgʻri yoʻl"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 15
date: 2026-12-15
tags: [advent-of-code, algoritmlar, brute-force, kombinatorika, rekursiya, generator, python, go, rust, java]
---

# 100 qoshiq va eng mazali pechenye: qachon hammasini sinash toʻgʻri yoʻl

*Advent of Code 2015 · 15-kun: Science for Hungry People*

## Masala: pechenye retsepti

Santa pechenye pishirmoqchi. Uning qoʻlida bir necha ingredient bor va har birining beshta xususiyati maʼlum: **capacity** (suyuqlikni ushlash), **durability** (mustahkamlik), **flavor** (taʼm), **texture** (tuzilish) va **calories** (kaloriya). Baʼzi qiymatlar manfiy boʻlishi mumkin.

Retseptda jami **aynan 100 choy qoshiq** ingredient boʻladi. Ball shunday hisoblanadi:

1. har bir xususiyat uchun "qoshiqlar soni × qiymat" yigʻiladi;
2. yigʻindi manfiy boʻlsa, 0 deb olinadi;
3. kaloriyadan boshqa toʻrtta yigʻindi bir-biriga **koʻpaytiriladi**.

Masaladagi misolda ikki ingredient bor: Butterscotch (−1, −2, 6, 3; 8 kaloriya) va Cinnamon (2, 3, −2, −1; 3 kaloriya). Bir necha retsept:

| Butterscotch | Cinnamon | Toʻrt yigʻindi | Ball | Kaloriya |
|--:|--:|---|--:|--:|
| 44 | 56 | 68, 80, 152, 76 | **62 842 880** | 520 |
| 40 | 60 | 80, 100, 120, 60 | 57 600 000 | **500** |
| 0 | 100 | 200, 300, −200, −100 | 0 | 300 |
| 100 | 0 | −100, −200, 600, 300 | 0 | 800 |

**1-qism:** eng yuqori ball qancha? Misolda — 44 va 56 qoshiq, 62 842 880.

**2-qism:** faqat kaloriyasi **aynan 500** boʻlgan retseptlar hisobga olinadi. Misolda — 40 va 60 qoshiq, 57 600 000.

---

## Oddiy tilda

Osh damlayotganingizni tasavvur qiling. Qozonga jami 10 kg masalliq sigʻadi: guruch, sabzi, goʻsht, yogʻ. Bittasini koʻpaytirsangiz, boshqasiga joy qolmaydi. Bu masalaning birinchi qoidasi: **umumiy miqdor qatʼiy**.

Ikkinchi qoida koʻpaytmadan kelib chiqadi. Goʻshti yoʻq osh qolganlari qanchalik zoʻr boʻlmasin, osh emas. Ball ham shunday: toʻrt xususiyatdan bittasi 0 boʻlsa, butun ball 0. Shuning uchun eng yaxshi retsept hamma narsa **muvozanatda** boʻlgan joyda yotadi. Misoldagi 101 ta retseptdan 67 tasining bali aynan 0.

---

## Yechim: barcha taqsimotlarni sinash

Avval savol: nechta retsept bor? 100 qoshiqni 4 ingredientga boʻlishni 100 ta yulduz va 3 ta toʻsiq qatori deb tasavvur qilish mumkin: `★★★|★★★★★|★★|★★…`. Toʻsiqlar orasidagi yulduzlar — har bir ingredientning qoshiqlari. Bu **"yulduzlar va toʻsiqlar"** usuli. Javob: 103 ta oʻrindan 3 tasini toʻsiq uchun tanlash, yaʼni `C(103, 3) = 176 851`. Ikki ingredientda esa atigi 101 ta.

176 851 ta retseptni tekshirish kompyuter uchun bir lahza. Demak bu yerda murakkab optimizatsiya kerak emas, **toʻliq qidiruv** yetarli.

Taqsimotlarni rekursiv **generator** yasaydi:

```python
def splits(n, total):
    if n == 1:
        yield (total,)                 # oxirgi ingredient qolganini oladi
        return
    for a in range(total + 1):
        for rest in splits(n - 1, total - a):
            yield (a,) + rest
```

`yield` — "bitta natijani ber va shu yerda kutib tur" degani. Generator barcha retseptlarni xotirada roʻyxat qilib saqlamaydi, ularni birma-bir chiqaradi. Oxirgi ingredient doim qolganini oladi, shuning uchun yigʻindi doim aynan 100. "Yigʻindi 100 mi?" deb tekshirishning keragi yoʻq.

Ball funksiyasi:

```python
def score(ingredients, amounts):
    result = 1
    for p in range(4):                 # kaloriyadan boshqa 4 xususiyat
        total = sum(a * ing[p] for a, ing in zip(amounts, ingredients))
        result *= max(0, total)        # manfiy -> 0
    return result
```

`zip` ikki roʻyxatni juftlab beradi: (birinchi miqdor, birinchi ingredient), (ikkinchi miqdor, ikkinchi ingredient) va hokazo.

2-qism uchun yangi qidiruv kerak emas. Kaloriya ballga kirmaydi, u faqat **filtr**:

```python
def part2(text):
    ing = parse(text)
    return max(score(ing, a) for a in splits(len(ing), 100)
               if calories(ing, a) == 500)
```

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Python** taqsimotlarni generator bilan yasaydi va har bir retsept uchun yangi tuple yaratadi. Bu chiroyli, lekin sekin: repodagi oʻlchovda Python'da 511 ms, Rust'da 7 ms, Go'da 8 ms, Java'da 110 ms.

**Go**, **Rust** va **Java** boshqacha yoʻl tutadi. Ular bitta `amounts` massivini yaratadi va rekursiv `best` funksiyasi uni joyida toʻldiradi. Yangi obyekt yaratilmaydi, eng yaxshi ball esa rekursiya ichida darhol hisoblanadi.

Kaloriya cheklovi har tilda boshqacha ifodalangan. **Rust**'da `Option<i64>`: `None` — "cheklov yoʻq", `Some(500)` — "aynan 500". **Go** va **Java**'da esa maxsus son: `ANY = -1`. Bu ishlaydi, lekin zaifroq. Kimdir bir kun "−1 kaloriya" degan maʼnoda shu sonni uzatsa, kod jim ravishda cheklovni olib tashlaydi. `Option` turi esa "qiymat yoʻq" va "qiymat bor" holatlarini til darajasida ajratadi.

Son turi ham muhim. Toʻrt yigʻindining koʻpaytmasi tez oʻsadi va 32 bitlik `int` ga sigʻmasligi mumkin. Shuning uchun Java ballni `long` da, Rust esa `i64` da hisoblaydi. Go'da `int` 64 bitlik.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Aralashma retseptlari

Beton, yem, oʻgʻit, choy aralashmasi — hammasida bir xil savol: umumiy miqdor belgilangan, har bir komponent bir nechta xususiyatga taʼsir qiladi, maqsad eng yaxshi muvozanat. Kaloriya sharti esa real hayotdagi qatʼiy talablarga oʻxshaydi: "oqsil aynan 18%", "narx 1 tonna uchun X dan oshmasin". Sanoatda bunday masalalar odatda **chiziqli dasturlash** bilan yechiladi. Lekin komponentlar 3–4 ta va qadam yirik boʻlsa, toʻliq qidiruv ham yetarli va uni tekshirish ancha oson.

### 2. Suv manbalarini aralashtirish

Suv taʼminotida baʼzan bir nechta manbadan kelgan suv aralashtiriladi, toki aralashmadagi tuz yoki nitrat miqdori meʼyordan oshmasin. Bu 2-qismning aynan oʻzi: "jami hajm qatʼiy", "bitta koʻrsatkich aynan yoki koʻpi bilan shuncha", qolganlari esa iloji boricha yaxshi. Monitoring datchiklaridan kelgan oʻlchovlar shunday hisob-kitobga bevosita kirish maʼlumoti boʻladi.

### 3. Brute force qachon toʻxtaydi

Toʻliq qidiruvning narxini oldindan hisoblash kerak. 4 ingredientda 176 851 ta retsept. 10 ingredientda esa `C(109, 9)`, yaʼni taxminan 4,3 trillion. Bu endi bir lahza emas, kunlar. Shuning uchun qoida oddiy: avval variantlar sonini formula bilan hisoblang, keyin usul tanlang. Millionlab boʻlsa, sinab koʻring. Trillionlab boʻlsa, aqlliroq usul qidiring.

---

## Xulosa

- **Avval variantlarni sanang, keyin usul tanlang.** 176 851 ta variant uchun toʻliq qidiruv — eng oddiy va eng ishonchli yoʻl.
- **Cheklovni tuzilmaning oʻziga qoʻying.** Oxirgi ingredient qolganini olsa, yigʻindini tekshirish shart emas.
- **Koʻpaytma bittagina nol bilan nolga aylanadi.** Eng yaxshi natija hamma xususiyat muvozanatda boʻlgan joyda.
- **"Qiymat yoʻq" holatini maxsus son bilan emas, tur bilan ifodalang.** `-1` oʻrniga `Option` yoki `null` ishlating.

---

**Sizga savol:** kodingizda `-1`, `0` yoki `9999` kabi "maxsus maʼnoli" sonlar bormi? Ular qachondir haqiqiy qiymat bilan adashib ketishi mumkinmi?

*Keyingi maqola — 16-kun: 500 ta Sue xola, qidiruv filtrlari va qoidani funksiya qilib uzatish.*
