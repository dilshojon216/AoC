---
title: "Nechta uy? Set nima uchun sanamaydi"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 3
date: 2026-12-04
tags: [advent-of-code, algoritmlar, set, hash, python, go, rust, java]
---

# Nechta uy? Set nima uchun sanamaydi

*Advent of Code 2015 · 3-kun: Perfectly Spherical Houses in a Vacuum*

## Masala: Santa toʻr boʻylab yuradi

Santa cheksiz toʻr shaklidagi shaharda sovgʻa tarqatyapti. Har bir uy toʻrning bitta katagida turadi. Dispetcher unga radio orqali yoʻnalish aytib turadi:

- `^` — shimolga, `v` — janubga;
- `>` — sharqqa, `<` — gʻarbga.

Santa har qadamdan keyin oʻsha uyga sovgʻa qoldiradi. Boshlangʻich uy ham sovgʻa oladi.

**1-qism:** kamida bitta sovgʻa olgan uylar nechta?

**2-qism:** endi Santaga Robo-Santa yordam beradi. Ikkalasi bir nuqtadan boshlaydi va koʻrsatmalarni navbat bilan oladi: birinchisi Santaga, ikkinchisi Robo-Santaga, uchinchisi yana Santaga. Endi nechta uy sovgʻa oladi?

| Koʻrsatma | 1-qism | 2-qism |
|---|:-:|:-:|
| `^>v<` | 4 | 3 |
| `^v^v^v^v^v` | 2 | 11 |

---

## Oddiy tilda

Toʻyga kelgan mehmonlarni sanayapsiz, deylik. Bir mehmon zalga uch marta kirib-chiqdi. U uch kishi emas, bitta kishi. Eshik oldida turgan odam mehmonning necha marta kirganini emas, roʻyxatda **bor-yoʻqligini** tekshiradi. Ismi roʻyxatda boʻlsa, qayta yozmaydi. Kech tugaganda roʻyxatdagi ismlarni sanaydi va javob tayyor.

Santaning masalasi xuddi shunday. Uy necha marta sovgʻa olgani muhim emas, faqat «bu uy roʻyxatdami?» degan savol bor. Dasturlashda bunday «takrorsiz roʻyxat» **set** (toʻplam) deyiladi.

---

## 1-qism: «nechta marta» emas, «boʻlganmi?»

Birinchi qaraganda masala uylarni sanashni soʻrayotgandek tuyuladi. Lekin savolni diqqat bilan oʻqing: bir uy nechta sovgʻa olgani qiziq emas. Muhimi bitta narsa — u roʻyxatda bormi yoki yoʻqmi.

Bunday savol uchun maxsus tuzilma bor: **set** (toʻplam). U har bir elementni faqat bir marta saqlaydi. Bir xil koordinatani ikkinchi marta qoʻshsangiz, hech narsa oʻzgarmaydi.

```python
MOVES = {"^": (0, 1), "v": (0, -1), ">": (1, 0), "<": (-1, 0)}

def visit(directions: str) -> set:
    x, y = 0, 0
    seen = {(x, y)}          # boshlangʻich uy ham hisob
    for ch in directions:
        dx, dy = MOVES[ch]
        x, y = x + dx, y + dy
        seen.add((x, y))
    return seen

def part1(text: str) -> int:
    return len(visit(text))
```

Javob — toʻplamning hajmi. Takrorlarni toʻplam oʻzi yoʻqotadi, hisoblagich kerak emas.

`MOVES` lugʻatiga ham eʼtibor bering. U toʻrtta `if` ni bitta qidiruvga almashtiradi. Yoʻnalishni oʻzgartirish yoki diagonal qadam qoʻshish kerak boʻlsa, faqat jadvalga bitta qator qoʻshiladi.

---

## 2-qism: ikki yoʻl, bitta toʻplam

Juft pozitsiyadagi belgilar Santaga, toqlari Robo-Santaga tegishli. Python'da satrni bunday ikkiga boʻlish uchun bitta kesim yetadi:

```python
def part2(text: str) -> int:
    return len(visit(text[0::2]) | visit(text[1::2]))
```

`text[0::2]` — 0-belgidan boshlab har ikkinchisi, `text[1::2]` — 1-belgidan boshlab. `|` belgisi ikki toʻplamni birlashtiradi. Ikkala yetkazuvchi ham kirgan uy natijada bir marta sanaladi.

`^v^v^v^v^v` misoli farqni yaxshi koʻrsatadi. Santa yolgʻiz yursa, ikki uy orasida borib-kelaveradi: javob 2. Ish ikkiga boʻlinsa, biri faqat shimolga, ikkinchisi faqat janubga ketadi: javob 11.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Gʻoya hamma tilda bir xil, farq faqat **kalitning turida**.

- **Python** — `(x, y)` kortej.
- **Go** — `struct{ x, y int }`, `map` kaliti sifatida.
- **Rust** — `(i32, i32)` va `HashSet`.

Uchalasida ham koordinata toʻgʻridan-toʻgʻri hash qilinadi.

**Java** versiyasi boshqacha yoʻl tutadi: koordinatani `"3x-5"` kabi satrga aylantirib, satrni `HashSet` ga qoʻyadi. Bu ishlaydi, lekin har qadamda yangi satr yaratiladi. Undan ham muhimi — bunday kalit xatoga moyil. Ajratuvchi belgi esdan chiqsa, `(1, 23)` va `(12, 3)` ikkalasi ham `"123"` boʻlib qoladi. Java'da toʻgʻri yechim — kichik `record Point(int x, int y)`: u `equals` va `hashCode` ni oʻzi yozadi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Saytga nechta odam kirdi

Sayt egasini sahifa necha marta ochilgani emas, **necha xil odam** kirgani qiziqtiradi. Bu aynan 1-qism: har bir tashrifchi identifikatori toʻplamga tushadi, javob esa toʻplamning hajmi.

Lekin millionlab tashrifchi boʻlsa, toʻyxonadagi roʻyxat ham juda qalinlashib ketadi. Shuning uchun katta saytlar boshqa yoʻl tutadi. Ular aniq raqam oʻrniga «taxminan 1 million 240 ming» degan javobga rozi boʻladi. Buning evaziga xotira ming barobar kam ketadi. Bunday usul **HyperLogLog** deyiladi. Masalan, Redis'da `PFCOUNT` buyrugʻi milliardta tashrifchini ham atigi 12 KB xotira bilan sanaydi, xatosi esa 1 % atrofida. Hayotda ham shunday tanlov tez-tez uchraydi: aniq, lekin qimmat javob yoki taxminiy, lekin arzon javob.

### 2. GPS-trekerdagi kataklar

Sigirning boʻyniga GPS-treker taqilgan, deylik. Uning yaylovning qancha qismini aylanib chiqqanini bilish uchun maydon katakchalarga boʻlinadi. Har bir GPS nuqta oʻz katagiga aylantiriladi va toʻplamga qoʻshiladi. Bir kunda bir necha ming nuqta keladi, kirilgan kataklar esa bir necha yuzta boʻladi. Hisob 3-kundagi bilan bir xil: koordinata, toʻplam, hajm.

### 3. Ikki ishchi, bitta natija

Saylov uchastkalarini tasavvur qiling. Har bir uchastka oʻz ovozlarini alohida sanaydi, keyin markaz natijalarni qoʻshib chiqadi. 2-qism ham shunday: Santa va Robo-Santa har biri oʻz roʻyxatini tuzadi, oxirida ikkala roʻyxat birlashtiriladi. Katta maʼlumotlar bilan ishlaydigan tizimlarda bu usul **map-reduce** deb ataladi. Toʻplamlar bu ish uchun ayniqsa qulay: ularni qaysi tartibda birlashtirsangiz ham, natija bir xil chiqadi.

---

## Xulosa

Bu masaladan uchta oddiy gap qoladi:

- **«Necha marta?» va «bormi?» — har xil savollar.** Ikkinchisi uchun hisoblagich emas, takrorsiz roʻyxat kerak. Toʻydagi mehmonlar roʻyxatini eslang.
- **Narsani boricha saqlang.** Koordinatani `"3x-5"` kabi satrga aylantirish oʻrniga juftlikning oʻzini saqlang. Shunda xato qilish qiyinroq boʻladi.
- **Katta ishni boʻlish mumkin.** Har kim oʻz roʻyxatini tuzadi, oxirida roʻyxatlar qoʻshiladi va natija oʻzgarmaydi.

---

**Sizga savol:** loyihangizda «noyob» narsalarni sanaydigan joy bormi? U yerda aniq javob kerakmi yoki 1 % xato ham yaraydimi?

*Keyingi maqola — 4-kun: MD5, million urinish va Bitcoin'dagi proof-of-work.*
