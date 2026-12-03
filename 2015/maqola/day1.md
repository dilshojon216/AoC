---
title: "Qavslar, qavatlar va «qachon?» degan savol"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 1
date: 2026-12-03
tags: [advent-of-code, algoritmlar, prefix-sum, python, go, rust, java]
---

# Qavslar, qavatlar va «qachon?» degan savol

*Advent of Code 2015 · 1-kun: Not Quite Lisp*

[▶️ Animatsiya](https://dilshojon216.github.io/AoC/2015/day1.html) · [Masala sharti](https://adventofcode.com/2015/day/1) · [Kod](https://github.com/dilshojon216/AoC/tree/main/2015)

---

## Seriya haqida bir necha soʻz

Har yili 1-dekabrdan 25-dekabrgacha dunyo boʻylab yuz minglab dasturchi bir xil ishni qiladi: ertalab bitta masala ochadi va uni yechadi. Bu — **Advent of Code**. Uni dasturchi Eric Wastl 2015-yilda boshlagan. Har kuni ikki qismli masala chiqadi. Birinchi qism isinish, ikkinchisi esa odatda masalani butunlay boshqa tomonga burib yuboradi.

Men 2015-yilning 25 kunini toʻrt tilda yechdim: Python, Go, Rust va Java. Har bir kun uchun animatsiya ham bor. Bu seriyada har bir masalani alohida maqolada tushuntiraman:

- masala aslida nima soʻrayapti;
- qanday yechiladi va nega aynan shunday;
- toʻrt til bir xil gʻoyani qanday turlicha yozadi;
- bu gʻoya hayotda qayerda ishlaydi.

Oxirgi boʻlim men uchun eng muhimi. AoC masalalari Rojdestvo haqidagi ertakka oʻralgan. Lekin ichida har doim real dasturlashda uchraydigan bitta fikr yotadi.

Birinchi kundan boshlaymiz.

---

## Masala: Santa liftda adashdi

Santa katta bir binoda kerakli qavatni qidiryapti. Unga koʻrsatma berishgan, lekin raqamlar bilan emas, qavslar bilan:

- `(` — bir qavat yuqoriga chiq;
- `)` — bir qavat pastga tush.

Santa 0-qavatdan boshlaydi. Bino cheksiz baland va cheksiz chuqur, yaʼni manfiy qavatlar ham bor. Koʻrsatma esa bir necha ming belgidan iborat uzun satr.

Kichik misollar:

| Koʻrsatma | Natija |
|---|---|
| `(())` | 0-qavat |
| `)))` | −3-qavat |
| `((()` | 2-qavat |

**1-qism:** koʻrsatma oxirida Santa nechanchi qavatda boʻladi?

**2-qism:** Santa yertoʻlaga (−1-qavatga) **birinchi marta** qaysi belgida tushadi? Pozitsiya 1 dan sanaladi.

---

## Oddiy tilda

Liftda turibsiz va kimdir sizga qogʻozga yozilgan uzun koʻrsatma bergan: "yuqoriga, yuqoriga, pastga, yuqoriga…". Ikki xil savol berish mumkin.

Birinchisi: **oxirida qaysi qavatda boʻlaman?** Buning uchun koʻrsatmani yurib chiqish shart emas. "Yuqoriga" soʻzlarini sanang, "pastga" soʻzlarini sanang va ayiring. Tartib ahamiyatsiz.

Ikkinchisi: **qachon birinchi marta yertoʻlaga tushaman?** Endi tartib muhim. Koʻrsatmani boshidan bittalab bajarib, har qadamda qavatni kuzatib borish kerak.

Masalaning butun mohiyati shu ikki savol orasidagi farqda.

---

## 1-qism: tartib muhim emas

Birinchi xayolga keladigan yechim — satrni belgima-belgi yurib, qavatni oshirib-kamaytirib borish. U toʻgʻri ishlaydi. Lekin bir daqiqa oʻylab koʻraylik: natija belgilarning **tartibiga** bogʻliqmi?

Yoʻq. `(()` ham, `)((` ham 1-qavatda tugaydi. Har bir `(` natijaga +1, har bir `)` esa −1 qoʻshadi. Yigʻindi tartibga qaramaydi. Demak javob shunchaki ikkita sonning ayirmasi:

```python
def part1(text: str) -> int:
    return text.count("(") - text.count(")")
```

Bitta qator. Sikl ham, oʻzgaruvchi ham yoʻq.

Bu yerdagi saboq kodning oʻzidan muhimroq: **savol natijaning tartibga bogʻliq yoki bogʻliq emasligini soʻrashdan boshlanadi.** Bogʻliq boʻlmasa, masala sanashga aylanadi. Sanash esa hamisha oddiy va tez.

---

## 2-qism: savol «qancha?» dan «qachon?» ga aylanadi

Ikkinchi qism birinchisiga juda oʻxshaydi. Lekin endi bitta soʻz hamma narsani oʻzgartiradi: **birinchi marta**.

`count()` bu yerda yordam bermaydi. U faqat oxirgi natijani biladi, yoʻlni esa bilmaydi. Endi bizga har bir qadamdagi qavat kerak. Bu yoʻl dasturchilar tilida **prefix sum** (oʻsib boruvchi yigʻindi) deyiladi: har bir pozitsiyada shu joygacha boʻlgan barcha qadamlar yigʻindisi.

```python
def part2(text: str) -> int:
    floor = 0
    for i, ch in enumerate(text, start=1):
        floor += 1 if ch == "(" else -1
        if floor == -1:
            return i  # topildi, qolganini oʻqishning keragi yoʻq
    return -1
```

Ikkita mayda, lekin muhim tafsilot bor.

**Erta chiqish.** Javob topilishi bilan funksiya `return` qiladi. Satrda 7 000 ta belgi boʻlsa-yu, javob 1 700-belgida chiqsa, qolgan 5 300 tasi oʻqilmaydi.

**Indeks 1 dan.** Masala pozitsiyani 1 dan sanaydi, dasturlash tillari esa 0 dan. `enumerate(text, start=1)` shu farqni bir joyda hal qiladi. Bunday xato «off-by-one» (bittaga adashish) deyiladi. U dasturlashdagi eng koʻp uchraydigan xatolardan biri, shuning uchun uni bir joyda, aniq yozib qoʻygan maʼqul.

Animatsiyada qavat grafigi chiziladi. Chiziq −1 darajasini birinchi kesib oʻtgan nuqta 2-qismning javobi, chiziqning oxiri esa 1-qismniki. Ikkala javob bitta rasmda koʻrinadi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Gʻoya bir xil, lekin har bir til uni oʻzicha yozadi.

**Go** Python'ga juda yaqin. `strings.Count` 1-qismni bir qatorda yechadi, 2-qism esa oddiy `for ... range` sikli.

**Rust**da ikkala qism bitta kichik funksiyadan foydalanadi:

```rust
fn step(c: char) -> i32 {
    match c {
        '(' => 1,
        ')' => -1,
        _ => 0,
    }
}

pub fn part1(input: &str) -> i32 {
    input.chars().map(step).sum()
}
```

`match` bu yerda kutilmagan belgilarni ham (masalan, satr oxiridagi yangi qator belgisini) jimgina 0 deb hisoblaydi. Python'dagi 2-qism esa `(` dan boshqa har qanday belgini pastga qadam deb oladi. U faqat input oldindan `strip()` qilingani uchun toʻgʻri ishlaydi. Bu himoya kodning oʻzida emas, uni chaqiradigan joyda turibdi.

**Java** — men 2015-yilni eng birinchi yechgan til. Va eng koʻp xato ham shu yerda boʻlgan. Asl kod `line.split("")` bilan satrni minglab alohida `String` obyektlarga boʻladi, keyin ularni `Objects.equals` bilan solishtiradi. Javob toʻgʻri chiqadi, lekin bu belgilarni oʻqishning eng qimmat usuli. Toʻgʻrisi — `line.charAt(i)` yoki `line.chars()`. Kichik inputda farq sezilmaydi. Lekin odat katta inputda ham oʻzgarmaydi, shuning uchun uni boshidan toʻgʻri shakllantirgan maʼqul.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Kod muharriri qavslarni qanday tekshiradi

VS Code'da qavs ochsangiz, muharrir uning juftini rang bilan belgilaydi. Juft topilmasa, qizil chiziq tortadi. Bunda 1-kundagi gʻoya ishlaydi, lekin bitta muhim farq bor.

Bizning masalada qavsning faqat bitta turi bor. Shuning uchun bitta hisoblagich yetadi. Haqiqiy kodda esa `()`, `[]`, `{}` aralash keladi. Mana bu satrni koʻring:

```
( [ ) ]
```

Har bir tur uchun alohida hisoblagich «hammasi joyida» deydi: bitta `(`, bitta `)`, bitta `[`, bitta `]`. Lekin bu kod notoʻgʻri — qavslar bir-birini kesib oʻtyapti. Buni topish uchun hisoblagich emas, **stek** kerak: ochilgan qavs stekka qoʻyiladi, yopilganda esa stek tepasidagi qavs bilan solishtiriladi.

Xullas, qoida shunday: **bitta tur — hisoblagich, bir nechta tur — stek.** Kompilyatorlar, JSON parserlar va HTML validatorlar ikkinchi usulda ishlaydi.

### 2. Bank hisobi qachon minusga tushdi

Hisobingizdagi har bir amal — kirim (+) yoki chiqim (−). Oy oxiridagi qoldiq 1-qism: barcha amallar yigʻindisi, tartib muhim emas. «Hisob birinchi marta qachon minusga tushdi?» degan savol esa aynan 2-qism. Bank overdraft (hisobdan ortiqcha yechish) uchun jarimani shu lahzadan hisoblaydi. Kod esa deyarli bir xil:

```python
balance = 0
for t in transactions:
    balance += t.amount
    if balance < 0:
        return t.time
```

### 3. Suv omborida xavfli daraja

Bu misol menga eng yaqin, chunki ishda aynan shunday tizimlar bilan shugʻullanaman. Suv omboridagi sensor har 15 daqiqada suv sathini yuboradi. Dispetcherga «sath kritik chegaradan birinchi marta qachon pastga tushdi» degan signal kerak. Bu ham 2-qismning oʻzi: ketma-ket oʻqish, holatni saqlash, chegarani birinchi kesib oʻtganda toʻxtash.

Lekin real hayotda bir nozik joy bor. Sensor shovqinli boʻladi va sath chegara atrofida tebranadi: 4.98, 5.01, 4.99, 5.02... Agar har bir kesib oʻtishda signal yuborsak, dispetcherning telefoni bir soatda 40 marta jiringlaydi. Shuning uchun ikkita chegara qoʻyiladi. Masalan, signal 5.0 m dan pastda yoqiladi, lekin faqat 5.3 m dan yuqorida oʻchadi. Bu **gisterezis** deyiladi. AoC'dagi qavslar shovqinsiz, real sensorlar esa shovqinli — farq faqat shunda.

---

## Xulosa

1-kun oddiy koʻrinadi va haqiqatan oddiy. Lekin undan uchta foydali gap qoladi:

- **Avval soʻrang: tartib muhimmi?** Muhim boʻlmasa, sanash kifoya. Muhim boʻlsa, qadamma-qadam yurish kerak.
- **Javob topilgach, toʻxtang.** Kitobni oxirigacha oʻqish shart emas, kerakli sahifa topilsa, yopiladi.
- **Bitta hisoblagich hamma narsaga yetmaydi.** Qavslar turi bir nechta boʻlsa, stek kerak. Real hayotda ham sodda usul qachon yetishini, qachon yetmasligini bilish kerak.

Bu savollar keyingi 24 kunda ham koʻp marta qaytadi.

---

**Sizga savol:** `( [ ) ]` kabi notoʻgʻri satrni stek bilan topadigan funksiyani oʻzingiz yozib koʻring. Qaysi tilda yozsangiz ham, uning eng qiyin joyi qayerda ekan?

*Keyingi maqola — 2-kun: sovgʻa qutilari uchun qancha qogʻoz va lenta kerak.*
