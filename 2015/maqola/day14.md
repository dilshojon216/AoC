---
title: "Bugʻular poygasi: qachon formula yetadi, qachon soniyama-soniya sanash kerak"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 14
date: 2026-12-14
tags: [advent-of-code, algoritmlar, simulyatsiya, formula, davriylik, iot, lorawan, python, go, rust, java]
---

# Bugʻular poygasi: qachon formula yetadi, qachon soniyama-soniya sanash kerak

*Advent of Code 2015 · 14-kun: Reindeer Olympics*

## Masala: bugʻular olimpiadasi

Santaning bugʻulari har yili poyga oʻtkazadi. Har bir bugʻuning oʻz ritmi bor: maʼlum tezlikda maʼlum soniya uchadi, keyin maʼlum soniya dam oladi. Keyin yana uchadi, yana dam oladi va bu poyga oxirigacha takrorlanadi.

Masaladagi misolda ikki bugʻu bor:

| Bugʻu | Tezlik | Uchadi | Dam oladi | Toʻliq sikl |
|---|--:|--:|--:|--:|
| Comet | 14 km/s | 10 s | 127 s | 137 s |
| Dancer | 16 km/s | 11 s | 162 s | 173 s |

Dancer tezroq va uzoqroq uchadi, lekin dam olishi ham uzoqroq. Poyga davomida kim oldinda ekani almashib turadi:

| Soniya | Comet | Dancer | Nima boʻldi |
|--:|--:|--:|---|
| 1 | 14 | 16 | ikkalasi ham uchmoqda |
| 10 | 140 | 160 | Comet dam olishga tushdi |
| 11 | 140 | 176 | Dancer ham dam olmoqda |
| 138 | 154 | 176 | Comet yana uchdi |
| 147 | 280 | 176 | Comet oldinga oʻtdi |
| 185 | 280 | 352 | Dancer qaytib oldinga chiqdi |
| 1000 | **1120** | 1056 | Comet gʻolib |

**1-qism:** poyga 2503 soniya davom etadi. Eng uzoqqa uchgan bugʻu necha km bosib oʻtadi? Misolda, 1000 soniyalik poygada, javob 1120.

**2-qism:** Santa qoidani oʻzgartiradi. Endi **har soniya oxirida** oldinda turgan bugʻu 1 ochko oladi. Bir nechta bugʻu teng boʻlsa, hammasi ochko oladi. Poyga oxirida eng koʻp ochko qancha? Misolda Dancer 689 ochko bilan yutadi, Comet esa 312 ochko oladi.

---

## Oddiy tilda

Ikki xil savolni solishtiraylik.

Birinchisi: "Futbol oʻyini qanday hisob bilan tugadi?" Buning uchun oxirgi daqiqaga qarash kifoya. Yarim soatlik yozuvni koʻrish shart emas.

Ikkinchisi: "Oʻyinning necha daqiqasida qaysi jamoa oldinda boʻlgan?" Bunga oxirgi hisob javob bermaydi. 2:1 hisobi bilan tugagan oʻyinda gʻolib 80 daqiqa yutqazib turgan boʻlishi ham mumkin. Javob uchun butun oʻyinni daqiqama-daqiqa kuzatish kerak.

14-kunning ikki qismi aynan shu ikki savol. Birinchisiga **formula** bilan javob beriladi: jadvalni bilsangiz, poyganing oxirida kim qayerda ekanini darrov hisoblaysiz. Ikkinchisi uchun esa **simulyatsiya** kerak: poygani soniyama-soniya "qayta oʻynab" chiqish.

---

## 1-qism: yopiq formula

Bugʻuning harakati **davriy**: bir xil sikl qayta-qayta takrorlanadi. Comet uchun sikl 10 + 127 = 137 soniya. `t` soniyani shu sikllarga boʻlamiz:

- nechta **toʻliq sikl** sigʻdi — har birida bugʻu toʻliq `fly` soniya uchgan;
- oxirida **qancha soniya qoldi** — ularning bir qismida uchgan boʻlishi mumkin, lekin `fly` dan koʻp emas.

```python
def distance(speed, fly, rest, t):
    full_cycles, left = divmod(t, fly + rest)
    return (full_cycles * fly + min(left, fly)) * speed
```

`divmod(a, b)` ikki sonni bir yoʻla qaytaradi: butun boʻlinma va qoldiq. `min(left, fly)` esa "qolgan vaqt uchish vaqtidan oshsa, bugʻu baribir faqat `fly` soniya uchgan" degan qoida.

Qoʻlda tekshirib koʻramiz. 1000 soniyada:

- **Comet:** 1000 = 7 × 137 + 41. Toʻliq sikllarda 7 × 10 = 70 soniya uchgan. Qolgan 41 soniyadan faqat 10 tasida uchgan. Jami 80 soniya × 14 km/s = **1120 km**.
- **Dancer:** 1000 = 5 × 173 + 135. Toʻliq sikllarda 5 × 11 = 55 soniya. Qolgan 135 soniyadan 11 tasida uchgan. Jami 66 soniya × 16 km/s = **1056 km**.

Bunday ifoda **yopiq formula** deyiladi: javob `t` dan toʻgʻridan-toʻgʻri chiqadi, oraliq qadamlarni hisoblash shart emas. Poyga 2503 soniya boʻladimi yoki milliard soniya — hisob bir xil tez. 1-qismning oʻzi esa oddiy:

```python
def part1(text, t=2503):
    return max(distance(s, f, r, t) for _, s, f, r in parse(text))
```

---

## 2-qism: nega formula endi yetmaydi

Ochko "hozir kim oldinda?" degan savolga bogʻliq. Oldindagi bugʻu esa yuqoridagi jadvalda koʻringanidek bir necha marta almashadi. Poyga oxiridagi holatdan kim necha soniya oldinda boʻlganini bilib boʻlmaydi. Shuning uchun har bir soniyani alohida koʻrib chiqamiz:

```python
def part2(text, t=2503):
    herd = parse(text)
    points = [0] * len(herd)
    for sec in range(1, t + 1):
        dists = [distance(s, f, r, sec) for _, s, f, r in herd]
        lead = max(dists)
        for i, d in enumerate(dists):
            if d == lead:              # teng peshqadamlar hammasi ochko oladi
                points[i] += 1
    return max(points)
```

Eʼtibor bering: simulyatsiya ichida ham 1-qismdagi `distance` formulasi ishlatiladi. Har soniyada masofani "nol"dan hisoblash isrofdek koʻrinadi. Lekin bu bir qator kod, xato qilish imkoniyati kam va 2503 soniya × 9 bugʻu ≈ 22 500 chaqiruv bir zumda tugaydi. Boshqa yoʻl ham bor: har soniyada uchayotgan bugʻularning masofasiga `speed` qoʻshib borish. U tezroq, lekin "hozir uchyaptimi yoki dam olyaptimi" holatini alohida kuzatishni talab qiladi.

### Ikki tuzoq

**Durang.** "Eng uzoqdagi bugʻu" deganda bitta indeks qaytaradigan funksiya (`argmax`) bu yerda xato javob beradi. Avval eng katta masofa `lead` topiladi, keyin unga teng boʻlgan **har bir** bugʻu ochko oladi. Misolda shunday holat bir marta boʻladi: 521-soniyada ikkalasi ham 560 km da. Shuning uchun ochkolar yigʻindisi 312 + 689 = 1001, yaʼni poyga soniyalaridan bittaga koʻp.

**Birinchi soniya.** Ochko "har soniya oxirida" beriladi. Sikl `range(1, t + 1)`, yaʼni 1 dan `t` gacha. Agar 0 dan boshlasak, 0-soniyada hamma 0 km da turadi va hamma "peshqadam" boʻlib, bittadan ortiqcha ochko oladi. Bunday bittaga adashish **off-by-one** xatosi deyiladi va u eng koʻp uchraydigan xatolardan biri.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Bu kunda toʻrttala til deyarli bir xil tuzilgan: bitta `distance` formulasi va uning ustiga qurilgan simulyatsiya. Farqlar mayda, lekin ibratli.

**Oʻqish.** Python, Go va Java regex ishlatadi. **Rust** esa qatorni boʻshliqlar boʻyicha soʻzlarga boʻladi va 3-, 6- va 13-soʻzni oladi. `w.get(3)?` yozuvidagi `?` belgisi "soʻz topilmasa yoki son boʻlmasa, bu qatorni tashla" degani. Format qatʼiy boʻlganda bu regex'dan soddaroq va tashqi kutubxona talab qilmaydi.

**Java** bugʻuni `record Reindeer(...)` bilan ifodalaydi. Bu maʼlumot saqlash uchun moʻljallangan qisqa sinf: konstruktor va getter'lar avtomatik yaratiladi. **Go** esa `dist` massivini sikldan oldin bir marta yaratadi va har soniyada qayta toʻldiradi. Python har soniyada yangi roʻyxat yasaydi. Bu yerda farq sezilmaydi, lekin katta simulyatsiyalarda xotirani qayta ishlatish muhim boʻladi.

**Son turlari** — eng muhim farq. Yuqorida "milliard soniya ham bir xil tez" dedik. Tezlik toʻgʻri, lekin natija sigʻadimi? Java'da masofa `int` (taxminan 2,1 milliardgacha), Rust'da `u32` (taxminan 4,3 milliardgacha). Milliard soniyalik poygada bugʻu oʻn milliardlab km uchishi mumkin va bu sonlar sigʻmaydi. Java jim ravishda notoʻgʻri son beradi. Rust esa debug yigʻmada dasturni toʻxtatadi (panic), release yigʻmada esa xuddi Java kabi aylanib ketadi. Python'da butun sonlar chegarasiz, Go'da `int` 64 bitlik, shuning uchun ularda bu muammo yoʻq. 2503 soniya uchun hammasi yetarli, lekin formula ishlatsangiz, natija turini ham oʻylang.

Tezlik: repodagi oʻlchovda Rust va Go 7 ms, Python 39 ms, Java 78 ms. Java'ning vaqti asosan JVM ishga tushishiga ketadi, hisobning oʻzi juda kichik.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Datchikning ish sikli va batareya

Suv sathi datchigi ham bugʻuga oʻxshaydi. U uygʻonadi, oʻlchaydi, maʼlumot yuboradi, keyin uzoq uxlaydi. Bu ritm **duty cycle** — "ish sikli" deyiladi. "Bir yilda qurilma necha soniya faol boʻladi?" degan savol 1-qismdagi formulaning aynan oʻzi:

```python
def active_seconds(active, sleep, t):
    full, left = divmod(t, active + sleep)
    return full * active + min(left, active)
```

Taxminiy misol: qurilma har 15 daqiqada (900 s) 2 soniya uygʻonadi va bu vaqtda 40 mA oladi. Qolgan 898 soniyada 0,01 mA oladi. Oʻrtacha tok (2 × 40 + 898 × 0,01) / 900 ≈ 0,099 mA. 2400 mAh batareya bu bilan taxminan 24 000 soat, yaʼni 2,7 yil atrofida ishlaydi. Raqamlar shartli, lekin hisob usuli real. U shuni ham koʻrsatadi: uyqudagi kichik tok ham yil davomida sezilarli ulush oladi.

Bu hisobni simulyatsiya bilan qilish ham mumkin: yilning har bir soniyasini aylanib chiqish. Lekin formula oddiyroq, tezroq va hisobotga "qanday hisoblandi" deb yozib qoʻyish oson.

### 2. LoRaWAN: qonun bilan belgilangan dam olish

Bugʻular dam olishga majbur. LoRaWAN qurilmalari ham. Yevropaning 868 MHz diapazonida radio uzatish vaqti **ETSI EN 300 220** standarti bilan cheklangan. Koʻp kichik diapazonlarda chegara 1%: qurilma har 100 soniyadan faqat 1 soniyasida efirda boʻla oladi, yaʼni soatiga 36 soniya. Baʼzi kichik diapazonlarda chegara 0,1%, bittasida esa 10%. The Things Network kabi ochiq tarmoqlar bundan ham qatʼiyroq "adolatli foydalanish" qoidasini qoʻyadi: qurilma uchun kuniga 30 soniya uplink efir vaqti.

Bu yerda ham ikki xil savol bor. "Qurilma har 10 daqiqada 1,5 soniyalik paket yuborsa, chegaradan oshadimi?" — bu formula savoli: 1,5 / 600 = 0,25%, yaʼni chegara ichida. "Tarmoq serveri har lahzada qaysi qurilma limitga yaqinlashganini bilishi kerak" — bu esa simulyatsiya savoli. Server har bir uzatishni vaqt boʻyicha qayd qiladi va soʻnggi oyna ichidagi yigʻindini kuzatadi. Oxirgi holatga emas, butun tarixga qaraydi, xuddi 2-qismdagi ochkolar kabi.

Eslatma: boshqa mintaqalarda qoidalar boshqacha. Qurilmani qaysi davlatda ishlatsangiz, oʻsha joyning chastota rejasini alohida tekshiring.

### 3. Reyting jadvali va duranglar

2-qismdagi ochko tizimini real tizimda Redis'ning **sorted set** tuzilmasi bilan qurish qulay. `ZINCRBY leaderboard 1 dancer` har soniyada peshqadamga ochko qoʻshadi, `ZREVRANGE` esa eng yuqoridagilarni beradi. Lekin bu yerda ham 14-kundagi tuzoq bor. `ZREVRANGE leaderboard 0 0` faqat bitta elementni qaytaradi, hatto ikkitasi teng boʻlsa ham. Agar bir nechta gʻolib boʻlishi mumkin boʻlsa, avval eng katta ochkoni oling, keyin `ZRANGEBYSCORE` bilan shu ochkoga ega boʻlganlarning hammasini toping.

IoT dashboard'larida ham shunday: "bu hafta qaysi shlyuz eng koʻp paket qabul qildi?" Ikki shlyuz teng boʻlsa, ulardan birini tasodifan koʻrsatish hisobotni jim ravishda buzadi.

---

## Xulosa

- **Davriy jarayonni formula bilan hisoblang.** Toʻliq sikllar + oxirgi chala sikl — vaqt qancha katta boʻlsa ham bir xil tez.
- **Javob tarixga bogʻliq boʻlsa, simulyatsiya qiling.** "Kim qancha vaqt oldinda boʻldi" degan savolga oxirgi holat javob bermaydi.
- **Durangni oldindan oʻylang.** Bitta gʻolib qaytaradigan funksiya teng holatda jim xato beradi.
- **Formula tez, lekin son turi chegaralangan.** Natija `int` ga sigʻadimi, buni ham tekshiring.

---

**Sizga savol:** qurilmalaringizdagi batareya muddatini qanday hisoblaysiz — formula bilanmi yoki real oʻlchovlar asosidami? Ikkalasi bir-biriga qanchalik mos keladi?

*Keyingi maqola — 15-kun: 100 qoshiqni boʻlishning barcha usullari va eng mazali retsept.*
