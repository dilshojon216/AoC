---
title: "Chanani muvozanatlash: teng guruhlar va eng kichik koʻpaytma"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 24
date: 2026-12-24
tags: [advent-of-code, algoritmlar, kombinatorika, partition, yuk-taqsimoti, python, go, rust, java]
---

# Chanani muvozanatlash: teng guruhlar va eng kichik koʻpaytma

*Advent of Code 2015 · 24-kun: It Hangs in the Balance*

## Masala: uch boʻlim, bir xil ogʻirlik

Santa chanasiga sovgʻalarni yuklash kerak. Chana uchta boʻlimdan iborat, har bir boʻlimdagi yuk **aynan bir xil** ogʻirlikda boʻlishi shart, aks holda chana muvozanatini yoʻqotadi. Birinchi boʻlimda Santa oʻtiradi, shuning uchun u yerga imkon qadar **kam** sovgʻa qoʻyiladi. Bir nechta variant teng boʻlsa, birinchi boʻlimdagi ogʻirliklar **koʻpaytmasi** eng kichigi tanlanadi (masalada buni "kvant chigalligi" deb atashadi).

Masaladagi misol: ogʻirliklar 1, 2, 3, 4, 5, 7, 8, 9, 10, 11. Jami 60, demak har guruh 20.

| Qism | Guruhlar | Eng yaxshi birinchi guruh | Koʻpaytma |
|---|--:|---|--:|
| 1 | 3 ta, har biri 20 | 9 + 11 | 99 |
| 2 | 4 ta, har biri 15 | 4 + 11 | 44 |

**2-qism**da yukxona qoʻshiladi va guruhlar toʻrtta boʻladi.

---

## Oddiy tilda

Hovlida qovun-tarvuzni uchta aravaga taqsimlayapsiz. Har aravadagi yuk teng boʻlishi kerak, birinchi aravani esa siz oʻzingiz tortasiz — unga iloji boricha kam dona qoʻymoqchisiz.

Aqlli tartib shunday: avval "bitta qovun bilan boʻladimi?" deb soʻraysiz, keyin "ikkita bilan?", "uchta bilan?". Birinchi mos kelgan sonda toʻxtaysiz, chunki undan kami yoʻq. Faqat bitta shart: qolgan qovunlar ham ikki teng aravaga sigʻishi kerak. Aks holda birinchi arava toʻgʻri boʻlsa ham, ish bitmaydi.

---

## Yechim: kichikdan kattaga

```python
def solve(text, count):
    weights = [int(x) for x in text.split()]
    target, remainder = divmod(sum(weights), count)
    for size in range(1, len(weights)):
        groups = [g for g in combinations(weights, size) if sum(g) == target]
        for group in sorted(groups, key=prod):
            if splits([w for w in weights if w not in group], target, count - 1):
                return prod(group)
```

`combinations(weights, size)` — `size` ta element tanlashning barcha usullari. `prod` — sonlar koʻpaytmasi. Ikki shart tartibi qidiruv tartibini beradi: tashqi sikl dona sonini oshiradi, ichkarida esa nomzodlar koʻpaytma boʻyicha saralanadi. Shunda birinchi yaroqli nomzod darhol javob boʻladi.

Qolganlar boʻlinishini `splits` tekshiradi. Undagi asosiy hiyla: qolganlardan **birinchi yuk** qaysidir guruhga albatta tushadi. Shuning uchun faqat shu yukni oʻz ichiga olgan guruhlarni qidirish kifoya. Guruhlarning nomlari yoʻq — "A guruh" va "B guruh"ni almashtirish yangi yechim bermaydi. Bu hiyla bir xil boʻlinishlarni takror sanashdan qutqaradi.

Toʻrt guruhli holatda bu ayniqsa muhim. Qolgandan bitta mos guruh topish yetmaydi: qolgan uchtasi ham teng boʻlinishi kerak. `splits` oʻzini oʻzi `groups - 1` bilan chaqirib, buni oxirigacha isbotlaydi.

Nega bu yerda tayyor tez formula yoʻq? Sonlarni ikki teng yigʻindili guruhga boʻlish — **partition** masalasi. U 17-kunda tilga olingan Karpning 1972-yilgi roʻyxatidagi 21 ta NP-toʻliq masaladan biri. Oddiy tilda: umumiy holat uchun hamma variantlarni qisqartirib sinashdan tubdan yaxshiroq usul maʼlum emas. Bizni ikki narsa qutqaradi. Birinchidan, yuklar atigi yigirma-oʻttizta. Ikkinchidan, birinchi guruh kichik: qidiruv kichik oʻlchamlardan boshlanadi va maqsadga tez yetadi. Shuning uchun "katta" masala ham bir necha oʻn millisekundda yechiladi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Go**, **Rust** va **Java** qoʻshimcha qisqartirishlar qiladi. Ular nomzodlarni rekursiya bilan yigʻadi va yigʻindi maqsaddan oshishi bilan shoxni kesadi (`sum + w <= target`). Ishlatilgan yuklar **bitmaska**da saqlanadi — 64 bitli sonning har biti bitta yuk. Birinchi boʻsh yukni topish uchun har til oʻz usulini qoʻllaydi: Rust'da `trailing_ones()`, Java'da `numberOfTrailingZeros(~used)`, Go'da oddiy sikl.

**Python** esa barcha kombinatsiyalarni toʻliq yaratadi va keyin filtrlaydi. Bu sodda, lekin sekinroq: repodagi oʻlchovda Python 120 ms, Java 91 ms. 2015-yilda Python Java'dan sekin chiqqan kam kunlardan biri. Yana bitta zaif joyi bor: `w not in group` yuklarni **qiymati** boʻyicha olib tashlaydi. Ikkita bir xil ogʻirlikdagi yuk boʻlsa, ikkalasi ham oʻchib ketardi. AoC inputida ogʻirliklar takrorlanmaydi, shuning uchun javob toʻgʻri, lekin bu tasodifga tayanish.

Bitmaska bilan ishlovchi tillarda boshqa cheklov bor: yuklar 64 tadan oshsa, maska sigʻmaydi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Serverlar orasida yuk taqsimoti

Kafka'da bitta topik bir nechta boʻlimga (partition) boʻlinadi va ular isteʼmolchilar orasida taqsimlanadi. Boʻlimlarning hajmi har xil boʻlsa, "har bir isteʼmolchiga teng yuk tushsin" talabi 24-kundagi savolning oʻzi. Aniq yechim qiyin, shuning uchun amalda koʻpincha tez taxminiy usullar ishlatiladi: eng katta boʻlimni hozir eng boʻsh isteʼmolchiga berish.

### 2. Navbatli sugʻorish

Kanaldan suv dalalarga navbat bilan beriladi. Dalalar maydoni har xil, har navbatda esa taxminan bir xil maydon sugʻorilishi kerak — aks holda bir navbatda suv yetmaydi, boshqasida ortib qoladi. Dalalarni navbatlarga boʻlish — teng guruhlarga ajratish masalasi. Dalalar oʻnta-yigirmata boʻlsa, 24-kundagi qidiruv bir zumda aniq javob beradi.

---

## Xulosa

- **Shartlar tartibi qidiruv tartibini beradi.** Avval dona soni, keyin koʻpaytma — birinchi topilgan nomzod javob.
- **Qolganlar ham boʻlinishini isbotlang.** Birinchi guruh toʻgʻri boʻlishi yetmaydi.
- **Simmetriyani kesing.** Birinchi yukning guruhini qidirish bir xil boʻlinishlarni takrorlamaydi.

---

**Sizga savol:** tizimingizda "teng taqsimlash" kerak boʻlgan joy bormi — serverlar, navbatlar yoki suv taqsimoti? Hozir u aniq hisoblanadimi yoki taxminan?

*Keyingi maqola — 25-kun: qor mashinasi kodi va tez daraja koʻtarish.*
