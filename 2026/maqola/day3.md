---
title: "Toʻrtta daraxt, bitta kvadrat: toʻrttasini emas, ikkitasini tanlang"
seriya: "Advent of Code 2026 — har kuni bitta masala"
kun: 3
date: 2026-12-12
tags: [advent-of-code, algoritmlar, geometriya, vektor, hash-set, python, go, rust, java, javascript]
---

# Toʻrtta daraxt, bitta kvadrat: toʻrttasini emas, ikkitasini tanlang

*Advent of Code 2026 · 3-kun: Foggy Forest*

## Masala: tabiiy oʻrmonmi yoki ekilgan?

Poyezd tuman bosgan katta oʻrmonda toʻxtadi. Elflarga bu yerdan eng sifatli "yomgʻir hidi" kerak, u esa faqat tabiiy oʻrmonda boʻladi. Muammo shundaki, oʻrmonning bu qismi tabiiymi yoki odamlar ekkanmi, hech kim eslay olmaydi.

Sunʼiy oʻrmonlarda daraxtlar bir tekis masofada ekiladi. Yillar oʻtsa ham, bu tartibning izi qoladi: baʼzi toʻrtta daraxt aniq kvadratning burchaklarida turadi.

Xarita — toʻr. `#` — daraxt, `.` — yer.

**1-qism:** toʻrga **parallel** kvadratlar nechta? Bunday kvadratning tomonlari gorizontal va vertikal boʻladi, toʻrtala burchagida daraxt turadi.

**2-qism:** endi kvadrat **istalgan burchakka** burilgan boʻlishi mumkin. Jami nechta?

```
#.#.#
.....
#.#.#
.....
#.#.#
```

Bu xaritada 1-qism uchun 5 ta kvadrat bor: toʻrtta kichik va bitta katta. 2-qismda yana bittasi qoʻshiladi. Bu romb: yuqori oʻrta, oʻng oʻrta, pastki oʻrta va chap oʻrta daraxtlar. Jami 6 ta.

---

## Oddiy tilda

Stol ustida bitta gugurt choʻpi yotibdi. Uni kvadratning bir tomoni deb hisoblasangiz, qolgan uch tomon qayerda turishini darhol bilasiz. Choʻpni 90 gradusga burib yoniga qoʻyasiz, keyin yana bir marta. Kvadrat **bitta tomoni bilan toʻliq aniqlanadi.**

Masalaning butun hiylasi shu fikrda. Toʻrtta daraxtni tanlab, ular kvadrat hosil qiladimi deb tekshirish shart emas. Ikkita daraxtni tanlash yetadi, qolgan ikkitasi qayerda boʻlishi kerakligini hisoblab topamiz. Keyin faqat qaraymiz: oʻsha joylarda daraxt bormi?

Farq juda katta. Animatsiyadagi demo xaritada 1 121 ta daraxt bor. Ulardan toʻrttasini tanlash usullari **65 milliarddan** ortiq. Tartibli juftliklar esa atigi 1,25 million. Bu taxminan 50 ming barobar kam ish degani.

---

## 1-qism: yuqori tomondan boshlang

Toʻrga parallel kvadratning yuqori tomoni bitta qatorda yotadi. Shuning uchun har bir qatordagi daraxtlardan juftlik tanlaymiz. Ular orasidagi masofa `d` boʻlsa, kvadratning pastki tomoni aynan `d` qator pastda turishi kerak:

```python
from itertools import combinations

def count_squares(grid):
    count = 0
    for r, row in enumerate(grid):
        trees = [c for c, ch in enumerate(row) if ch == "#"]
        for a, b in combinations(trees, 2):      # yuqori tomon: a < b
            below = r + b - a                    # pastki tomon shu qatorda
            if below < len(grid) and grid[below][a] == "#" and grid[below][b] == "#":
                count += 1
    return count
```

Har bir kvadratning faqat bitta yuqori tomoni bor, shuning uchun hech narsa ikki marta sanalmaydi.

---

## 2-qism: vektorni 90 gradusga burish

Endi kvadrat qiya boʻlishi mumkin. Lekin gʻoya oʻsha: ikkita daraxt `p` va `q` ni olamiz va ularni kvadratning bir tomoni deb hisoblaymiz.

`p` dan `q` ga yoʻnalish vektori — `(dr, dc)`: necha qator pastga, necha ustun oʻngga. Uni 90 gradusga burish uchun trigonometriya ham, ildiz ham kerak emas, faqat ikki sonni almashtirib, bittasining ishorasini oʻzgartirish yetadi:

```
(dr, dc)  →  (dc, −dr)
```

Masalan, "1 qator pastga, 2 ustun oʻngga" vektori burilgandan keyin "2 qator pastga, 1 ustun chapga" boʻladi. Hammasi butun sonlarda, yaʼni hech qanday yaxlitlash xatosi yoʻq.

```python
def count_rotated_squares(grid):
    trees = {(r, c) for r, row in enumerate(grid) for c, ch in enumerate(row) if ch == "#"}
    found = 0
    for pr, pc in trees:
        for qr, qc in trees:
            dr, dc = qr - pr, qc - pc
            if (dr or dc) and (qr + dc, qc - dr) in trees and (pr + dc, pc - dr) in trees:
                found += 1
    return found // 4          # har kvadrat 4 ta tomoni orqali 4 marta topiladi
```

### Nega oxirida 4 ga boʻlinadi?

Kvadratning toʻrtta tomoni bor va ularning har biri navbat bilan `(p, q)` juftligi boʻlib chiqadi. Demak har bir kvadrat roppa-rosa 4 marta topiladi. Bu xatoni koʻpchilik qiladi: javob toʻrt barobar katta chiqadi va kod "ishlayotgandek" koʻrinadi. 1-qismda bunday muammo yoʻq edi, chunki u yerda faqat yuqori tomon olinardi.

<!-- animatsiya -->

---

## Beshta til va Rust'ning kutilmagan sekinligi

| Til | Vaqt |
|---|--:|
| Go | 12 ms |
| Rust | 71 ms |
| Java | 74 ms |
| JavaScript | 159 ms |
| Python | 223 ms |

Odatda Rust va Go bir-biriga yaqin turadi. Bu yerda esa Rust olti barobar sekinroq. Sabab algoritmda emas, "bu katakda daraxt bormi?" degan savolga javob berish usulida. Bu savol millionlab marta beriladi.

- **Go, Java va JavaScript** xaritaning oʻzidan indeks bilan oʻqiydi: `grid[r][c] == '#'`. Bu xotiradan bitta qiymatni olish, xolos. Java'ning 74 ms idan 50–60 ms i esa JVM ning ishga tushishiga ketadi, hisobning oʻziga emas.
- **Rust va Python** daraxtlarni toʻplamda (`HashSet` / `set`) saqlaydi. Har bir soʻrovda koordinata avval hash qilinadi.

Rust'ning standart `HashMap` va `HashSet` lari ataylab **ehtiyotkor** hash funksiyasidan foydalanadi. Uning vazifasi — maxsus tanlangan kalitlar bilan jadvalni sekinlashtirmoqchi boʻlgan hujumlarga chidash. Buning narxi tezlik. Bu farqning katta qismini tushuntiradi, ehtimol. Rust'da xaritadan toʻgʻridan-toʻgʻri oʻqish yoki tezroq hash ishlatish (masalan, `rustc-hash` kutubxonasi) Go darajasiga yaqinlashtirishi kerak.

Saboq 2015-yil 4-kundagi bilan bir xil: **«bu til sekin» deyishdan oldin ichki sikldagi bitta qatorga qarang.**

Chegaradan chiqish masalasi ham ikki yoʻl bilan hal qilinadi. Toʻplamda ishlaydigan tillarda xaritadan tashqaridagi koordinata shunchaki toʻplamda yoʻq, yaʼni "daraxt emas". Indeks bilan oʻqiydigan tillarda esa avval chegarani tekshirish kerak, aks holda dastur massivdan tashqariga chiqib ketadi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Kutilganidan koʻp tartib — odam izi

Masala shunchaki geometriya emas, unda statistik savol ham bor. Agar daraxtlar tasodifiy oʻsgan boʻlsa, qancha kvadrat chiqishi kerak edi?

Animatsiyadagi demo xaritada daraxtlar maydonning 7,8 foizini egallaydi. Toʻrtta tasodifiy nuqtaning hammasi daraxt boʻlish ehtimoli juda kichik, shuning uchun tasodifiy oʻrmonda taxminan **21 ta** parallel kvadrat kutiladi. Haqiqatda esa **95 ta**. Kutilgan va kuzatilgan qiymat orasidagi bunday farq — "bu yerda kimdir ishlagan" degan belgi.

Dron yoki sunʼiy yoʻldosh suratlarida bogʻ va plantatsiyalar aynan shu tarzda ajratiladi. Mevali bogʻda daraxtlar qator-qator, teng masofada turadi. Tabiiy oʻrmonda esa tartibsiz. Bu gʻoya anomaliya qidirishning asosi ham: avval "normal holatda nima kutiladi" deb hisoblaysiz, keyin undan kuchli farq qiladigan joyni qidirasiz.

### 2. QR kod oʻzini qanday topadi

Telefon kamerasi QR kodni qiya, burilgan yoki teskari holatda ham oʻqiydi. Buning uchun QR kodning uchta burchagida katta kvadrat belgilar bor. Dastur avval ularni topadi, keyin ular orasidagi vektorlarga qarab kodning qanchaga burilganini aniqlaydi. 3-kundagi gʻoya bilan bir xil: bir nechta nuqtani topib, qolganini geometriya bilan hisoblash.

### 3. Oʻyinlar va robotlar: `(x, y) → (y, −x)`

Tetris figurasini burish, robot yoki dronni 90 gradusga aylantirish, kartadagi yoʻnalishni "oʻngga burilish" deb hisoblash — hammasida xuddi shu formula ishlaydi. Burchak aniq 90 gradus boʻlsa, sinus va kosinus kerak emas. Butun sonlar bilan ishlash tezroq va hech qachon yaxlitlash xatosi bermaydi.

---

## Xulosa

- **Hamma kombinatsiyani sinamang, faqat yetarlisini tanlang.** Kvadratni bitta tomoni belgilaydi, demak toʻrttasini emas, ikkitasini tanlash kifoya.
- **90 gradusli burilish — oddiy almashtirish.** `(dr, dc) → (dc, −dr)`, kasr ham, yaxlitlash ham yoʻq.
- **Bir narsani bir necha marta sanayotgan boʻlishingiz mumkin.** Har kvadrat toʻrt tomoni orqali toʻrt marta topiladi, shuning uchun javob 4 ga boʻlinadi.
- **Tezlik koʻpincha bitta qatorga bogʻliq.** Massivdan oʻqish va hash toʻplamdan qidirish orasidagi farq Rust'ni Go'dan olti barobar sekin qildi.

---

**Sizga savol:** maʼlumotlaringizda "kutilgan" holat qanday koʻrinadi? Undan farq qilgan holatni avtomatik sezadigan tekshiruv bormi?

*Keyingi maqola — 4-kun: oʻchib ketgan shtrix-kodlar, joker belgi va eng qisqa takrorlanuvchi naqsh.*
