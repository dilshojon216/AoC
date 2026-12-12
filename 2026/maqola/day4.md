---
title: "Oʻchgan shtrix-kod: joker belgi va eng qisqa naqsh"
seriya: "Advent of Code 2026 — har kuni bitta masala"
kun: 4
date: 2026-12-12
tags: [advent-of-code, algoritmlar, satrlar, davr, early-exit, python, go, rust, java, javascript]
---

# Oʻchgan shtrix-kod: joker belgi va eng qisqa naqsh

*Advent of Code 2026 · 4-kun: Perilous Pier*

## Masala: shtrix-kodlarni qayta chop etish

Poyezd Shimoliy qutbdagi maxfiy portga yetib keldi. U yerda konteynerlar turibdi, lekin yomon ob-havo ularning shtrix-kodlarini buzib yuborgan. Har bir kod oltita rangdan iborat (`r o y g b v`). Oʻqib boʻlmaydigan joylar `?` bilan belgilangan.

Kodlarni qayta chop etish kerak. Printer gʻalati ishlaydi: pul bosilgan rang uchun emas, berilgan **buyruq** uchun olinadi. Unga qisqa buyruqlar ketma-ketligini berasiz, u esa kerakli uzunlikka yetguncha shuni qayta-qayta takrorlaydi. Masalan, `rgb` buyrugʻidan `rgbrgbrgbr` chiqadi: 10 ta rang, lekin narxi 3 ta buyruq.

`?` turgan joyga printer istalgan rangni qoʻyishi mumkin. Muhimi — maʼlum ranglar oʻz joyiga tushishi.

**1-qism:** har bir kod uchun eng kam buyruqlar sonini toping va yigʻing.

| Kod | Eng qisqa buyruq | Nechta |
|---|---|:-:|
| `rgbrgbrgbr` | `rgb` | 3 |
| `?rv` | `vr` → `vrv` | 2 |
| `o??v???y` | masalan `ovyvo` | 5 |
| `??bg?v??` | masalan `bvbg` | 4 |
| `??b?????` | `b` | 1 |
| `???` | istalgan bitta rang | 1 |

Jami: 3 + 2 + 5 + 4 + 1 + 1 = **16**.

**2-qism:** maʼlum boʻlishicha, roʻyxatdagi qatorlar alohida kodlar emas ekan. Ular bitta juda uzun kodning boʻlaklari. Qator uzilishlarini olib tashlab, oʻsha bitta kod uchun eng qisqa buyruqni toping.

---

## Oddiy tilda

Naqshli gilamni tasavvur qiling. Unga choy toʻkilgan va baʼzi joylar dogʻ boʻlib, naqsh koʻrinmay qolgan. Siz gilamchiga "xuddi shunday yangisini toʻqib bering" deysiz. Usta butun gilamni nusxalamaydi. U takrorlanadigan **eng kichik boʻlak**ni topadi va shuni qayta-qayta toʻqiydi.

Dogʻ tushgan joylar ustaga xalal bermaydi, aksincha yordam beradi. U yerda nima boʻlganini bilmaysiz, demak oʻsha joyga istalgan rang mos keladi.

Dasturlashda bunday "eng kichik takrorlanuvchi boʻlak" uzunligi satrning **davri** deyiladi. Masala shu davrni topishni soʻraydi, faqat `?` joker belgilari bilan.

---

## Yechim: guruhlarga boʻlib tekshirish

Davr `p` boʻlsa, satrdagi 0-, p-, 2p-, … oʻrinlar bitta buyruqdan chiqadi, yaʼni ularning rangi bir xil boʻlishi kerak. Xuddi shunday 1-, (p+1)-, (2p+1)-, … oʻrinlar ham bir xil boʻlishi kerak va hokazo. Satr `p` ta guruhga boʻlinadi: `i % p` bir xil boʻlgan oʻrinlar bitta guruhda.

`p` mos keladi, agar har bir guruhda **koʻpi bilan bitta** maʼlum rang uchrasa. `?` lar hisobga olinmaydi.

```python
def shortest_period(code):
    for p in range(1, len(code)):
        if all(len(set(code[i::p]) - {"?"}) <= 1 for i in range(p)):
            return p
    return len(code)
```

`code[i::p]` — i-oʻrindan boshlab har p-belgi, yaʼni bitta guruh. `set(...) - {"?"}` shu guruhdagi maʼlum ranglar. Ular bittadan koʻp boʻlmasa, guruh joyida.

2-qism uchun yangi algoritm kerak emas. Qatorlarni birlashtirib, xuddi shu funksiyani chaqiramiz:

```python
def solution2(data):
    return shortest_period("".join(line.strip() for line in data))
```

<!-- animatsiya -->

---

## Tuzoq: «mos kelish» zanjir boʻylab uzatilmaydi

Birinchi xayolga keladigan tezroq usul — har bir belgini oʻzidan `p` keyingi belgi bilan solishtirish. Ikkalasi mos boʻlsa (yoki ulardan biri `?` boʻlsa), keyingisiga oʻtiladi.

Lekin `r?g` satrini koʻring. `p = 1` da:

- `r` va `?` — mos (`?` hamma narsaga mos);
- `?` va `g` — mos.

Qoʻshnilar mos, demak oddiy usul "davr 1" deydi. Holbuki `r` va `g` bitta guruhda turibdi va ular har xil. Toʻgʻri javob 3.

Bu mantiqiy xato. Odatda "A = B va B = C boʻlsa, A = C" deb oʻylaymiz. `?` bilan bu qoida ishlamaydi. Xuddi hayotdagidek: Ali Vali bilan doʻst, Vali Gʻani bilan doʻst, lekin bu Ali va Gʻani doʻst degani emas.

Animatsiyadagi demo maʼlumotda bu xato 870 ta kodda notoʻgʻri javob beradi. 1-qism natijasi 8 081 oʻrniga 6 243 chiqadi. Qiziq tomoni shundaki, 2-qismda xato koʻrinmay qoladi: uzun satrda javob tasodifan toʻgʻri chiqadi. Agar faqat 2-qismni tekshirganingizda, xatoni sezmas edingiz.

---

## Notoʻgʻri davr juda tez fosh boʻladi

2-qismdagi uzun satr 20 000 belgidan iborat, ularning uchdan ikkisi `?`. Javob 1 423. Demak 1 dan 1 422 gacha boʻlgan har bir `p` sinab koʻriladi va rad etiladi.

Eng yomon holatda bu 28 million belgi oʻqish degani. Amalda esa notoʻgʻri `p` lar uchun jami **10 869** ta belgi oʻqildi: har biriga oʻrtacha 8 ta. Birinchi ziddiyat topilishi bilan tekshiruv toʻxtaydi. Faqat toʻgʻri javob satrni oxirigacha oʻqiydi. **Erta toʻxtash** (early exit) bu yerda hamma farqni qiladi.

Go, Rust va Java aynan shunday yozilgan: `p` uzunlikdagi kichik "xotira" massivi bilan satrni bir marta oʻqiydi va birinchi qarama-qarshilikdayoq `false` qaytaradi.

```go
func fits(code string, p int) bool {
    seen := make([]byte, p)          // har guruh uchun koʻrilgan rang
    for i := range len(code) {
        c := code[i]
        if c == '?' {
            continue
        }
        if seen[i%p] != 0 && seen[i%p] != c {
            return false             // ziddiyat — darhol chiqamiz
        }
        seen[i%p] = c
    }
    return true
}
```

Python versiyasi qisqaroq, lekin har bir guruhni toʻliq kesib, toʻplamga aylantiradi. Shuning uchun u koʻproq belgi oʻqiydi. Bu yerda farq sezilmaydi, lekin satr million belgili boʻlsa, Go usuli ancha tejamkor.

Yana bir nozik joy bor: davr satr uzunligini **boʻlishi shart emas**. 20 000 belgili satrda davr 1 423: oxirgi takror chala qoladi. Shuning uchun faqat uzunlikning boʻluvchilarini sinash xato javob berardi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Uzilishlari bor sensor maʼlumotida davr qidirish

Nasos har 20 daqiqada yoqiladi, suv sathi kun davomida bir xil tartibda koʻtarilib-tushadi. Bunday takrorlanishni bilish anomaliyani topishga yordam beradi: tartib buzilsa, nimadir boʻlgan.

Real maʼlumotda esa doim uzilishlar boʻladi. LoRaWAN paketlari yoʻqoladi, qurilma bir soat jim turadi. Bu joylar aynan 4-kundagi `?`: u yerda nima boʻlganini bilmaymiz. Davrni qidirganda ularni "xato" deb emas, "istalgan qiymat" deb hisoblash kerak. Aks holda bitta yoʻqolgan paket butun tahlilni buzadi.

### 2. «Taxminan teng» ham zanjir boʻylab uzatilmaydi

Sensor koʻrsatkichlarini "deyarli bir xil" boʻlsa birlashtirasiz, deylik: ±0,1 farq bilan. 1,0 va 1,1 — teng. 1,1 va 1,2 — teng. Demak 1,0 va 1,2 ham teng boʻlib qoladimi? Yoʻq, farq 0,2. Lekin qiymatlarni zanjir boʻylab birlashtiradigan kod 1,0 dan 5,0 gacha boʻlgan hamma qiymatni "bir xil" deb, bitta guruhga yigʻib yuborishi mumkin.

Bu 4-kundagi `r?g` xatosining aynan oʻzi: har bir qoʻshni juftlik mos, butun guruh esa mos emas. Yechim ham bir xil: guruhni bir butun sifatida tekshirish.

### 3. Takrorlanishni bir marta saqlash

Printerning gʻalati narx tizimi aslida siqishning (kompressiyaning) oddiy shakli: takrorlanadigan narsani bir marta saqlab, "shuni takrorla" deyish. Yangi yil girlyandasining dasturi, devor qogʻozining naqshi, musiqadagi takrorlanuvchi qism — hammasi shu gʻoyaga qurilgan. Qisqa naqsh va "takrorla" degan buyruq uzun roʻyxatdan ancha arzon.

---

## Xulosa

- **Masalaning asl nomini toping.** "Eng arzon printer buyrugʻi" aslida "satrning eng qisqa davri". Nom topilsa, yechim yarim yoʻlda.
- **Joker belgi zanjirni buzadi.** A ~ ? va ? ~ B boʻlishidan A ~ B kelib chiqmaydi. Guruhni bir butun sifatida tekshiring.
- **Notoʻgʻri javobni tez rad eting.** Birinchi ziddiyatda toʻxtash 28 million amalni 11 mingga tushirdi.
- **Bitta test yetmaydi.** 2-qismda xato yashirinib qoldi, faqat 1-qism uni koʻrsatdi.

---

**Sizga savol:** sizning maʼlumotlaringizda yoʻqolgan qiymatlar qanday saqlanadi: 0 bilanmi, `NULL` bilanmi yoki umuman yozilmaydimi? Tahlil ularni qanday tushunadi?

*Keyingi maqola — 5-kun: ritmli zavod, holatlar grafi va BFS.*
