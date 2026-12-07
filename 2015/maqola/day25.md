---
title: "Qor mashinasining kodi: diagonal formula, tez daraja va HTTPS siri"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 25
date: 2026-12-25
tags: [advent-of-code, algoritmlar, modulli-arifmetika, tez-daraja, kriptografiya, rsa, diffie-hellman, python, go, rust, java]
---

# Qor mashinasining kodi: diagonal formula, tez daraja va HTTPS siri

*Advent of Code 2015 · 25-kun: Let It Snow*

## Masala: diagonal boʻylab toʻldirilgan jadval

Qor yogʻdiradigan ob-havo mashinasi ishga tushmayapti — u maxfiy kod soʻrayapti. Qoʻllanmada kodlar cheksiz jadvalga yozilgan. Jadval gʻalati tartibda toʻldiriladi: chap pastdan oʻng yuqoriga, diagonal boʻylab. Har bir katakning tartib raqami quyidagicha:

|  | 1-ustun | 2-ustun | 3-ustun | 4-ustun |
|---|--:|--:|--:|--:|
| **1-satr** | 1 | 3 | 6 | 10 |
| **2-satr** | 2 | 5 | 9 | 14 |
| **3-satr** | 4 | 8 | 13 | 19 |
| **4-satr** | 7 | 12 | 18 | 25 |

Kodlar esa bir qoida bilan hosil boʻladi. Birinchisi — 20151125. Har keyingisi: oldingi kodni 252533 ga koʻpaytirib, 33554393 ga boʻlgandagi **qoldiq**. Masalan, 1-katakda 20151125, 2-katakda (2-satr, 1-ustun) 31916031, 3-katakda (1-satr, 2-ustun) 18749137.

**1-qism:** input faylida berilgan satr va ustundagi kod qanday?

**2-qism** yoʻq. Ellikinchi yulduz oldingi 49 tasi yigʻilganda sovgʻa sifatida beriladi. Bu — butun 2015-yil seriyasining oxirgi masalasi.

---

## Oddiy tilda

Zinapoyaning eng yuqorisiga chiqish kerak. Pogʻonama-pogʻona yurish mumkin, lekin pogʻonalar 8 million boʻlsa-chi? Bittalab yurish oylar oladi.

Boshqa yoʻl bor: qogʻozni buklashni eslang. Har buklashda qalinlik ikki barobar oshadi. 23 marta buklasangiz, qalinlik 8 milliondan oshadi. "Bittalab qoʻshish" oʻrniga "har qadamda ikki barobar" — 25-kundagi ikkinchi gʻoya shu.

Birinchi gʻoya esa yanada soddaroq: kerakli katakka yetguncha jadvalni toʻldirib oʻtirmasdan, uning **tartib raqamini** formula bilan hisoblash.

---

## 1-qadam: katakning tartib raqami

Diagonallarni sanaymiz. (satr, ustun) katak `d = satr + ustun − 1`-diagonalda yotadi. Masalan (3, 2) — 4-diagonalda. Undan oldingi diagonallarda 1 + 2 + … + (d−1) ta katak bor. Bu yigʻindi — `d(d−1)/2`. Diagonal ichida esa katak ustun raqami boʻyicha joylashgan:

```python
def index(row, col):
    d = row + col - 1
    return d * (d - 1) // 2 + col
```

Jadval bilan tekshiramiz: (3, 2) uchun `d = 4`, `4·3/2 + 2 = 8`. Jadvalda ham 8. Formulani har doim shunday kichik kataklarda sinab koʻrish kerak — 25-kundagi eng koʻp xato "bittaga siljish"dan chiqadi.

---

## 2-qadam: koʻpaytirishni darajaga aylantirish

Har qadamda bir xil son bilan koʻpaytiramiz. Demak `n`-kod — birinchi kodni koʻpaytuvchining `(n−1)`-darajasiga koʻpaytirish:

```text
kod(n) = 20151125 × 252533^(n−1) mod 33554393
```

`mod` — boʻlishdan qolgan qoldiq. Qoldiqni har qadamda olish mumkin, natija oʻzgarmaydi. Bu sonlarni kichik saqlaydi: 33554393 — 2²⁵ dan sal kichik tub son, demak ikki qoldiqning koʻpaytmasi 2⁵⁰ dan oshmaydi va 64 bitli songa bemalol sigʻadi.

Endi daraja. Masalan 2000-satr va 2000-ustun atrofidagi katakning tartib raqami 8 millionga yaqin. 8 million marta koʻpaytirish kompyuter uchun ham sezilarli ish. **Tez daraja koʻtarish** (kvadratga oshirib koʻpaytirish) buni 50 ga yaqin amalga tushiradi:

```python
def power(base, e, mod):
    result = 1
    while e > 0:
        if e & 1:                       # koʻrsatkichning oxirgi biti 1 boʻlsa
            result = result * base % mod
        base = base * base % mod        # base, base², base⁴, base⁸, ...
        e >>= 1                         # keyingi bitga oʻtamiz
    return result
```

Gʻoya ikkilik sanoq sistemasida. 13 = 8 + 4 + 1, demak `x¹³ = x⁸ · x⁴ · x¹`. `x²`, `x⁴`, `x⁸` larni ketma-ket kvadratga oshirib olamiz va faqat kerakli bitlardagilarini koʻpaytiramiz. 8 millionlik koʻrsatkich 23 bitli, shuning uchun sikl 23 marta aylanadi.

Python'da bu tayyor: `pow(a, e, m)`. Repodagi yechim aynan shuni ishlatadi:

```python
def code(row, col):
    diagonal = row + col - 1
    index = diagonal * (diagonal - 1) // 2 + col
    return FIRST * pow(MULT, index - 1, MOD) % MOD
```

Masaladagi (6, 6) katak uchun bu 27995004 beradi — qoʻllanmadagi jadval bilan bir xil.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Python** — uch qator, `pow` ichida tez daraja. Sonlar cheksiz katta, shuning uchun toshib ketish haqida oʻylash shart emas.

**Go** va **Rust** tez darajani qoʻlda, yuqoridagi sikl bilan yozgan. Rust `i64` ni aniq koʻrsatadi. Go esa oddiy `int` ishlatadi. Bugungi 64 bitli kompyuterlarda `int` 64 bit va hammasi toʻgʻri. Lekin 32 bitli platformada (masalan, ayrim mikrokontrollerlarda) `int` 32 bit boʻladi va `base * base` toshib ketadi. `int64` deb yozish xavfsizroq edi.

**Java** `BigInteger.modPow` ni chaqiradi. Bu toʻgʻri va oʻqishga oson, lekin bu yerda ortiqcha ogʻir: sonlar `long` ga bemalol sigʻadi, `BigInteger` esa har amalda yangi obyekt yaratadi. 25-kunda bu sezilmaydi, chunki amallar soni ozgina.

Repodagi oʻlchov: Rust 5 ms, Go 6 ms, Python 33 ms, Java 82 ms. Hisobning oʻzi mikrosekundlar oladi, qolgani — dasturni ishga tushirish.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Diffie–Hellman va RSA

1976-yilda Uitfild Diffi va Martin Xellman "New Directions in Cryptography" maqolasini chop etishdi. Unda ikki kishi ochiq kanal orqali umumiy maxfiy kalit kelishib olishi mumkinligi koʻrsatilgan. Hisob 25-kundagining aynan oʻzi: `g^a mod p`. Ular bu ish uchun 2015-yilgi Tyuring mukofotini olishgan. Bir yildan soʻng Rivest, Shamir va Adleman RSA ni ixtiro qilishdi (maqolasi 1978-yilda chiqqan) — u ham shifrlash va imzoni tez daraja koʻtarish orqali bajaradi.

Eng qiziq tomoni: 25-kundagi savolni teskari qoʻysak. "Kod maʼlum, u nechanchi katakda?" — bu **diskret logarifm** masalasi. Katta sonlar uchun uni tez yechadigan usul maʼlum emas. Bir tomonga oson, teskari tomonga qiyin — kriptografiya aynan shu nosimmetriyaga tayanadi.

### 2. HTTPS va MQTT ustidagi TLS

Brauzer saytga HTTPS orqali ulanganda, TLS qoʻl siqishuvi (handshake) kalit kelishuvini bajaradi. TLS 1.3 da bu kelishuv har ulanish uchun yangi Diffie–Hellman kaliti bilan qilinadi, bugun koʻpincha elliptik egri chiziqli variantida. Sonlar boshqa, gʻoya oʻsha. IoT qurilma EMQX brokeriga MQTT orqali TLS bilan (odatda 8883-port) ulanganda ham xuddi shu jarayon ketadi.

### 3. Tasodifiy sonlar generatori

25-kundagi "oldingisini koʻpaytirib, qoldiq olish" qoidasi — **Lehmer generatori**, 1951-yilda chop etilgan. Uning bir varianti (Park–Miller, MINSTD) bugun ham C++ standart kutubxonasida bor. Tub modul va toʻgʻri tanlangan koʻpaytuvchi uzun takrorlanmaydigan ketma-ketlik beradi. Kriptografiya uchun bu yaramaydi — keyingi sonni oldindan aytish oson. Lekin simulyatsiya va testlar uchun tez va qayta takrorlanadigan sonlar kerak boʻlsa, bu oddiy va ishonchli usul.

---

## Xulosa

- **Koordinatani tartib raqamiga aylantiring.** `d(d−1)/2 + ustun` — jadvalni toʻldirmasdan kerakli katakka sakrash.
- **Takroriy koʻpaytirish — bu daraja.** Bir xil son bilan `n` marta koʻpaytirish `xⁿ` ga teng.
- **Darajani bitlar boʻyicha koʻtaring.** Millionlab koʻpaytirish oʻrniga bir necha oʻnlab amal.
- **Qoldiqni har qadamda oling.** Sonlar kichik qoladi va 64 bitga sigʻadi.

---

## 25 kundan keyin

25 ta masala bitta katta saboqqa yigʻiladi: avval masalaning shaklini toping, keyin kod yozing. Baʼzan shakl — toʻplam ([Nechta uy? Set nima uchun sanamaydi](day3.html)), baʼzan — kesh ([Simlar, keshlar va Excel qanday hisoblaydi](day7.html)), baʼzan — hamma variantlarni sinash ([Hamma yoʻllarni sinab koʻrish: Santa, kommivoyajer va kuryer](day9.html)). Oxirgi kunlarda esa shakl grafga ([Eng arzon gʻalaba](day22.html)) va formulaga aylandi. Brute force qachon yetishini va qachon fikrlash kerakligini bilish — 2015-yilning asosiy darsi.

Navbatda — Advent of Code 2016.

---

**Sizga savol:** qurilmalaringiz serverga qanday ulanadi — TLS bilan yoki ochiq kanal orqali? Agar TLS boʻlsa, sertifikat va kalitlar qurilmaga qanday yetib boradi?
