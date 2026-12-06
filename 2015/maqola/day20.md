---
title: "Cheksiz elflar: savolni agʻdarish, elak usuli va xotira tezligi"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 20
date: 2026-12-20
tags: [advent-of-code, algoritmlar, sieve, eratosfen-elagi, boluvchilar, xotira, benchmark, python, go, rust, java]
---

# Cheksiz elflar: savolni agʻdarish, elak usuli va xotira tezligi

*Advent of Code 2015 · 20-kun: Infinite Elves and Infinite Houses*

## Masala: elflar uyma-uy yuradi

Santa elflarni sovgʻa tarqatishga yubordi. Koʻchada cheksiz uylar bor, ular 1, 2, 3, ... deb raqamlangan. Elflar ham cheksiz va ular ham raqamlangan.

Har bir elf oʻz raqamiga karrali uylarga boradi: 1-elf har bir uyga, 2-elf 2, 4, 6, ... uylarga, 3-elf 3, 6, 9, ... uylarga. Har bir uyda elf **oʻz raqamining 10 baravari** miqdorida sovgʻa qoldiradi.

Masaladagi misol — dastlabki toʻqqizta uy:

| Uy | Kelgan elflar | Sovgʻalar |
|--:|---|--:|
| 1 | 1 | 10 |
| 2 | 1, 2 | 30 |
| 3 | 1, 3 | 40 |
| 4 | 1, 2, 4 | 70 |
| 5 | 1, 5 | 60 |
| 6 | 1, 2, 3, 6 | 120 |
| 7 | 1, 7 | 80 |
| 8 | 1, 2, 4, 8 | 150 |
| 9 | 1, 3, 9 | 130 |

Eʼtibor bering: 6-uy 7-uydan koʻp oladi, 8-uy 9-uydan koʻp. Sovgʻalar uy raqami bilan bir tekis oʻsmaydi.

**1-qism:** kamida berilgan miqdorda sovgʻa oladigan **eng kichik** uy raqami qaysi? Masalan, kamida 70 ta kerak boʻlsa — 4-uy, kamida 150 ta — 8-uy.

**2-qism:** elflar charchab qoldi. Endi har bir elf faqat **birinchi 50 ta** uyiga boradi, lekin har biriga oʻz raqamining **11 baravari**ni qoldiradi. Savol oʻsha.

---

## Oddiy tilda

Maktabda ota-onalar majlisi. Direktor har bir oilaga qoʻngʻiroq qilib soʻraydi: "Sizning farzandingiz qaysi toʻgaraklarga qatnaydi?" Mingta oila — mingta qoʻngʻiroq, har birida uzun suhbat.

Aqlliroq usul bor. Har bir toʻgarak rahbari oʻz roʻyxatini olib, har bir oʻquvchining kundaligiga bitta belgi qoʻyadi. Natija bir xil, lekin ish tartibi agʻdarilgan: oila "kimlar menga keladi?" deb soʻramaydi, rahbar "men kimlarga boraman?" deb yuradi.

20-kun ham shunday. Har bir uy uchun "qaysi elflar menga keladi?" deb soʻrash — uy raqamining **boʻluvchilarini** izlash degani. Bu qimmat. Teskarisi — har bir elfni oʻzi boradigan uylar boʻylab yuritish — bu oddiy qadam tashlash: 3-elf 3, 6, 9, 12 ... uylarga birma-bir boradi. Boʻlish amali umuman kerak emas.

---

## Toʻgʻridan-toʻgʻri yoʻl: boʻluvchilarni izlash

**Boʻluvchi** — sonni qoldiqsiz boʻladigan son. 12 ning boʻluvchilari: 1, 2, 3, 4, 6, 12. Demak 12-uyga shu elflar keladi va u 10 × (1 + 2 + 3 + 4 + 6 + 12) = 280 sovgʻa oladi.

Boʻluvchilarni √n gacha qidirish mumkin: 12 uchun 1, 2, 3 ni tekshirsak, juftlari 12, 6, 4 oʻz-oʻzidan chiqadi. Lekin bu har bir uy uchun yuzlab yoki minglab **boʻlish** amali, uylar esa millionlab. Boʻlish protsessor uchun eng qimmat arifmetik amallardan biri.

---

## 1-qism: elak (sieve)

```python
limit = target // 10 + 1
houses = [0] * (limit + 1)
for elf in range(1, limit + 1):
    gift = elf * 10
    for house in range(elf, limit + 1, elf):
        houses[house] += gift
answer = next(n for n in range(1, limit + 1) if houses[n] >= target)
```

Kodda ikkita gʻoya bor.

**Yuqori chegara.** Koʻcha cheksiz, lekin massiv cheksiz boʻlolmaydi. Qayerda toʻxtash kerak? Oddiy kuzatuv: N-uyga N-elfning oʻzi keladi va 10·N sovgʻa olib keladi. Demak `target / 10` raqamli uy albatta yetarlicha sovgʻa oladi. Javob undan katta boʻlolmaydi. `limit` — shu chegara. Cheksiz qidiruvga chegara topish — bu kunning birinchi darsi.

**Elak.** `range(elf, limit + 1, elf)` — `elf` dan boshlab `elf` qadam bilan: 3, 6, 9, ... Har bir elf oʻz uylariga sovgʻasini qoʻshib chiqadi. Hamma elf oʻtgach, massivda har bir uyning toʻliq sovgʻasi turadi. Keyin birinchi yetarli uyni topamiz.

Bu usulning nomi **elak** (sieve), chunki u qadimgi **Eratosfen elagi**ni eslatadi. Kirenalik Eratosfenga nisbat beriladigan bu usulni Nikomax oʻzining arifmetika kitobida tasvirlagan. U tub sonlarni topadi: 2 ning barcha karralilarini oʻchiradi, keyin 3 nikini, keyin 5 nikini... Oʻchmay qolganlar — tub sonlar. 20-kunda biz karralilarni oʻchirmaymiz, ularga **qoʻshamiz**. Lekin "har bir son oʻz karralilari boʻylab yuradi" degan gʻoya bir xil.

Qancha ish? 1-elf `limit` ta uyga boradi, 2-elf yarmiga, 3-elf uchdan biriga... Jami `limit × (1 + 1/2 + 1/3 + ... )`. Bu qavsdagi yigʻindi juda sekin oʻsadi, taxminan `ln(limit)`. Masalan, 1 million uy uchun jami taxminan 14 million qoʻshish. Birorta ham boʻlish yoʻq.

---

## 2-qism: 50 ta uydan keyin dam olish

Sikl deyarli oʻzgarmaydi, faqat ichki diapazon qisqaradi:

```python
limit = target // 11 + 1
for elf in range(1, limit + 1):
    gift = elf * 11
    for house in range(elf, min(elf * 50, limit) + 1, elf):
        houses[house] += gift
```

`elf * 50` — elfning 50-uyi. Undan keyingilariga u bormaydi. Chegara ham oʻzgardi: endi N-elf N-uyga 11·N olib keladi, demak `target // 11` yetarli.

Bu cheklov ishni sezilarli kamaytiradi. Kichik raqamli elflar endi uzoqqa bormaydi: 1-elf faqat 1–50 uylarga, 2-elf 2–100 uylarga boradi. Katta uylarga faqat katta raqamli elflar yetadi. Natijada javob ham oʻzgaradi: 1-qismda gʻolib boʻlgan uy endi kichik elflarini yoʻqotadi va boshqa uy oldinga chiqadi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya — va kutilmagan gʻolib

Toʻrttala yechim qatorma-qator bir xil: chegara, massiv, ikkita sikl. Rust 2-qismda chegarani `.step_by(elf).take(50)` bilan yozadi — "qadam bilan yur, lekin faqat 50 tasini ol". Boshqalar `min(elf * 50, limit)` ni hisoblaydi.

Benchmark esa qiziq natija berdi:

| Til | Massiv elementi | Vaqt |
|---|---|--:|
| Java | `int[]` — 32 bit | **180 ms** |
| Go | `[]int` — 64 bit | 222 ms |
| Rust | `Vec<usize>` — 64 bit | 410 ms |
| Python | `list` | 10 254 ms |

2015-yilning deyarli har bir kunida Rust yoki Go birinchi, Java esa JVM ishga tushishi tufayli orqada. 20-kunda esa **Java gʻolib**. Nega?

### Xotira — yangi tor joy

Bu kunda hisob juda oddiy: bitta qoʻshish. Protsessor qoʻshishni bir zumda bajaradi, lekin raqamni avval **xotiradan** olib kelishi kerak. Elflar massiv boʻylab katta qadamlar bilan sakraydi, va har bir sakrash xotiraning boshqa joyiga tushadi. Bunday dasturda tezlikni arifmetika emas, **xotira oʻtkazuvchanligi** (memory bandwidth) belgilaydi: sekundiga qancha bayt xotiradan protsessorga yetib keladi.

Go'da `int` 64 bitli platformada 8 bayt. Rust'dagi `usize` ham 8 bayt. Java'dagi `int` esa doim 4 bayt. Demak Java massivi **ikki baravar kichik**. Protsessor xotiradan maʼlumotni 64 baytlik boʻlaklarda — **kesh qatorlari**da (cache line) oladi. Bitta qatorga Java'da 16 ta uy sigʻadi, Go'da 8 ta. Kichik raqamli elflar massivni deyarli ketma-ket yurganda Java har bir qatordan ikki baravar koʻp foyda oladi. Butun massiv ham protsessor keshlarida ikki baravar yaxshiroq joylashadi.

4 bayt yetadimi? `int` ning chegarasi taxminan 2,1 milliard. Bu masalada bitta uyning sovgʻalari bu chegaradan ancha kichik, shuning uchun toshib ketish (overflow) xavfi yoʻq. Go yoki Rust'da `int32`/`u32` ishlatilsa, ular ham shu yutuqni olishi kerak edi. Bu tekshirib koʻrilmagan, lekin keyingi tajriba uchun yaxshi nomzod.

Rust'ning Go'dan ham sekinligi faqat xotira bilan tushuntirilmaydi: ikkalasi ham 8 baytli. Ehtimoliy sabab — `RangeInclusive` (`..=` diapazoni) ustidagi `step_by` iteratori. U oddiy `for` sikliga qaraganda kompilyatorga qiyinroq soddalashadi. Bu ham aniq oʻlchanmagan — faqat koddan koʻrinadigan gumon.

### Python: 10 soniya

Python'da har bir `houses[house] += gift` interpretator orqali bir necha bosqichda bajariladi: roʻyxatdan obyektni olish, yangi butun son obyektini yaratish, qaytarib yozish. Oʻn millionlab qoʻshishda bu soniyalarga aylanadi. Algoritm toʻgʻri, faqat ichki sikl Python'da yozilgan.

Yechim — ichki siklni Python'dan chiqarish. Masalan, NumPy kutubxonasi bilan:

```python
import numpy as np
houses = np.zeros(limit + 1, dtype=np.int64)
for elf in range(1, limit + 1):
    houses[elf::elf] += elf * 10      # ichki sikl C tilida bajariladi
```

`houses[elf::elf]` — "elf-oʻrindan boshlab har elf-chi element". Tashqi sikl hali ham Python'da, lekin ogʻir ish C tilida yozilgan NumPy ichida bajariladi. Bu variant repoda yoʻq, lekin masaladagi misollarda xuddi shu javoblarni beradi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Tub sonlar va kriptografiya

Eratosfen elagi bugun ham tub sonlarni topishning asosiy usullaridan biri. Kriptografiyada katta tub sonlar kerak boʻlganda, nomzodlar avval kichik tub sonlarga boʻlinish boʻyicha elakdan oʻtkaziladi. Shunda qimmat tekshiruvlar faqat ehtimolli nomzodlarga qoladi. 20-kundagi kabi: har bir sonni alohida tekshirish oʻrniga, har bir boʻluvchi oʻz karralilari boʻylab yuradi.

### 2. Savolni agʻdarish: soʻrov oʻrniga xabar

"Har bir uy elflarni soʻraydi" va "har bir elf uylarga boradi" farqi IoT tizimlarida ham bor. Server har bir datchikni navbat bilan soʻrashi mumkin: "yangi qiymating bormi?" — bu **pull** (tortib olish). Yoki datchiklar oʻzlari MQTT brokeriga xabar yuboradi, server esa faqat qabul qiladi — bu **push** (itarish). Minglab qurilmada ikkinchi usul tarmoqni ham, serverni ham ancha yengillashtiradi. Gʻoya bir xil: ishni "kim kimga qaraydi" tomondan agʻdarish.

### 3. Maʼlumot turi — xotira narxi

Suv monitoringida har bir datchik har daqiqada qiymat yuboradi: yil oxiriga kelib millionlab yozuv. Har bir qiymatni 8 baytli son yoki `double` sifatida saqlash odatiy holga aylangan. Lekin suv sathi santimetrda yoki Modbus registri 16 bitda keladi — 2 yoki 4 bayt yetadi. Kichik tur xotirani, disk joyini va eng muhimi oʻqish tezligini tejaydi. 20-kundagi Java'ning gʻalabasi shu qoidaning amaliy isboti: hisob oddiy boʻlsa, maʼlumot hajmi tezlikni belgilaydi.

---

## Xulosa

- **Savolni agʻdaring.** "Bu uyga kim keladi?" boʻluvchilarni izlaydi, "bu elf qayerga boradi?" esa oddiy qadam tashlaydi.
- **Cheksiz qidiruvga chegara toping.** N-elf N-uyning oʻziga 10·N olib keladi, demak `target / 10` dan nariga oʻtish shart emas.
- **Hisob oddiy boʻlsa, xotira tezlikni belgilaydi.** 32 bitli `int[]` bilan Java 64 bitli massivli Go va Rust'dan oʻzib ketdi.
- **Python'da ichki siklni kutubxonaga topshiring.** Algoritm bir xil, lekin ogʻir ish C tilida bajarilsa, vaqt keskin qisqaradi.

---

**Sizga savol:** tizimingizda millionlab yozuv saqlanadigan jadval yoki massiv bormi? Undagi sonlar uchun haqiqatan 8 bayt kerakmi yoki 2–4 bayt ham yetarlimi?

*Keyingi maqola — 21-kun: RPG doʻkoni va hamma variantni sinash qachon toʻgʻri muhandislik qarori.*
