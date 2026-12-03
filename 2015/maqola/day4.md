---
title: "Million urinish: MD5, brute force va Bitcoin"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 4
date: 2026-12-04
tags: [advent-of-code, algoritmlar, hash, md5, proof-of-work, java, go, rust, python]
---

# Million urinish: MD5, brute force va Bitcoin

*Advent of Code 2015 · 4-kun: The Ideal Stocking Stuffer*

## Masala: oltin sonni topish

Santa elflar uchun "AdventCoin" qazib olmoqchi. Buning uchun bitta maxfiy kalit berilgan, masalan `abcdef`. Kalitning oxiriga son qoʻshiladi va natijaning **MD5 hashi** hisoblanadi.

MD5 — istalgan matnni 32 ta oʻn oltilik raqamdan iborat "barmoq iziga" aylantiradigan funksiya. Matndagi bitta harf oʻzgarsa ham, natija butunlay boshqacha chiqadi.

**1-qism:** hashi **beshta nol** bilan boshlanadigan eng kichik musbat sonni toping.

**2-qism:** endi **oltita nol** kerak.

`abcdef` kaliti uchun javob 609043. `abcdef609043` ning hashi `000001dbbf...` bilan boshlanadi.

---

## Oddiy tilda

Hash funksiyasini goʻsht maydalagich deb tasavvur qiling. Unga goʻsht solsangiz, qiyma chiqadi. Qiymaga qarab esa qaysi boʻlak goʻsht solinganini aytib boʻlmaydi, uni orqaga qaytarib ham boʻlmaydi. Boʻlak sal boshqacha boʻlsa, qiyma ham boshqacha chiqadi.

Masala bizdan shuni soʻrayapti: qiyma maʼlum bir shaklda chiqishi uchun maydalagichga nima solish kerak? Javobni hisoblab topadigan formula yoʻq. Yagona yoʻl — solib koʻrish: 1, 2, 3, 4 va hokazo, toki kerakli natija chiqmaguncha.

Bu lotereya biletiga oʻxshaydi. Biletni tekshirish bir soniya oladi, yutuqli biletni topish uchun esa millionta bilet sotib olish kerak. Bu gʻoya maqolaning oxirida Bitcoin'da qaytadan chiqadi.

---

## Hiyla yoʻq, faqat sinash

Bu masalada qisqa yoʻl yoʻq va bu tasodif emas. Yaxshi hash funksiyasining asosiy xususiyati shunda: kirishni bilib, natijani taxmin qilib boʻlmaydi. Teskari yoʻl ham yoʻq. Demak yagona usul — sonlarni birma-bir sinab koʻrish, yaʼni **brute force**.

Qancha urinish kerakligini hisoblash mumkin. Hashning har bir oʻn oltilik raqami 16 xil qiymat oladi. Birinchi raqamning 0 boʻlish ehtimoli 1/16, beshtasining hammasi 0 boʻlishi esa 1/16⁵. Oʻrtacha:

| Nollar | Oʻrtacha urinish |
|:-:|--:|
| 5 | 16⁵ = 1 048 576 |
| 6 | 16⁶ = 16 777 216 |

Har bir qoʻshimcha nol ishni **16 barobar** oshiradi. Bu raqamni eslab qoling, maqola oxirida u Bitcoin'da yana chiqadi.

```python
def mine(key: str, prefix: str, start: int = 0) -> int:
    base = hashlib.md5(key.encode())
    n = start
    while True:
        h = base.copy()              # kalit qismi bir marta hisoblanadi
        h.update(str(n).encode())
        if h.hexdigest().startswith(prefix):
            return n
        n += 1
```

`base.copy()` ga eʼtibor bering. Kalit har urinishda bir xil, shuning uchun MD5 uni bir marta "yutadi", keyin esa har safar faqat shu holatdan nusxa olinadi.

---

## 2-qism 1-qismdan davom etadi

Oltita nol bilan boshlangan hash beshta nol bilan ham boshlanadi. Demak 2-qism javobi 1-qism javobidan kichik boʻlishi mumkin emas. Shunday ekan, qidiruvni 0 dan emas, 1-qismning javobidan boshlash kerak:

```python
def part2(text: str) -> int:
    return mine(text, "000000", mine(text, "00000"))
```

Bu kichik fikr bir million hashni tejaydi.

<!-- animatsiya -->

---

## Asl voqea: Java nega 6 soniya ishladi

Benchmark jadvalimda bu kun hammadan ajralib turadi:

| Til | Vaqt |
|---|--:|
| Go | 156 ms |
| Rust | 158 ms |
| Python | 496 ms |
| **Java** | **6 016 ms** |

Java odatda Python'dan tez ishlaydi. Bu yerda esa u 12 barobar sekinroq. Sabab tilda emas, kodda edi. Uchta xato bor:

```java
static String md5(String data) {
    MessageDigest md = MessageDigest.getInstance("MD5");   // 1
    byte[] hashBytes = md.digest(data.getBytes());
    StringBuilder hex = new StringBuilder();
    for (byte b : hashBytes) {
        hex.append(String.format("%02x", b));               // 2
    }
    return hex.toString();
}
```

1. **Har urinishda yangi `MessageDigest`.** `getInstance` arzon chaqiruv emas, u millionlab marta takrorlanadi.
2. **Har bir bayt uchun `String.format`.** Bitta hash uchun 16 ta format, 16 milliondan ortiq urinishda bu yuzlab million format degani. Holbuki bizga hex satr umuman kerak emas.
3. **2-qism 0 dan qaytadan boshlanadi.** 1-qismda bajarilgan ish takrorlanadi.

Tuzatilgan versiya baytlarning oʻzini tekshiradi. Beshta nol degani: birinchi ikki bayt 0 va uchinchi baytning yuqori yarmi 0.

```java
static boolean hasLeadingZeros(byte[] hash, int zeros) {
    for (int i = 0; i < zeros / 2; i++) {
        if (hash[i] != 0) return false;
    }
    return zeros % 2 == 0 || (hash[zeros / 2] & 0xF0) == 0;
}
```

Shu uch oʻzgarishdan keyin Java'ning oʻzi taxminan 0,3 soniyada ishlaydi. Javoblar oʻsha-oʻsha.

Go va Rust versiyalari boshidan shunday yozilgan edi: bayt tekshiruvi, qayta ishlatiladigan bufer (Go'da `strconv.AppendInt`, Rust'da `clone()`). Benchmark'dagi farqning hammasi shu yerdan kelgan.

Bu yerdan chiqadigan saboq: **«bu til sekin» deyishdan oldin profilni koʻring.** Koʻp hollarda sekinlik ichki siklda ortiqcha ish qilayotgan bitta qatorda yashirinadi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Bitcoin: xuddi shu masala, faqat kattaroq

4-kun aslida Bitcoin'ning yuragi boʻlgan **proof-of-work** (ish isboti) gʻoyasining kichik nusxasi.

Bitcoin'da tranzaksiyalar "bloklarga" yigʻiladi. Yangi blokni zanjirga qoʻshish uchun "qazuvchi" (miner) xuddi bizning masaladagi ishni qiladi: blok maʼlumotiga son qoʻshib hash hisoblaydi. Hash boshida yetarlicha nol boʻlmaguncha keyingi sonni sinaydi. Faqat farq bor: Bitcoin MD5 emas, SHA-256 ishlatadi.

Farq faqat miqyosda. AoC'da beshta nol bitta kompyuterda bir soniyada topiladi. Bitcoin'da qiyinlik shunday tanlanadiki, butun dunyodagi qazuvchilar birgalikda bitta blokni oʻrtacha 10 daqiqada topadi. Qazuvchilar koʻpayib, blok tezroq topila boshlasa, tarmoq talabni kuchaytiradi. Bu har 2 016 blokda, yaʼni taxminan ikki haftada bir marta sodir boʻladi.

Nega bu tizimni himoya qiladi? Lotereyani eslang. Bilet yutganini hamma bir soniyada tekshira oladi, lekin soxta yutuqli bilet yasash uchun haqiqatan millionlab urinish qilish kerak. **Tekshirish arzon, topish qimmat** — tarmoq xavfsizligi aynan shu farqqa tayanadi.

### 2. Spamga qarshi: Hashcash

Proof-of-work Bitcoin'dan oldin paydo boʻlgan. 1997-yilda Adam Back **Hashcash** tizimini taklif qilgan. Unda har bir email bilan birga kichik bir "nol topish" masalasining yechimi yuboriladi. Oddiy foydalanuvchi uchun bu bir soniyalik ish. Million xat yuboradigan spammer uchun esa million soniya. Bugungi kunda baʼzi saytlar botlarga qarshi xuddi shu gʻoyadagi "koʻrinmas CAPTCHA"lardan foydalanadi.

### 3. MD5 nega xavfsizlik uchun yaramaydi

AoC'da MD5 ishlatilishi tabiiy, chunki bu yerda xavfsizlik masalasi yoʻq. Lekin real tizimda MD5 bilan parol saqlash xato. Uning ikki muammosi bor:

- **Juda tez.** Bizning kodimiz bir soniyada million MD5 hisobladi. Parolni sindirmoqchi boʻlgan odam ham xuddi shunday qiladi.
- **Kolliziyalar topilgan.** 2004-yildan beri bir xil hashli ikki xil faylni yasash mumkin.

Parollar uchun ataylab **sekin** qilib yaratilgan funksiyalar ishlatiladi: bcrypt, scrypt, Argon2. Ularda «oltinchi nol» bilan bir xil gʻoya bor: tekshirish qimmat boʻlsin, toki brute force mumkin boʻlmay qolsin.

---

## Xulosa

Bu masaladan qoladigan oddiy gaplar:

- **Baʼzi masalalarda aqlli yoʻl yoʻq.** Qiymani goʻshtga qaytarib boʻlmaydi, faqat solib koʻrish mumkin. Bunda tezlik algoritmdan emas, har bir urinishni qanchalik arzon qilganingizdan keladi.
- **Qilingan ishni ikkinchi marta qilmang.** Oltita nol qidirganda beshta nol topilgan joydan davom eting.
- **«Til sekin» deyishdan oldin oʻz kodingizga qarang.** Java 6 soniyadan 0,3 soniyaga tushdi, tilni almashtirmasdan, uchta qatorni tuzatish bilan.
- **Tekshirish oson, topish qiyin.** Bitcoin ham, parol himoyasi ham shu oddiy fikrga qurilgan.

---

**Sizga savol:** sizning loyihangizda parollar qaysi funksiya bilan hash qilinadi? Bunga ishonchingiz komilmi?

*Keyingi maqola — 5-kun: regex, backreference va Go nega ularni ataylab qoʻllamaydi.*
