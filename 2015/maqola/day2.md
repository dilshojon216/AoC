---
title: "Toʻgʻri koʻringan xato formula"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 2
date: 2026-12-04
tags: [advent-of-code, algoritmlar, geometriya, test, python, go, rust, java]
---

# Toʻgʻri koʻringan xato formula

*Advent of Code 2015 · 2-kun: I Was Told There Would Be No Math*

## Masala: elflarga qogʻoz va lenta kerak

Elflar sovgʻalarni oʻrashyapti. Har bir sovgʻa toʻgʻri burchakli quti, oʻlchamlari esa `2x3x4` shaklida berilgan: uzunlik, eni, balandligi. Roʻyxatda mingta quti bor.

**1-qism:** qancha oʻrov qogʻozi kerak? Har bir qutiga uning butun sirti va ozgina zaxira ketadi. Zaxira — qutining eng kichik tomonining yuzasi.

**2-qism:** qancha lenta kerak? Lenta qutini eng kichik perimetr boʻyicha aylanib oʻtadi. Ustiga bant qoʻyiladi, bantga esa qutining hajmiga teng uzunlikda lenta ketadi. Bu ertak mantigʻi, real hayotdagi qoida emas.

`2x3x4` qutisi uchun 1-qismda 58, 2-qismda 34 chiqishi kerak.

---

## Oddiy tilda

Uyda sovgʻa oʻrayotganingizni eslang. Qogʻozni qutining hamma tomonini yopadigan qilib kesasiz va chetlarini bukish uchun ozgina ortiqcha qoldirasiz. Lentani esa qutini eng ingichka joyidan aylantirib bogʻlaysiz, ustidan esa chiroyli bant qilasiz.

Masala shu ishni mingta quti uchun hisoblashni soʻraydi. Formulalar maktab geometriyasidan: yuza, perimetr, hajm. Qiyinchilik formulada emas. Asosiy xavf formulani **toʻgʻri deb oʻylab, tekshirmaslikda**. Bu maqolaning asosiy hikoyasi ham shu haqida.

---

## 1-qism: oltita emas, uchta tomon

Qutining oltita tomoni bor. Lekin ular juft-juft bir xil: yuqorisi va pasti, oldi va orqasi, ikki yoni. Demak faqat uchta yuzani hisoblash yetadi:

```python
def part1(text: str) -> int:
    total = 0
    for l, w, h in parse(text):
        sides = (l * w, w * h, h * l)
        total += 2 * sum(sides) + min(sides)
    return total
```

`2 * sum(sides)` — butun sirt, `min(sides)` — zaxira. Uchta tomon bitta kortejda turgani uchun ikkala ish ham shu kortejdan olinadi.

---

## 2-qism: eng kichik perimetrni qanday topish mumkin

Lentaga eng kichik ikkita oʻlcham kerak. Ularni topishning ikki yoʻli bor.

**Saralash.** Uchta sonni saralaymiz, birinchi ikkitasi eng kichiklari:

```python
a, b, _ = sorted((l, w, h))
ribbon = 2 * (a + b) + l * w * h
```

**Ayirish.** Go va Rust versiyalari boshqa hiyla ishlatadi:

```go
2*(l+w+h-max(l, w, h)) + l*w*h
```

Uchala oʻlchamning yigʻindisidan eng kattasi ayirilsa, qolgani ikki kichigining yigʻindisi boʻladi. Saralash ham, vaqtinchalik roʻyxat ham kerak emas. Uchta son uchun tezlikda farq sezilmaydi. Lekin bu fikr boshqa joylarda ham asqotadi: baʼzan keraklisini qidirishdan koʻra, keraksizini olib tashlash osonroq.

<!-- animatsiya -->

---

## Asl voqea: 742 fut lenta

Endi maqolaning asosiy qismiga oʻtamiz. 2-qismni birinchi marta Java'da yechganimda formula boshqacha edi:

```java
l*w*h + (l+w+h)   // notoʻgʻri
```

Bir qarashda mantiqli koʻrinadi: hajm va oʻlchamlar yigʻindisi. Dastur xato bermadi, ogohlantirish ham chiqmadi. Mingta qutiga son chiqardi, xolos. Natija toʻgʻri javobdan atigi 742 ga kam boʻlib chiqdi — 3,8 millionning 0,02 foizi.

Xatoni masala shartidagi birinchi misolning oʻzi koʻrsatardi. `2x3x4` uchun toʻgʻri javob 34. Eski formula esa 24 + 9 = 33 beradi. Bitta qutini qoʻlda hisoblab koʻrishning oʻzi yetarli edi.

Hozir Rust versiyasida shu misollar test boʻlib turibdi:

```rust
#[test]
fn examples() {
    assert_eq!(part2("2x3x4"), "34");
    assert_eq!(part2("1x1x10"), "14");
}
```

Qoida oddiy: **katta inputdan oldin kichik misolni ishga tushiring.** Masala shartida misol berilgan boʻlsa, u tayyor test demakdir.

---

## Toʻrt til, bitta gʻoya

Uchala zamonaviy versiya bir xil tuzilgan: avval **parse** (matnni songa aylantirish), keyin hisob. Python'da `parse()`, Go'da `day2Boxes()`, Rust'da esa `boxes()` iteratori bor. Ikkala qism ham shu bitta funksiyani chaqiradi.

Java versiyasi faylni ikki marta ochadi va parse kodini ikkala qismda takrorlaydi. Bu xavfli. Ertaga input formati oʻzgarsa, uni ikki joyda tuzatish kerak boʻladi, bittasi esa albatta esdan chiqadi.

Rust yana bir narsaga eʼtibor beradi: oʻlchamlar `u64` turida. Bu inputda yigʻindi `int` ga bemalol sigʻadi. Lekin hajmlar yigʻindisi tez oʻsadi, toshib ketish (overflow) esa Java'da hech qanday xato bermasdan notoʻgʻri son qaytaradi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Kuryer qutini oʻlchab narx qoʻyadi

Xalqaro kuryer xizmatlari posilkani faqat tarozida tortmaydi. Ular qutining **hajm vaznini** ham hisoblaydi: uzunlik × eni × balandlik (santimetrda) koʻpincha 5 000 yoki 6 000 ga boʻlinadi. Haqiqiy vazn bilan hajm vaznidan qaysi biri katta boʻlsa, toʻlov shunga qarab olinadi. Yengil, lekin katta quti ogʻir quti kabi narxlanadi. Masaladagi formulalar ham aynan shu oʻlchamlar bilan ishlaydi: yuza, perimetr, hajm.

### 2. Taʼmirda «zaxira»

Xonaga kafel yoki oboy olayotganda usta devor yuzasini hisoblaydi va ustiga 10 foizga yaqin zaxira qoʻshadi. Chunki kesishda material isrof boʻladi. 1-qismdagi `min(sides)` ham xuddi shu: aniq yuza va isrof uchun zaxira.

### 3. Hisobotdagi jim xato

Eng muhim saboq formulada emas, 742 sonida. Bunday xato dasturni yiqitmaydi. U shunchaki notoʻgʻri son chiqaradi va bu son ishonarli koʻrinadi. Ishda suv hisoblagichlari boʻyicha billing hisobotlari bilan ishlayman. U yerda bitta formula minglab qurilmaga qoʻllanadi. Bitta qurilmadagi kichik xato minglab qurilmaga koʻpayadi va hech kim uni sezmaydi, toki kimdir hisobni qoʻlda tekshirmaguncha. Himoya ham bir xil: qoʻlda hisoblangan bir nechta misol va ularni har gal tekshiradigan test.

---

## Xulosa

- **Takrorlanadigan narsani bir marta hisoblang.** Qutining oltita tomoni bor, lekin ular uch juft, demak uchta yuza yetadi.
- **Baʼzan keraksizini olib tashlash osonroq.** Ikki kichigini qidirish oʻrniga yigʻindidan eng kattasini ayiring.
- **Ishonarli koʻrinish — isbot emas.** Eski formula ham mantiqli koʻringan, lekin 742 fut lenta kam chiqardi. Bitta qutini qoʻlda hisoblab koʻrishning oʻzi xatoni koʻrsatardi.

---

**Sizga savol:** kodingizdagi qaysi formula hech qachon kichik, qoʻlda hisoblangan misolda tekshirilmagan?

*Keyingi maqola — 3-kun: Santa nechta uyga kirdi va nega bu yerda set kerak.*
