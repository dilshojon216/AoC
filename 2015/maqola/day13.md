---
title: "Davra stoli: kim kim bilan yonma-yon oʻtiradi?"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 13
date: 2026-12-13
tags: [advent-of-code, algoritmlar, permutatsiya, brute-force, simmetriya, python, go, rust, java]
---

# Davra stoli: kim kim bilan yonma-yon oʻtiradi?

*Advent of Code 2015 · 13-kun: Knights of the Dinner Table*

## Masala: bayram dasturxoni

Bayram kechasi hamma bitta **davra stoliga** oʻtiradi. Har bir mehmon har bir boshqa mehmon haqida bitta son aytgan: uning yonida oʻtirsa, kayfiyati qancha koʻtariladi yoki tushadi. Bu sonlar **baxt ballari** deyiladi.

Muhim nozik joy: baho bir tomonlama. Alice Bob'ning yonida +54 ball oladi, Bob esa Alice'ning yonida +83. Ikki kishi yonma-yon oʻtirsa, ikkala son ham umumiy hisobga qoʻshiladi. Shuning uchun har bir juftlikning haqiqiy qiymati — ikki yoʻnalish yigʻindisi.

Masaladagi kichik misolda toʻrt mehmon bor. Juftliklar qiymati:

| Juftlik | Bir tomondan | Ikkinchi tomondan | Jami |
|---|--:|--:|--:|
| Alice – Bob | +54 | +83 | **137** |
| Alice – Carol | −79 | −62 | −141 |
| Alice – David | −2 | +46 | 44 |
| Bob – Carol | −7 | +60 | 53 |
| Bob – David | −63 | −7 | −70 |
| Carol – David | +55 | +41 | 96 |

Eng yaxshi tartib: Alice, Bob, Carol, David va yana Alice'ga qaytamiz. Jami 137 + 53 + 96 + 44 = **330**.

**1-qism:** eng koʻp umumiy baxt beradigan tartibni toping.

**2-qism:** siz ham stolga oʻtirasiz. Siz hammaga befarqsiz, hamma ham sizga befarq: barcha baholar 0. Endi eng yaxshi tartib qanday?

---

## Oddiy tilda

Toʻyda stollarni joylashtirayotganingizni tasavvur qiling. Qaysi qarindoshlar yonma-yon oʻtirsa xursand, qaysilari esa birga oʻtirmagani maʼqul — buni bilasiz. Vazifa: hamma uchun eng yaxshi tartibni topish.

Davra stolining bitta xususiyati bor. Hammani bir joy oʻngga surib qoʻysangiz, hech narsa oʻzgarmaydi: har kimning qoʻshnilari oʻsha-oʻsha. Demak, bitta odamni, masalan, toʻy egasini, oldindan bir joyga oʻtqazib qoʻyish mumkin. Qolganlarni esa uning atrofida joylashtiramiz. Bu bitta qaror ishni bir necha barobar kamaytiradi.

---

## 1-qism: barcha tartiblarni sinash

Mehmonlar kam (masalada sakkiz kishi), shuning uchun barcha tartiblarni sinab chiqsa boʻladi. Bunday yondashuv **brute force** — "kuch bilan" yoki "toʻliq qidiruv" deyiladi.

Avval baholarni lugʻatga yigʻamiz. Kalit — `(kim, kimning yonida)` juftligi:

```python
LINE = re.compile(r"(\w+) would (gain|lose) (\d+) happiness units by sitting next to (\w+)\.")

def parse(text):
    happy = {}
    for line in text.splitlines():
        m = LINE.match(line.strip())
        if not m:
            continue
        a, sign, n, b = m.groups()
        happy[(a, b)] = int(n) if sign == "gain" else -int(n)
    return happy
```

Keyin birinchi mehmonni joyida qoldirib, qolganlarini aylantiramiz:

```python
from itertools import permutations

def best(happy, guests):
    first, rest = guests[0], guests[1:]
    top = None
    for perm in permutations(rest):
        seats = (first,) + perm
        score = 0
        for i, a in enumerate(seats):
            b = seats[(i + 1) % len(seats)]       # oʻng qoʻshni (davra)
            score += happy.get((a, b), 0) + happy.get((b, a), 0)
        top = score if top is None else max(top, score)
    return top
```

`permutations(rest)` — **permutatsiya**, yaʼni roʻyxatdagi elementlarning barcha mumkin boʻlgan tartiblari. `(i + 1) % len(seats)` esa oxirgi oʻrindan keyin yana birinchisiga qaytaradi: davra yopiladi.

### Bitta stulni mahkamlash qancha tejaydi?

`n` kishini qatorga `n!` usulda joylashtirish mumkin (`n! = 1 · 2 · … · n`). Davrada esa birinchi odam joyida qolsa, `(n − 1)!` tartib qoladi:

| Mehmonlar | Hammasi (`n!`) | Bittasi mahkam (`(n−1)!`) |
|--:|--:|--:|
| 4 (misol) | 24 | 6 |
| 8 (1-qism) | 40 320 | 5 040 |
| 9 (2-qism) | 362 880 | 40 320 |

Yana bitta simmetriya qolgan: **koʻzgu**. Misoldagi 6 tartibni sanab chiqsak, natijalar juft-juft takrorlanadi: 330 ikki marta, 22 ikki marta, −114 ikki marta. Soat yoʻnalishida va teskarisiga oʻtirish bir xil qoʻshnilarni beradi. Bu ishni yana ikki barobar kamaytirishi mumkin edi, lekin repodagi kod bunga bormaydi: 5 040 ta tartib baribir bir zumda hisoblanadi.

---

## 2-qism: oʻzingizni qoʻshish

Bu qism deyarli bepul. Lugʻatga yangi yozuv qoʻshish ham shart emas. `happy.get((a, b), 0)` topilmagan kalit uchun 0 qaytaradi, shuning uchun "Me" bilan har qanday juftlik avtomatik ravishda 0:

```python
def part2(text):
    happy = parse(text)
    guests = sorted({a for a, _ in happy}) + ["Me"]
    return best(happy, guests)
```

Javob odatda kamayadi. Misolda 330 dan 286 ga tushadi. Sababi oddiy: siz qaysidir ikki kishining orasiga oʻtirasiz va ularning yaxshi juftligini buzasiz. Eng arzon buziladigan juftlik — eng kichik qiymatlisi (44), va 330 − 44 = 286.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Python** tayyor `itertools.permutations` dan foydalanadi. **Go** va **Rust** esa permutatsiyani oʻzi yasaydi: oʻrinlarni joyida almashtiradi (`swap`), chuqurroq tushadi va qaytishda almashtirishni bekor qiladi. Bu **backtracking** — "orqaga qaytish" usuli. Ikkalasi ham `permute(1)` / `best(..., 1)` dan boshlaydi, yaʼni 0-oʻrin mahkam.

Kalitlar ham tuzilmali: Python'da `(a, b)` tuple, Go'da `[2]string`, Rust'da `(String, String)`. Go'da yoʻq kalit avtomatik 0 qaytaradi, Rust'da buni `unwrap_or(&0)` bajaradi. Rust qatorni regex'siz oʻqiydi: soʻzlarga boʻladi va 0-, 2-, 3-, 10-soʻzlarni oladi.

**Java** versiyasining zaif joyi — xotira. U barcha `n!` tartibni oldin `List<List<String>>` roʻyxatiga yigʻadi, keyin hisoblaydi. 2-qismda bu 362 880 ta alohida roʻyxat. Birinchi mehmon ham mahkamlanmagan, shuning uchun ish 9 barobar koʻp. Repodagi oʻlchovda bu kun Java'da 440 ms, Go'da 25 ms oladi. Java baholarni ham `name + " -> " + neighbour` satr kalit bilan saqlaydi. Avval bu kalit `put` va `getOrDefault` da har xil yasalgan, natijada barcha qidiruvlar jim 0 qaytargan edi. Hozir tuzatilgan, lekin tuple kalitda bunday xato tugʻilmaydi.

Qiziq tafsilot: bu kunda Rust (50 ms) Go'dan sekinroq. Rust'ning `score` funksiyasi har bir qidiruvda ikkala ismni `clone()` qiladi, yaʼni har safar yangi satr yaratadi. Sekinlikning asosiy sababi shu boʻlsa kerak.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Toʻy va tadbirlarda stol rejasi

Mehmonlar roʻyxati, "kim kim bilan chiqishadi" jadvali va davra stollari — bu 13-kunning aynan oʻzi. Bitta stol uchun 8–10 kishini toʻliq qidiruv bilan joylashtirish mumkin. Lekin 200 mehmonni 20 stolga boʻlish butunlay boshqa oʻlchamdagi masala. U yerda toʻliq qidiruv ishlamaydi, taxminiy usullar kerak boʻladi.

### 2. Bazaga qaytadigan marshrut

Suv monitoringi stansiyalarini aylanib, ofisga qaytadigan texnikning yoʻli ham davra. Bu **kommivoyajer masalasi**ning bir koʻrinishi. Boshlanish nuqtasi — ofis — har doim mahkam, xuddi davra stolidagi birinchi mehmon kabi. Stansiyalar 8–10 ta boʻlsa, barcha marshrutlarni sinash bir soniyadan kam vaqt oladi.

### 3. Simmetriyani oldindan yoʻqotish

Ikki qurilma orasidagi aloqa sifatini Redis'da saqlayapsiz deylik. `link:A:B` va `link:B:A` aslida bitta narsa boʻlsa, ismlarni tartiblab, bitta kalitga keltirish kerak. Aks holda bir xil maʼlumot ikki joyda yashaydi va biri eskirib qoladi. 13-kundagi saboq ham shu: bir xil holatlarni oldindan birlashtirsangiz, ish ham, xato ham kamayadi.

---

## Xulosa

- **Mehmonlar kam boʻlsa, hammasini sinab koʻring.** 8 kishi uchun 5 040 ta tartib — bir zumlik ish.
- **Davrada bitta joyni mahkamlang.** Aylantirish natijani oʻzgartirmaydi, shuning uchun `n!` oʻrniga `(n − 1)!` yetadi.
- **Bir tomonlama bahoni juftlik bahosiga aylantiring.** Yonma-yon oʻtirganda ikkala yoʻnalish ham hisobga kiradi.
- **Kalitni satr bilan emas, tuzilma bilan yasang.** Tuple yoki massiv kalitda formatlar mos kelmay qolish xatosi boʻlmaydi.

---

**Sizga savol:** kodingizda bir xil narsani ikki xil kalit yoki ikki xil tartibda saqlaydigan joy bormi?

*Keyingi maqola — 14-kun: bugʻular poygasi, formula va simulyatsiya, datchik batareyasi.*
