---
title: "RPG doʻkoni: hamma variantni sinash qachon eng toʻgʻri qaror"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 21
date: 2026-12-21
tags: [advent-of-code, algoritmlar, brute-force, kombinatorika, simulyatsiya, python, go, rust, java]
---

# RPG doʻkoni: hamma variantni sinash qachon eng toʻgʻri qaror

*Advent of Code 2015 · 21-kun: RPG Simulator 20XX*

## Masala: boss bilan jang

Kichkina Genri yangi kompyuter oʻyini oldi, lekin bossni yengolmayapti. Oʻyinchining 100 jon (HP) balli bor. Bossning ham jon, zarar va zirh koʻrsatkichlari bor.

Jang navbatma-navbat: avval oʻyinchi uradi, keyin boss. Har bir zarbada `zarar − raqib zirhi` qadar jon kamayadi, lekin kamida 1. Kimning joni birinchi 0 ga tushsa, oʻsha yutqazadi.

Jangdan oldin doʻkondan jihoz olinadi:

- **qurol** — aynan bitta (5 xil);
- **zirh** — bitta yoki umuman olmaslik (5 xil);
- **uzuk** — nol, bitta yoki ikkita, lekin bir xil uzukni ikki marta emas (6 xil).

Masaladagi misol: oʻyinchida 8 jon, 5 zarar, 5 zirh; bossda 12 jon, 7 zarar, 2 zirh.

| Navbat | Kim uradi | Zarba | Qolgan jon |
|---|---|--:|---|
| 1 | oʻyinchi | 5 − 2 = 3 | boss 9 |
| 2 | boss | 7 − 5 = 2 | oʻyinchi 6 |
| 3 | oʻyinchi | 3 | boss 6 |
| 4 | boss | 2 | oʻyinchi 4 |
| 5 | oʻyinchi | 3 | boss 3 |
| 6 | boss | 2 | oʻyinchi 2 |
| 7 | oʻyinchi | 3 | **boss 0** |

Oʻyinchi 2 jon bilan yutdi.

**1-qism:** yutish uchun eng kamida qancha tilla sarflash kerak?

**2-qism:** sotuvchi aldamoqchi. U eng koʻp tillani olib, baribir **yutqazadigan** jihozni sotmoqchi. Bu qancha tilla?

---

## Oddiy tilda

Tushlikka oshxonaga kirdingiz. Menyu: 5 xil birinchi taom, 6 xil ichimlik (yoki ichimliksiz) va 22 xil salat varianti. Qaysi biri eng arzon, lekin toʻyimli? Menyuni ikki daqiqada boshidan oxirigacha koʻrib chiqish mumkin. Bu yerda murakkab reja tuzish vaqtni behuda sarflash.

21-kun aynan shunday: variantlar shunchalik kamki, **hammasini sinash** eng oddiy, eng tez yoziladigan va eng ishonchli yoʻl.

---

## Yechim: avval sanaymiz, keyin sinaymiz

Avval savol: jami nechta toʻplam bor? Uzuklar uchun: hech narsa (1) + bitta uzuk (6) + ikkita turli uzuk (6 tadan 2 ta tanlash = 15) = 22 variant. Demak:

**5 qurol × 6 zirh varianti × 22 uzuk varianti = 660 ta toʻplam.**

660 ta jangni hisoblash kompyuter uchun sezilmas lahza. Algoritm tanlashdan oldin qidiruv hajmini sanash — bu kunning asosiy darsi.

"Zirh ixtiyoriy" qoidasi uchun alohida `if` yozmaymiz. Roʻyxatga narxi, zarari va zirhi 0 boʻlgan "boʻsh zirh" qoʻshamiz:

```python
ARMORS = [(0, 0, 0), (13, 0, 1), (31, 0, 2), ...]
```

Barcha toʻplamlarni **generator** — qiymatlarni birma-bir, kerak boʻlganda beradigan funksiya — yasaydi:

```python
def loadouts():
    rings = [c for n in range(3) for c in combinations(RINGS, n)]
    for weapon in WEAPONS:
        for armor in ARMORS:
            for pair in rings:
                yield tuple(map(sum, zip(weapon, armor, *pair)))
```

`combinations(RINGS, n)` — 6 ta uzukdan `n` tasini tartibsiz tanlashning barcha usullari. `zip` va `sum` esa narx, zarar va zirhni ustunma-ustun qoʻshadi.

### Jangni simulyatsiya qilmasdan hisoblash

Jadvaldagi kabi navbat bilan urib chiqish shart emas. Kim necha zarbada yengishini sanash yetarli:

```python
def wins(hp, damage, armor, boss_hp, boss_damage, boss_armor):
    mine = max(1, damage - boss_armor)
    his = max(1, boss_damage - armor)
    return (boss_hp + mine - 1) // mine <= (hp + his - 1) // his
```

`(a + b - 1) // b` — butun sonlarda **yuqoriga yaxlitlab** boʻlish. Misolda bossni 12 / 3 = 4 zarbada, oʻyinchini 8 / 2 = 4 zarbada yengish mumkin. Oʻyinchi birinchi uradi, shuning uchun teng boʻlsa ham u yutadi — `<=` belgisi shuni bildiradi.

Ikkala javob bitta qatordan:

```python
part1 = min(cost for cost, d, a in loadouts() if wins(100, d, a, *boss))
part2 = max(cost for cost, d, a in loadouts() if not wins(100, d, a, *boss))
```

2-qism — 1-qismning teskarisi: `min` oʻrniga `max`, `wins` oʻrniga `not wins`.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Python uzuk juftlarini `combinations` bilan oladi. Go, Rust va Java esa 0-indeksga "uzuk yoʻq" qoʻyib, ikki ichma-ich sikl yuritadi va faqat `i == j && i != 0` holatini tashlaydi. Bu toʻgʻri ishlaydi, lekin har bir juft **ikki marta** tekshiriladi: (1, 2) ham, (2, 1) ham, "yoʻq + uzuk" ham, "uzuk + yoʻq" ham. Natijada 660 oʻrniga 5 × 6 × 43 = 1 290 jang. Javob oʻzgarmaydi — `min` va `max` takrorga befarq — faqat ish ikki baravar.

Uchala kompilyatsiya qilinadigan til bitta sikl ichida ikkala javobni birga yigʻadi: yutsa `best`, yutqazsa `worst`. Python esa qidiruvni ikki marta yuritadi. Hajm kichik boʻlgani uchun ikkalasi ham bir lahzada tugaydi: Rust va Go 6 ms, Python 42 ms, Java 95 ms (asosan JVM ishga tushishi).

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Qurilma konfiguratsiyasini tanlash

Suv sathi datchigi uchun modem (LoRa yoki NB-IoT), batareya (3 xil) va quyosh paneli (panelsiz yoki 2 xil) tanlash kerak. Har bir kombinatsiya uchun narx va necha kun ishlashini formula bilan hisoblash mumkin. 2 × 3 × 3 = 18 variant. Optimizatsiya kutubxonasi oʻrniga oddiy jadval va ichma-ich sikl yetadi, natija esa tushunarli: har bir variant koʻz oldingizda.

### 2. Test matritsasi

CI tizimida testlar bir nechta Node.js versiyasi, bir nechta maʼlumotlar bazasi va operatsion tizim kombinatsiyasida ishga tushiriladi. Kombinatsiyalar bir necha oʻnta boʻlsa, hammasini sinash eng ishonchli yoʻl. Faqat ular yuzlab boʻlsa, juftlik usuli kabi qisqartirishlar kerak boʻladi.

### 3. "Avval sanang" qoidasi

Murakkab algoritm yozishdan oldin bitta savol bering: variantlar nechta? 660 ta boʻlsa — brute force. Million boʻlsa — ehtimol hali ham brute force. Milliard boʻlsa — aqlliroq yoʻl kerak. Oddiy yechim kamroq xato qiladi, tezroq yoziladi va keyin oʻqiydigan odamga tushunarli.

---

## Xulosa

- **Algoritm tanlashdan oldin variantlarni sanang.** 660 ta toʻplam uchun aqlli qidiruv kerak emas.
- **"Ixtiyoriy"ni boʻsh narsa bilan almashtiring.** Narxi 0 boʻlgan zirh kodni `if` lardan qutqaradi.
- **Simulyatsiya oʻrniga hisoblang.** Yuqoriga yaxlitlangan boʻlish bilan kim necha zarbada yengishi bir qatorda topiladi.
- **Takrorlangan ish javobni buzmasa ham, isrof.** Tartibli juftlar 660 oʻrniga 1 290 jang beradi.

---

**Sizga savol:** oxirgi marta qachon murakkab yechim yozib, keyin variantlar atigi bir necha oʻnta ekanini bilib qoldingiz?

*Keyingi maqola — 22-kun: sehrgar jangi, holatlar fazosi va Dijkstra algoritmi.*
