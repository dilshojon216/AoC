---
title: "Million chiroq va «noldan pastga tushmaydi» qoidasi"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 6
date: 2026-12-06
tags: [advent-of-code, algoritmlar, 2d-massiv, simulyatsiya, python, go, rust, java]
---

# Million chiroq va «noldan pastga tushmaydi» qoidasi

*Advent of Code 2015 · 6-kun: Probably a Fire Hazard*

## Masala: hovlida 1000×1000 chiroq

Qoʻshnilar bilan bayram bezagi musobaqasi boshlandi. Santa hovliga 1000 qator, har qatorida 1000 tadan, jami **bir million chiroq** oʻrnatdi. Boshida hammasi oʻchiq. Keyin 300 ga yaqin buyruq keladi:

```
turn on 0,0 through 999,999
toggle 0,0 through 999,0
turn off 499,499 through 500,500
```

Har bir buyruq toʻgʻri toʻrtburchakli maydonni oladi: ikki qarama-qarshi burchagi berilgan va chegaralari ham hisobga kiradi.

**1-qism:** `turn on` — yoq, `turn off` — oʻchir, `toggle` — holatini teskarisiga oʻzgartir. Oxirida nechta chiroq yoniq?

**2-qism:** maʼlum boʻlishicha, chiroqlarning yorugʻlik darajasi boshqariladi. Endi `turn on` yorugʻlikni 1 ga oshiradi, `turn off` 1 ga kamaytiradi, lekin **noldan pastga tushirmaydi**. `toggle` esa 2 ga oshiradi. Hamma chiroqlarning umumiy yorugʻligi qancha?

---

## Oddiy tilda

Excel jadvalini koʻz oldingizga keltiring. Unda ming qator va ming ustun bor, har bir katakda bitta son yozilgan. Har bir buyruq bitta toʻrtburchakni belgilab beradi: "B2 dan K9 gacha bir qoʻsh", "C5 dan F7 gacha bir ayir". Oxirida barcha kataklarni qoʻshib chiqamiz.

Masalaning hammasi shu. Qiyin algoritm yoʻq, faqat ish hajmi katta: bir million katak va har buyruqda yuz minglab katak oʻzgaradi. Shuning uchun bu kunning saboqlari "nimani qilish" haqida emas, "qanday qilib tejamli qilish" haqida.

---

## Bir million katak bitta qatorda

Toʻrni roʻyxatlar ichidagi roʻyxat (`grid[x][y]`) qilib saqlash mumkin. Lekin bundan ham soddaroq va tezroq yoʻl bor: hamma katakni **bitta uzun qatorda** saqlash. Katakning oʻrni esa formula bilan topiladi:

```
indeks = x × 1000 + y
```

Kinoteatrni eslang. Har bir oʻrindiqqa "qator va joy" emas, bitta tartib raqami bersangiz ham boʻladi: 12-qatorning 7-oʻrni = 12 × 20 + 7. Kompyuter uchun bitta tekis qatorni oʻqish oson, chunki maʼlumot xotirada ketma-ket joylashgan.

```python
SIZE = 1000

def part1(text: str) -> int:
    grid = bytearray(SIZE * SIZE)          # million bayt, hammasi 0
    for cmd, x1, y1, x2, y2 in parse(text):
        for x in range(x1, x2 + 1):
            row = x * SIZE
            for i in range(row + y1, row + y2 + 1):
                if cmd == "turn on":
                    grid[i] = 1
                elif cmd == "turn off":
                    grid[i] = 0
                else:                      # toggle
                    grid[i] ^= 1
    return sum(grid)
```

`^= 1` — 0 ni 1 ga, 1 ni 0 ga aylantiradigan qisqa hiyla.

---

## 2-qism: «noldan pastga tushmaydi»

Yorugʻlik manfiy boʻlolmaydi. Toʻrt til bu qoidani toʻrt xil yozadi:

| Til | Yozuv |
|---|---|
| Python | `max(0, v - 1)` |
| Go | `max(0, v-1)` |
| Rust | `v.saturating_sub(1)` |
| Java | `v == 0 ? 0 : v - 1` |

Rust'dagi `saturating_sub` alohida eʼtiborga loyiq. Rust'da `u32` turidagi 0 dan 1 ni oddiy ayirsangiz, debug rejimida dastur xato bilan toʻxtaydi. Til sizni "manfiy son boʻlishi mumkin emas, nima qilmoqchisiz?" deb ogohlantiradi. `saturating_sub` esa javob beradi: "chegaraga yetsang, oʻsha yerda toʻxta".

<!-- animatsiya -->

---

## Java'dagi yashirin xavf

Java yechimi 2-qismda ham `byte[]` massivini ishlatadi. Java'da `byte` ning eng katta qiymati **127**. Agar bitta chiroq 127 dan yorugʻroq boʻlsa, son jimgina manfiyga oʻtib ketadi va javob notoʻgʻri chiqadi. Hech qanday xato xabari ham chiqmaydi.

Bu safar omad keldi: Java'ning javobi boshqa uch til bilan bir xil chiqdi, demak mening inputimda birorta chiroq 127 ga yetmagan. Lekin boshqa odamning inputida buyruqlar boshqacha boʻlsa, xuddi shu kod xato javob beradi. Go, Rust va Python versiyalarida yorugʻlik uchun kattaroq tur (`int`, `u32`) ishlatilgan.

Bu 2-kundagi "742" xatosi bilan bir oilaga mansub: **dastur toʻxtamaydi, shunchaki notoʻgʻri son chiqaradi.**

---

## Tezlik: bir xil algoritm, 37 barobar farq

| Til | Vaqt |
|---|--:|
| Rust | 39 ms |
| Go | 93 ms |
| Java | 264 ms |
| Python | 1 453 ms |

Algoritm hamma tilda bir xil: millionlab oddiy, bir-biriga oʻxshash amallar. Bunday ishda oldindan mashina kodiga kompilyatsiya qilinadigan tillar har bir qatorni ishlash paytida talqin qiladigan Python'dan ancha oldinda boradi.

Python'ni tezlashtirmoqchi boʻlsangiz, siklni qoʻlda yozish oʻrniga **numpy** bilan butun toʻrtburchakni bitta amalda oʻzgartirish mumkin:

```python
grid[x1:x2+1, y1:y2+1] += 1
```

Bunda siklni Python emas, numpy'ning C tilida yozilgan ichki kodi bajaradi va hisob bir necha oʻn barobar tezlashadi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Rasmlar ham chiroqlar toʻri

Telefoningizdagi rasm aynan shunday toʻr: har bir piksel 0 dan 255 gacha yorqinlikka ega son. Rasm tahrirlovchida "yorqinlikni oshirish" har bir pikselga son qoʻshadi. Bunda 2-qismdagi qoidaning oʻzi ishlaydi, faqat ikki tomonlama: 0 dan past ham, 255 dan yuqori ham boʻlmaydi. Oq rangni yana "oqroq" qilib boʻlmaydi. Grafik protsessorlarda bunday "chegarada toʻxtash" amallari alohida buyruq sifatida mavjud.

### 2. Stadion ekranlari va LED panellar

Katta LED ekran ham minglab diodlardan iborat toʻr. Unga kelgan buyruqlar ham 6-kundagidek: "shu toʻrtburchakni yoq", "shu qismni oʻchir". Kontroller xotirada aynan bitta tekis massiv saqlaydi va `x × eni + y` formulasi bilan kerakli diodni topadi.

### 3. Sensor toʻri va issiqlik xaritasi

Dalaga yoki omborga sensorlar toʻr shaklida oʻrnatilgan boʻlsa, ularning koʻrsatkichlari ham ikki oʻlchamli massivga tushadi. "Shu maydondagi namlik oʻrtacha qancha?" degan savol 6-kundagi toʻrtburchakni aylanib chiqish bilan bir xil. Bunday soʻrovlar koʻp boʻlsa, kataklar oldindan yigʻib qoʻyiladi va har qanday toʻrtburchakning yigʻindisi bir lahzada olinadi.

---

## Xulosa

- **Masala oddiy, lekin hajmi katta.** Bunday paytda gʻoya emas, tejamkorlik muhim. Toʻrni bitta uzun qatorda saqlang.
- **Chegaralarni oldindan oʻylang.** Yorugʻlik noldan past tushmaydi, `byte` esa 127 dan oshmaydi. Ikkinchisi Java'da jimgina xato beradi.
- **Bir xil algoritm turli tillarda turlicha tezlikda ishlaydi.** Python sekin boʻlsa, siklni numpy'ga bering.

---

**Sizga savol:** kodingizda qaysi son oʻz turining chegarasiga yaqin turibdi? Masalan, `int16` dagi hisoblagich yoki `byte` dagi foiz.

*Keyingi maqola — 7-kun: simlar, mantiqiy elementlar va Excel formulalarni qanday hisoblaydi.*
