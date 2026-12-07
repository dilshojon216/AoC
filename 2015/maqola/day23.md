---
title: "Ikki registrli kompyuter: kichik interpretator ichidagi Collatz siri"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 23
date: 2026-12-23
tags: [advent-of-code, algoritmlar, interpretator, virtual-mashina, collatz, plc, python, go, rust, java]
---

# Ikki registrli kompyuter: kichik interpretator ichidagi Collatz siri

*Advent of Code 2015 · 23-kun: Opening the Turing Lock*

## Masala: oltita buyruqli protsessor

Kichkina Jeyn Mari yangi kompyuter oldi. Unda faqat ikkita **registr** bor — `a` va `b`. Registr — protsessor ichidagi bitta sonni saqlaydigan yacheyka. Ikkalasi ham 0 dan boshlanadi. Kompyuter oltita buyruqni tushunadi:

| Buyruq | Maʼnosi |
|---|---|
| `hlf r` | registrni ikkiga boʻladi |
| `tpl r` | registrni uchga koʻpaytiradi |
| `inc r` | registrga 1 qoʻshadi |
| `jmp +5` | 5 qator oldinga (yoki `-5` orqaga) sakraydi |
| `jie r, +5` | registr **juft** boʻlsa sakraydi |
| `jio r, +5` | registr **birga teng** boʻlsa sakraydi |

Dastur sakrash natijasida roʻyxatdan tashqariga chiqqanda toʻxtaydi.

Masaladagi kichik misol:

```text
inc a
jio a, +2
tpl a
inc a
```

`inc a` dan keyin `a = 1`. `jio` registr birga tengligini koʻradi va ikki qator oldinga sakraydi — `tpl a` chetlab oʻtiladi. Oxirgi `inc a` dan keyin `a = 2`, dastur toʻxtaydi.

**1-qism:** dastur tugaganda `b` registrida qanday son boʻladi?

**2-qism:** `a` registri 0 emas, 1 dan boshlansa-chi?

---

## Oddiy tilda

Oshpaz retsept kartochkalari bilan ishlayapti. Har bir kartochkada bitta amal yozilgan: "un qoʻshing", "aralashtiring", "agar xamir hali yopishqoq boʻlsa, 3-kartochkaga qayting". Oshpaz barmogʻini hozirgi kartochkaga qoʻyib turadi. Amalni bajaradi va barmogʻini keyingisiga suradi. "Qayting" deyilgan boʻlsa, barmoq orqaga sakraydi.

Oshpazga retsept nima uchun yozilgani muhim emas. U faqat kartochkani oʻqiydi, bajaradi va barmogʻini suradi. Kompyuter protsessori ham aynan shunday ishlaydi. 23-kunda biz shu oshpazni — **interpretatorni** yozamiz.

---

## 1-qism: barmoq, kartochkalar va sikl

Interpretatorga uch narsa kerak:

- dastur — buyruqlar roʻyxati;
- registrlar — `a` va `b`;
- **dastur sanagichi** (program counter) — hozir nechanchi buyruqda turganimiz. Oshpazning barmogʻi aynan shu.

```python
def run(text, a=0):
    program = [line.replace(",", "").split() for line in text.strip().splitlines()]
    reg = {"a": a, "b": 0}
    i = 0
    while 0 <= i < len(program):
        op, *args = program[i]
        step = 1
        if op == "hlf":
            reg[args[0]] //= 2
        elif op == "tpl":
            reg[args[0]] *= 3
        elif op == "inc":
            reg[args[0]] += 1
        elif op == "jmp":
            step = int(args[0])
        elif op == "jie" and reg[args[0]] % 2 == 0:
            step = int(args[1])
        elif op == "jio" and reg[args[0]] == 1:
            step = int(args[1])
        i += step
    return reg
```

Har bir buyruq oxirida `i` ga `step` qoʻshiladi. Oddiy buyruqda `step = 1`, yaʼni keyingi qatorga oʻtamiz. Sakrash buyrugʻi esa `step` ni oʻzgartiradi. `int("+2")` Python'da bemalol 2 ga aylanadi, shuning uchun plyus belgisini alohida tozalash shart emas.

Masaladagi eng mashhur tuzoq — `jio`. Nomi "jump if odd" (toq boʻlsa sakra) ga oʻxshaydi, aslida esa "jump if **one**" — faqat registr aynan 1 boʻlsa. Koʻpchilik shu yerda adashadi. Kod izohida ham shu eslatib qoʻyilgan.

---

## 2-qism: dastur nima hisoblayapti?

2-qism uchun kodni oʻzgartirish shart emas: `run(text, a=1)`. Lekin qiziqroq savol bor — dastur nimani hisoblayapti?

Input dasturini oʻqib chiqsangiz, u ikki boʻlakdan iborat. Birinchi boʻlak `a` ni `inc` va `tpl` lar bilan katta songa aylantiradi. `a` ning boshlangʻich qiymatiga qarab boshqa sakrash yoʻli tanlanadi va boshqa son chiqadi. Ikkinchi boʻlak — sikl:

- `a` juft boʻlsa — ikkiga boʻlinadi;
- toq boʻlsa — uchga koʻpaytirilib, 1 qoʻshiladi;
- har qadamda `b` bittaga oshadi;
- `a` birga yetganda (`jio`!) dastur tugaydi.

Bu **Collatz ketma-ketligi**. Masalan 27 dan boshlasak, 1 ga yetish uchun 111 qadam kerak. Yoʻlda son 9 232 gacha koʻtarilib ketadi, keyin pastga tushadi. `b` aynan shu qadamlar sonini sanaydi.

Bu bilim ikki narsa beradi. Birinchidan, javobni interpretatorsiz ham tekshirish mumkin. Ikkinchidan, registr hajmi haqida oʻylash kerak boʻladi: Collatz yoʻlida son qanchaga koʻtarilishini oldindan bilib boʻlmaydi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Toʻrt yechim ham bir xil sikl. Farqlar mayda, lekin ibratli.

**Python** registrlarni lugʻatda (`dict`) saqlaydi, sonlari esa cheksiz katta boʻla oladi. Toshib ketish (overflow) muammosi yoʻq.

**Go** va **Rust** registrlar uchun `uint64` / `u64` — manfiy boʻlmagan 64 bitli son tanlagan. Collatz choʻqqisi nomaʼlum boʻlgani uchun bu xavfsiz tanlov. Go'da `strconv.Atoi("+2")` ham plyus belgisini toʻgʻri tushunadi.

**Rust** `match` ichida **qoʻriqchi shart** (guard) ishlatadi: `"jie" if reg[arg] % 2 == 0 => ...`. Shart bajarilmasa, buyruq oxirgi `_ => {}` ga tushadi va `step = 1` boʻlib qoladi. Bitta qatorda ham buyruq nomi, ham sharti koʻrinadi.

**Java** yagona yechim boʻlib, notanish buyruqni koʻrsa xato beradi: `default -> throw new IllegalArgumentException(...)`. Python, Go va Rust uni jimgina oʻtkazib yuboradi. Bu Java'ning yaxshi tomoni. Zaif tomoni ham bor: Java har bir qadamda qatorni qaytadan ajratadi (`replace`, `split`). Boshqa uch til dasturni bir marta, boshida tahlil qiladi. Collatz sikli yuzlab qadam aylanadi va har safar oʻsha matnni qayta boʻlish — keraksiz ish. Yana `split(" ")` qatordagi ikki boʻshliqqa chidamaydi.

Repodagi oʻlchov: Rust va Go 5 ms, Python 36 ms, Java 89 ms. Bu yerda farqni asosan ishga tushish vaqti beradi, chunki dastur bir necha yuz buyruq bajaradi xolos.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Virtual mashinalar va baytkod

Python kodingiz toʻgʻridan-toʻgʻri bajarilmaydi. Avval u **baytkod**ga — oddiy buyruqlar roʻyxatiga aylanadi. Keyin interpretator xuddi 23-kundagidek sikl bilan uni birma-bir bajaradi: buyruqni oʻqiydi, bajaradi, sanagichni suradi. Java'ning JVM'i ham baytkod bilan ishlaydi. 23-kundagi oltita buyruq — shunday virtual mashinaning eng kichik modeli.

### 2. PLC dasturlari

Sanoat kontrollerlari (PLC) uchun IEC 61131-3 standarti bir necha til belgilaydi. Ulardan biri — **Instruction List** (IL), assemblerga oʻxshash qatorma-qator buyruqlar. Standartning 2013-yilgi uchinchi nashrida IL eskirgan deb belgilangan, lekin eski qurilmalarda hali ham uchraydi. Kanal darvozasini boshqaruvchi PLC ham oʻz dasturini sikl bilan aylanib bajaradi: kirishlarni oʻqiydi, buyruqlarni bajaradi, chiqishlarga yozadi. Bunday dasturni kompyuterda simulyatsiya qilish uchun aynan 23-kundagi kabi kichik interpretator yoziladi.

### 3. Mikrokontroller emulyatorlari

STM32 proshivkasini har safar haqiqiy platada sinash qimmat va sekin. Shuning uchun emulyatorlar bor: ular protsessor buyruqlarini kompyuterda birma-bir bajaradi. Ichida oʻsha uchlik: registrlar, dastur sanagichi va "oʻqi — bajar — sur" sikli. Faqat buyruqlar oltita emas, yuzlab.

---

## Xulosa

- **Interpretator — sanagich, registrlar va bitta sikl.** Har buyruq qancha qadam surilishini oʻzi aytadi.
- **Buyruq nomiga emas, taʼrifiga ishoning.** `jio` — "birga teng boʻlsa", "toq boʻlsa" emas.
- **Dastur nima hisoblayotganini oʻqing.** Bu yerda u Collatz qadamlarini sanaydi; buni bilish javobni tekshirishga yordam beradi.
- **Dasturni bir marta tahlil qiling.** Har qadamda matnni qayta boʻlish — bekorchi ish.

---

**Sizga savol:** qurilmalaringizda "kichik skript" bilan boshqariladigan qism bormi — masalan, PLC mantiqi yoki sozlamalar orqali beriladigan qoidalar? Uni kompyuterda simulyatsiya qila olasizmi?

*Keyingi maqola — 24-kun: chanani teng muvozanatlash va eng kichik koʻpaytma.*
