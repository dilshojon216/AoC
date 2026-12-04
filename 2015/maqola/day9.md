---
title: "Hamma yoʻllarni sinab koʻrish: Santa, kommivoyajer va kuryer"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 9
date: 2026-12-09
tags: [advent-of-code, algoritmlar, permutatsiya, tsp, brute-force, rekursiya, python, go, rust, java]
---

# Hamma yoʻllarni sinab koʻrish: Santa, kommivoyajer va kuryer

*Advent of Code 2015 · 9-kun: All in a Single Night*

## Masala: bir kechada hamma shaharga

Santa bu yil bir nechta yangi shaharga sovgʻa olib borishi kerak. Elflar har ikki shahar orasidagi masofani yozib berishgan. Santa har bir shaharga **aynan bir marta** kirishi kerak, istalgan shahardan boshlab, istalganida tugatishi mumkin.

Misol uchun uchta shahar:

```
London to Dublin = 464
London to Belfast = 518
Dublin to Belfast = 141
```

Barcha mumkin boʻlgan marshrutlar:

| Marshrut | Uzunlik |
|---|--:|
| Dublin → London → Belfast | 982 |
| London → Dublin → Belfast | **605** |
| London → Belfast → Dublin | 659 |
| Dublin → Belfast → London | 659 |
| Belfast → Dublin → London | **605** |
| Belfast → London → Dublin | 982 |

**1-qism:** eng qisqa marshrut uzunligi qancha? Misolda **605**.

**2-qism:** Santa koʻrsatib qoʻymoqchi va eng **uzun** marshrutni tanlaydi. Misolda **982**.

---

## Oddiy tilda

Sizda bir kunda beshta ishni bitirish kerak: bank, pochta, dorixona, bozor, ustaxona. Qaysi tartibda borsangiz eng kam yurasiz? Beshta joy uchun tartiblar soni 5 × 4 × 3 × 2 × 1 = 120. Ularning hammasini qogʻozga yozib, har birining yoʻlini hisoblab chiqish mumkin. Zerikarli, lekin aniq.

Bu mashhur **kommivoyajer masalasi** (inglizcha *Travelling Salesman Problem*, qisqacha TSP). Savdo vakili shaharlarni aylanib chiqishi kerak va eng qisqa yoʻlni izlaydi. Oddiy eshitiladi, lekin shaharlar soni oshgan sari tartiblar soni portlaydi. 9-kunda esa shaharlar atigi sakkizta. Shuning uchun eng oddiy usul — hammasini sinash — bemalol ishlaydi.

---

## Yechim: barcha tartiblarni sanab chiqish

Shaharlarning barcha tartiblari **permutatsiya** deyiladi. Python'da ularni tayyor `itertools.permutations` beradi.

```python
from itertools import permutations

def all_lengths(text):
    cities, dist = parse(text)
    for route in permutations(cities):
        yield sum(dist[a, b] for a, b in zip(route, route[1:]))

def part1(text): return min(all_lengths(text))
def part2(text): return max(all_lengths(text))
```

Bu yerda ikki yangi narsa bor.

`zip(route, route[1:])` marshrutdagi har bir shaharni keyingisi bilan juftlaydi: `(London, Dublin)`, `(Dublin, Belfast)`. Har bir juftlik — bitta yoʻl boʻlagi.

`yield` funksiyani **generator**ga aylantiradi. Generator hamma natijani roʻyxatga yigʻib qoʻymaydi, ularni birma-bir "chiqarib beradi". `min()` bitta-bitta olib, eng kichigini eslab qoladi. Xotirada bir vaqtda bitta marshrut turadi, 40 320 tasi emas.

`parse` esa masofalarni lugʻatga yozadi, ikki tomonlama: `dist["London", "Dublin"]` ham, `dist["Dublin", "London"]` ham 464.

### 40 320 — bu koʻpmi?

Sakkiz shahar uchun permutatsiyalar soni 8! = 8 × 7 × … × 1 = **40 320**. Har biri uchun yetti marta qoʻshish. Kompyuter uchun bu arzimas ish, soniyaning bir ulushi.

Lekin oʻn besh shahar boʻlsa, 15! ≈ 1,3 trillion marshrut. Yigirma shaharda bu son 19 xonali boʻladi. Brute force (hamma variantni sinash) shu yerda tugaydi. Shuning uchun AoC'ning muhim koʻnikmasi: **avval kirish hajmiga qarang, keyin algoritm tanlang.**

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Python** eng qisqa, lekin bir kamchiligi bor: `min()` va `max()` generatorni alohida-alohida aylantiradi. Yaʼni 40 320 marshrut ikki marta hisoblanadi.

**Go** va **Rust** buni bitta oʻtishda qiladi. Ular permutatsiyani **rekursiya** bilan oʻzi quradi: har qadamda hali borilmagan shaharni tanlaydi, chuqurroq kiradi, qaytib chiqqach "borildi" belgisini olib tashlaydi. Marshrut oxiriga yetganda eng qisqa va eng uzunni birga yangilaydi. Bu usul **chuqurlik boʻyicha qidiruv** (DFS) deyiladi.

Rust yana bir qadam oldinga ketgan: shahar nomlarini raqamlarga aylantirib, masofalarni `dist[i][j]` jadvalida saqlaydi. Har qadamda satr solishtirish ham, xesh-jadval qidirish ham yoʻq.

**Java**'dagi eski yechim ishlaydi, lekin isrofgarchilik bilan. U avval **40 320 ta roʻyxatni** xotirada quradi, keyin uzunliklar roʻyxatini, keyin undan min va max oladi. Masofa esa har qadamda `"London->Dublin"` kabi yangi satr yigʻib qidiriladi. Sakkiz shahar uchun bu sezilmaydi, lekin oʻn ikki shaharda xotira yetmay qoladi. Generator yoki rekursiya esa faqat joriy marshrutni saqlaydi.

Yana bir qiziq farq: Java shaharlarni `HashSet` dan oladi, shuning uchun ularning tartibi oldindan maʼlum emas. Javob oʻzgarmaydi, lekin "birinchi topilgan eng qisqa marshrut" boshqa tilnikidan farq qilishi mumkin.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Yetkazib berish va kuryerlar

Kuryer ilovasi kunlik buyurtmalar uchun yoʻl tuzganda aynan TSP ga oʻxshash masalani yechadi. Farqi — nuqtalar oʻnlab yoki yuzlab. Bu yerda hamma variantni sinab boʻlmaydi. Shuning uchun amalda **taxminiy** usullar ishlatiladi: "har doim eng yaqin nuqtaga bor", keyin marshrutni kichik almashtirishlar bilan yaxshilash. Natija eng yaxshisi boʻlmasligi mumkin, lekin yaxshi va tez. Google'ning OR-Tools kabi ochiq kutubxonalari shu ish uchun mavjud.

### 2. Datchiklarni aylanib chiqish

Suv monitoringida texnik xodim bir kunda bir nechta nasos stansiyasi yoki datchikni tekshirib chiqishi kerak boʻladi. Agar nuqtalar 8–10 ta boʻlsa, 9-kundagi oddiy brute force yetarli: masofalar jadvalini toʻldiring va barcha tartiblarni sinang. Bu kichik skript haftasiga bir necha soat yoʻl vaqtini tejashi mumkin. Nuqtalar koʻpaysa, birinchi bandga oʻting.

### 3. "Joriy yigʻindi allaqachon katta boʻlsa, toʻxta"

Rekursiv qidiruvga bitta qator qoʻshsa, u ancha tezlashadi: agar yarim yoʻldagi uzunlik allaqachon topilgan eng yaxshi javobdan katta boʻlsa, davom etishning maʼnosi yoʻq. Bu **branch and bound** (shoxlash va chegaralash) deyiladi. Xuddi shu gʻoya jadval tuzish, resurs taqsimlash va oʻyin AI'larida ham ishlaydi: "bu yoʻl yaxshiroq natija bermasligi aniq boʻlsa, uni kesib tashla".

---

## Xulosa

- **Kichik hajm — oddiy usul.** Sakkiz shahar uchun 40 320 variant arzimas ish, murakkab algoritm shart emas.
- **Hammasini xotirada saqlamang.** Generator yoki rekursiya bir vaqtda bitta marshrutni ushlab turadi.
- **Ikki javobni bitta oʻtishda yigʻing.** Min va max'ni birga yangilash ishni ikki baravar kamaytiradi.
- **Hajm oshsa, usul ham oʻzgaradi.** Yuzlab nuqtada aniq javob emas, yetarlicha yaxshi javob izlanadi.

---

**Sizga savol:** ishingizda "hamma variantni sinab koʻrish" mumkin boʻlgan, lekin hali qoʻlda taxmin qilinayotgan masala bormi?

*Keyingi maqola — 10-kun: «koʻrdim, aytdim» ketma-ketligi va Conway doimiysi.*
