---
title: "500 ta Sue xola: qidiruv filtri va qoidani funksiya qilib uzatish"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 16
date: 2026-12-16
tags: [advent-of-code, algoritmlar, filtrlash, yuqori-tartibli-funksiya, strategy-pattern, python, go, rust, java]
---

# 500 ta Sue xola: qidiruv filtri va qoidani funksiya qilib uzatish

*Advent of Code 2015 · 16-kun: Aunt Sue*

## Masala: sovgʻani kim yubordi?

Sizga Sue xoladan sovgʻa keldi. Muammo shundaki, sizda 500 ta Sue ismli xola bor va qaysi biri yuborgani nomaʼlum.

Yordamga maxsus tahlil mashinasi keladi. U sovgʻani tekshiradi va oʻnta narsa boʻyicha natija beradi: bolalar, mushuklar, itlarning toʻrt zoti, oltin baliqlar, daraxtlar, mashinalar va atirlar soni. Masalan, mushuklar — 7, daraxtlar — 3, mashinalar — 2.

Har bir Sue haqida esa faqat **uchta narsani** eslaysiz. Qolganlari esingizda yoʻq. Bu "yoʻq" degani "nol" emas, balki "nomaʼlum" degani.

Gʻoyani koʻrsatish uchun oʻzimiz uchta Sue toʻqib chiqaramiz (bu masalaning maʼlumoti emas):

| Sue | Eslaganlarimiz | 1-qism | 2-qism |
|---|---|:-:|:-:|
| 1 | mushuk 8, mashina 2, oltin baliq 1 | ✗ | ✓ |
| 2 | bolalar 3, mushuk 7, daraxt 3 | ✓ | ✗ |
| 3 | mushuk 9, pomeranian 4, mashina 2 | ✗ | ✗ |

**1-qism:** maʼlum boʻlgan uchala qiymati mashina natijasiga **aynan teng** boʻlgan Sue qaysi? Misolda — Sue 2.

**2-qism:** maʼlum boʻladiki, mashina eskirgan. Mushuk va daraxt uchun koʻrsatilgan son — bu "**koʻproq**" degani. Pomeranian va oltin baliq uchun esa "**kamroq**". Qolganlari avvalgidek aynan teng. Endi qaysi Sue?

Misolda Sue 2 yiqiladi: mushuklar 7 ta, lekin endi 7 dan *koʻp* boʻlishi kerak. Sue 1 esa mos keladi: 8 > 7, mashina aynan 2, oltin baliq 1 < 5. Sue 3 ham mushuk boʻyicha oʻtadi (9 > 7), lekin pomeranianlar 3 dan kam boʻlishi kerak, unda esa 4 ta. Javob — Sue 1.

---

## Oddiy tilda

Militsiyaga guvoh keldi. U oʻgʻrini shunday tasvirlaydi: "boʻyi baland, koʻzoynak taqqan, qora kurtkada". Soch rangini koʻrmagan. Soch rangi esa *nomaʼlum*, "sochi yoʻq" degani emas. Agar "sochi yoʻq" deb qidirsangiz, bitta ham gumondor topilmaydi.

2-qism esa boshqa guvohga oʻxshaydi: "Boʻyi 180 dan baland edi, yoshi 30 dan kichik". Endi baʼzi belgilar aniq son emas, balki oraliq. Qidiruv usuli oʻsha-oʻsha: har bir gumondorni roʻyxatdan oʻtkazamiz. Faqat taqqoslash qoidasi oʻzgardi.

---

## Yechim: qidiruv bitta, qoida ikkita

Mashina natijasini lugʻatda saqlaymiz (`TAPE`). Har bir Sue ham lugʻat: faqat maʼlum uchta narsa. Qidiruv funksiyasi esa qoidani **argument sifatida** qabul qiladi:

```python
def find(text, ok):
    for n, props in parse(text).items():
        if all(ok(k, v) for k, v in props.items()):
            return n
    return -1
```

`ok` — bu son yoki satr emas, **funksiya**. `find` uni har bir narsa uchun chaqiradi: "bu qiymat mos keladimi?". Funksiyani boshqa funksiyaga uzatish **yuqori tartibli funksiya** deyiladi. Bu yerda qidiruv "qanday aylanish"ni biladi, qoida esa "nimani mos deb hisoblash"ni.

`all(...)` hammasi rost boʻlsa `True` qaytaradi va birinchi yolgʻonda darhol toʻxtaydi. Koʻp Sue birinchi narsadayoq yiqiladi, qolganlari tekshirilmaydi.

1-qism qoidasi:

```python
def exact(key, have):
    return TAPE[key] == have
```

2-qism qoidasi:

```python
def ranged(key, have):
    if key in ("cats", "trees"):
        return have > TAPE[key]           # koʻproq
    if key in ("pomeranians", "goldfish"):
        return have < TAPE[key]           # kamroq
    return exact(key, have)
```

Ikkala javob: `find(text, exact)` va `find(text, ranged)`. 2-qism uchun yangi sikl yozilmadi, faqat bitta kichik funksiya qoʻshildi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Gʻoya toʻrttala tilda bir xil, faqat "funksiya turi" har xil yoziladi:

| Til | Qoidaning turi | 2-qismni chaqirish |
|---|---|---|
| Python | oddiy funksiya | `find(text, ranged)` |
| Java | `BiPredicate<String, Integer>` | `find(data, Day16::ranged)` |
| Go | `func(string, int) bool` | `day16Find(input, day16Ranged)` |
| Rust | `fn(&str, u32) -> bool` | `find(input, ranged)` |

Java'dagi `Day16::ranged` — **metod havolasi**: "shu metodni funksiya sifatida uzat" degani. Java'da qisqa tutashuv `while (ok && p.find())` bilan, Go'da `break` bilan, Rust'da `.all()` bilan qilinadi.

Eng qiziq farq — mashina natijasida **yoʻq** narsa kelib qolsa nima boʻladi. Masala maʼlumotida bunday holat yoʻq, lekin kod mustahkamligini shu koʻrsatadi.

- **Rust**'da `tape(key)` `Option` qaytaradi. Nomaʼlum narsa hech qachon `Some(have)` ga teng emas, shuning uchun bu Sue shunchaki mos kelmaydi.
- **Python**'da `TAPE[key]` `KeyError` bilan yiqiladi. Shovqinli, lekin halol.
- **Java**'da `TAPE.get(key)` `null` qaytaradi, `null == have` esa `NullPointerException` beradi. Bu ham yiqilish, lekin sababi darrov koʻrinmaydi.
- **Go** eng xavfli: yoʻq kalit uchun map jim ravishda 0 qaytaradi. "Akitas: 0" va "bunday narsa yoʻq" farqlanmaydi. Bu 16-kunning asosiy tuzogʻi — "nomaʼlum ≠ nol" — aynan til darajasida.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. API qidiruv filtrlari

Internet doʻkonda filtr: "narxi 100 dan kam, rangi qora". Foydalanuvchi oʻlchamni tanlamagan — demak oʻlcham boʻyicha filtrlash kerak emas. Bu Sue'ning eslanmagan narsalari bilan bir xil. NestJS kabi backend'larda shu yerda klassik xato bor:

```typescript
if (query.minPrice) where.price = MoreThanOrEqual(query.minPrice);
```

Foydalanuvchi `minPrice=0` yuborsa, `0` "yolgʻon" hisoblanadi va filtr jim tashlab yuboriladi. Toʻgʻrisi — "berilganmi?" deb tekshirish: `query.minPrice !== undefined`. Bu ham "nomaʼlum ≠ nol" qoidasi.

### 2. Strategy pattern

Qidiruv bir xil, qoida almashinadi — bu dizayn naqshlaridan biri, **Strategy pattern**ning aynan oʻzi. NestJS'da autentifikatsiya shunday ishlaydi: Passport kutubxonasi umumiy oqimni boshqaradi, "foydalanuvchini qanday tekshirish" esa almashtiriladigan strategiya (JWT, API kalit, OAuth). 16-kunda strategiya bitta funksiya, katta tizimda esa alohida sinf. Gʻoya bir xil.

### 3. Datchik ogohlantirish qoidalari

Suv monitoringida har bir koʻrsatkich uchun oʻz qoidasi bor. Suv sathi chegaradan **yuqori** boʻlsa — xavf. Batareya kuchlanishi **past** boʻlsa — ogohlantirish. Qolganlari aniq qiymat bilan solishtiriladi. Bu `ranged` funksiyasining aynan oʻzi. Bunday qoidalarni kod ichiga `if` qilib yozish oʻrniga jadvalda saqlash mumkin: "koʻrsatkich → taqqoslash turi → chegara". Shunda yangi qoida qoʻshish kodni oʻzgartirishni talab qilmaydi.

---

## Xulosa

- **Nomaʼlum qiymat nol emas.** Maʼlumot yoʻq boʻlsa, uni tekshirmang, "0" deb ham olmang.
- **Qidiruvni bir marta yozing, qoidani almashtiring.** Funksiyani argument qilib uzatish ikkinchi siklni yozishdan saqlaydi.
- **Birinchi mos kelmaganda toʻxtang.** `all(...)` va qisqa tutashuv koʻp ishni tejaydi.
- **Yoʻq kalitga til qanday javob berishini biling.** Go'ning jim 0 qiymati Python'ning shovqinli xatosidan xavfliroq.

---

**Sizga savol:** API'ingizda `if (value)` bilan tekshiriladigan, lekin `0` yoki boʻsh satr ham haqiqiy qiymat boʻlishi mumkin boʻlgan parametr bormi?

*Keyingi maqola — 17-kun: idishlarni toʻldirish, "olamizmi yoki yoʻq" rekursiyasi va ryukzak masalasi.*
