---
title: "Simlar, keshlar va Excel qanday hisoblaydi"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 7
date: 2026-12-07
tags: [advent-of-code, algoritmlar, memoizatsiya, rekursiya, bit-amallar, python, go, rust, java]
---

# Simlar, keshlar va Excel qanday hisoblaydi

*Advent of Code 2015 · 7-kun: Some Assembly Required*

## Masala: kichkina Bobby'ning sxemasi

Kichkina Bobby Tables'ga Rojdestvoga simlar va mantiqiy elementlar toʻplami sovgʻa qilishdi. Har bir simning nomi bor (`x`, `ab`, `lx`) va u 0 dan 65535 gacha boʻlgan **16 bitli** signal tashiydi. Sxema yoʻriqnomasi bir necha yuz qatordan iborat:

```
123 -> x
456 -> y
x AND y -> d
x OR y -> e
x LSHIFT 2 -> f
y RSHIFT 2 -> g
NOT x -> h
NOT y -> i
```

`->` belgisining chap tomonida hisoblash, oʻng tomonida natija qaysi simga yozilishi turadi. Qatorlar **istalgan tartibda** kelishi mumkin: `d` ni hisoblaydigan qator `x` ni belgilaydigan qatordan oldin ham kelaverishi mumkin.

Yuqoridagi misolda natijalar: `d = 72`, `e = 507`, `f = 492`, `g = 114`, `h = 65412`, `i = 65079`.

**1-qism:** `a` simidagi signal qancha?

**2-qism:** `a` ning javobini olib, uni `b` simiga yozing, qolgan hamma narsani boshidan hisoblang. Endi `a` qancha boʻladi?

---

## Oddiy tilda

Excel'da shunday jadval bor, deylik:

- `A1` katakda `=B1 + C1`;
- `B1` da `=D1 * 2`;
- `C1` da `=D1 + 5`;
- `D1` da shunchaki `10`.

`A1` ni bilish uchun avval `B1` va `C1` kerak. Ularning ikkalasi esa `D1` ga bogʻliq. Excel aynan shunday ishlaydi: kerakli katakning formulasiga qaraydi, u qaysi kataklarga bogʻliq ekanini aniqlaydi, avval ularni hisoblaydi. Hisoblangan natijani esa **eslab qoladi**, toki `D1` ni ikkinchi marta hisoblamasin.

7-kundagi sxema aynan shunday jadval. Har bir sim — katak, har bir qator — formula. `a` ni bilish uchun "orqaga qarab" boramiz: `a` nimaga bogʻliq, u esa nimaga, toki oddiy songa yetib bormaguncha.

---

## Yechim: «soʻra, hisobla, esla»

Gʻoya uch qadamdan iborat:

1. Simning qiymati soʻralsa, avval **xotirani tekshir**: oldin hisoblanganmi?
2. Hisoblanmagan boʻlsa, uning formulasini ol va kerakli simlarni **xuddi shu usul bilan** soʻra.
3. Natijani **xotiraga yoz** va qaytar.

Funksiya oʻzini oʻzi chaqiradi, bu **rekursiya** deyiladi. Natijani eslab qolish esa **memoizatsiya**.

```python
MASK = 0xFFFF   # 16 bit: 0..65535

def evaluate(circuit, wire):
    cache = {}

    def value(name):
        if name.isdigit():          # oddiy son
            return int(name)
        if name in cache:           # oldin hisoblangan
            return cache[name]
        parts = circuit[name]
        if len(parts) == 1:         # "x -> y"
            result = value(parts[0])
        elif len(parts) == 2:       # "NOT x"
            result = ~value(parts[1]) & MASK
        else:
            a, op, b = parts
            if op == "AND":    result = value(a) & value(b)
            elif op == "OR":   result = value(a) | value(b)
            elif op == "LSHIFT": result = (value(a) << value(b)) & MASK
            else:              result = value(a) >> value(b)
        cache[name] = result        # eslab qol
        return result

    return value(wire)
```

### Kesh nega shunchalik muhim

Keshsiz ham bu kod toʻgʻri javob beradi. Faqat juda sekin. Sababi shunda: bitta simdan koʻplab boshqa simlar foydalanadi. Kesh boʻlmasa, har safar uni boshidan hisoblaymiz, u esa oʻz navbatida yana boshqalarini boshidan hisoblaydi. Har bir qatlam ishni ikki baravar oshiradi va bir necha oʻn qatlamdan keyin hisob tugamay qoladi.

Kesh bilan har bir sim **faqat bir marta** hisoblanadi. Animatsiyadagi demo sxemada 339 ta sim bor. `a` ni topish uchun ulardan 192 tasi hisoblanadi, jami 268 ta chaqiruv qilinadi. Qolgan chaqiruvlar keshdan bir lahzada javob oladi.

<!-- animatsiya -->

---

## 16 bit va `NOT` ning tuzogʻi

`NOT x` — `x` ning barcha bitlarini teskarisiga aylantiradi: 0 lar 1 ga, 1 lar 0 ga. 16 bitli dunyoda `NOT 123` = 65412.

Python'da esa butun sonlarning chegarasi yoʻq. `~123` buyrugʻi Python'da **−124** beradi, chunki Python sonni cheksiz uzun bitlar qatori deb biladi. Shuning uchun natijani `& 0xFFFF` bilan "kesish" kerak: faqat oxirgi 16 bit qoladi va 65412 chiqadi. `LSHIFT` uchun ham xuddi shunday, aks holda son 16 bitdan chiqib ketadi.

Toʻrt til bu masalani turlicha hal qiladi:

| Til | Yondashuv |
|---|---|
| Python | `& 0xFFFF` qoʻlda |
| Java | `& 0xFFFF` qoʻlda (`int` 32 bitli) |
| Go | `uint16` turi, ortiqcha bitlarni oʻzi tashlaydi |
| Rust | `u16` turi, lekin 16 ga surishda xato beradi, shuning uchun `checked_shl` |

Go va Rust'da toʻgʻri turni tanlashning oʻzi masalaning yarmini yechadi: 16 bitli son 16 bitdan katta boʻla olmaydi.

---

## 2-qism: eski xotira — xavfli xotira

2-qism `b` ni oʻzgartiradi va hammasini qayta hisoblashni soʻraydi. Shu yerda koʻp odam xato qiladi: eski keshni tozalashni unutadi. Kesh esa 1-qismdagi qiymatlarni "toʻgʻri" deb qaytaraveradi, `b` ga bogʻliq hamma narsa eskirgan boʻlsa ham.

Bizning kodda bu xavf yoʻq, chunki har bir `evaluate` chaqiruvi yangi, boʻsh `cache` yaratadi. Java versiyasida esa kesh umumiy, shuning uchun u yerda `wires.clear()` qatori qoʻshilgan.

Dasturchilar orasida mashhur bir hazil bor. U Netscape muhandisi Phil Karltonga nisbat beriladi: informatikada ikki qiyin narsa bor — keshni bekor qilish va narsalarga nom berish. 7-kun shu hazilning birinchi yarmini kichik misolda koʻrsatadi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Excel va Google Sheets

"Oddiy tilda" boʻlimidagi misol oʻylab topilgan emas. Jadval dasturlari aynan shunday ishlaydi: kataklar orasidagi bogʻliqliklar grafini tuzadi, kerakli tartibda hisoblaydi va natijalarni eslab qoladi. Bitta katak oʻzgarsa, faqat unga bogʻliq kataklar qayta hisoblanadi. Qolgan minglab katak keshdan olinadi.

### 2. Build tizimlari: Nx, Make, Gradle

Katta monorepoda bitta paket oʻzgarsa, hamma narsani qayta yigʻish shart emas. Nx yoki Make kabi vositalar paketlar orasidagi bogʻliqliklar grafini biladi. Ular faqat oʻzgargan paketni va unga bogʻliq boʻlganlarni qayta yigʻadi, qolganlarining natijasini keshdan oladi. Bu 7-kundagi `cache` ning oʻzi, faqat simlar oʻrnida paketlar turadi.

2-qismdagi xavf ham shu yerda takrorlanadi. Kesh eskirganini sezmasa, eski versiya yigʻilib qoladi va "menda ishlayapti-ku" degan muammo chiqadi.

### 3. Modbus registrlari: 16 bit

Sanoat qurilmalarida (PLC, hisoblagich, datchik) maʼlumot koʻpincha **Modbus** protokoli orqali olinadi. Uning registrlari aynan **16 bitli**. Bitta registrda bir nechta holat bayrogʻi bitlarga joylashtirilgan boʻladi: 0-bit — "nasos ishlayapti", 3-bit — "xato bor". Ularni oʻqish uchun 7-kundagi amallar ishlatiladi:

```python
pump_on = (register >> 0) & 1
error   = (register >> 3) & 1
```

Python'da `& 0xFFFF` ni unutib qoʻyish bu yerda ham kutilmagan manfiy sonlar va notoʻgʻri bayroqlarga olib keladi.

---

## Xulosa

- **Murakkab hisob — bu bogʻliqliklar zanjiri.** Oxiridan boshlang: "menga nima kerak?" deb soʻrang va zanjir boʻylab orqaga yuring.
- **Bir marta hisoblagan narsani eslab qoling.** Kesh sekin dasturni bir lahzalik dasturga aylantiradi.
- **Lekin eski xotiraga ehtiyot boʻling.** Maʼlumot oʻzgarsa, kesh ham yangilanishi kerak, aks holda eski javob yangidek koʻrinadi.
- **Son turini tanlash ham qaror.** 16 bitli qurilma bilan ishlasangiz, 16 bitli tur ishlating yoki `& 0xFFFF` ni unutmang.

---

**Sizga savol:** loyihangizda qaysi kesh bor, u qachon tozalanadi? "Hech qachon" degan javob ham javob.

*Keyingi maqola — 8-kun: escape belgilar, satr uzunligi va SQL injection.*
