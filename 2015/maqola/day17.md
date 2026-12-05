---
title: "Olamizmi yoki yoʻqmi: idishlar, rekursiya va ryukzak masalasi"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 17
date: 2026-12-17
tags: [advent-of-code, algoritmlar, rekursiya, subset-sum, knapsack, dinamik-dasturlash, python, go, rust, java]
---

# Olamizmi yoki yoʻqmi: idishlar, rekursiya va ryukzak masalasi

*Advent of Code 2015 · 17-kun: No Such Thing as Too Much*

## Masala: 150 litr ichimlik

Elflar bayram uchun 150 litr ichimlik tayyorlashdi. Uni muzlatkichga joylash uchun har xil hajmdagi idishlar bor. Qoida qatʼiy: tanlangan har bir idish **toʻla-toʻkis** toʻldirilishi kerak va ichimlik aynan tugashi kerak.

Masaladagi misolda idishlar 20, 15, 10, 5 va 5 litrlik, ichimlik esa 25 litr. Toʻgʻri keladigan tanlovlar:

| Tanlov | Idishlar soni |
|---|--:|
| 15 + 10 | 2 |
| 20 + 5 (birinchi beshlik) | 2 |
| 20 + 5 (ikkinchi beshlik) | 2 |
| 15 + 5 + 5 | 3 |

**1-qism:** nechta usul bor? Misolda — 4.

**2-qism:** eng kam idish ishlatiladigan usullar nechta? Misolda eng kami 2 ta idish va bunday usullar 3 ta.

Eʼtibor bering: ikki beshlitrlik idish bir xil hajmli, lekin ular **har xil idish**. Shuning uchun "20 + 5" ikki marta sanaladi.

---

## Oddiy tilda

Bozordagi eski pallali tarozini eslang. Bir pallaga 25 kg kartoshka qoʻyildi, ikkinchisiga toshlar qoʻyish kerak. Qoʻlingizda 20, 15, 10, 5 va 5 kilogrammlik toshlar bor. Tarozi aynan muvozanatga kelishi uchun qaysilarini qoʻyasiz?

Har bir tosh uchun bitta oddiy savol: **"buni qoʻyamanmi yoki yoʻq?"** Besh tosh — besh savol, har biriga ikki javob. Demak jami 2 × 2 × 2 × 2 × 2 = 32 ta variant. Ulardan faqat 4 tasi aynan 25 kg beradi. 17-kun shu 32 ta variantni tartib bilan, hech birini oʻtkazib yubormasdan koʻrib chiqadi.

---

## 1-qism: "olamiz yoki olmaymiz" rekursiyasi

Funksiya ikki narsani biladi: qaysi idishga kelib turibmiz (`i`) va qancha litr qoldi (`left`):

```python
def count(sizes, i, left):
    if left == 0:
        return 1                      # aynan toʻldi: bitta usul topildi
    if left < 0 or i == len(sizes):
        return 0                      # oshib ketdi yoki idish qolmadi
    return (count(sizes, i + 1, left - sizes[i])   # bu idishni olamiz
            + count(sizes, i + 1, left))           # bu idishni olmaymiz
```

**Rekursiya** — funksiya oʻzini oʻzi kichikroq masala bilan chaqirishi. Bu yerda har bir chaqiruv ikki yoʻlga ajraladi, xuddi daraxt shoxlari kabi. Yuqoridagi ikki `if` — **toʻxtash shartlari**. Ularsiz rekursiya cheksiz davom etardi.

Ikkinchi `if` dagi `left < 0` muhim tejamkorlik beradi. Ichimlik allaqachon oshib ketgan boʻlsa, qolgan idishlarni koʻrib chiqishning maʼnosi yoʻq: shoxni darhol kesamiz. Bu **kesish** (pruning) deyiladi. 20 ta idishda jami 2²⁰ = 1 048 576 ta toʻplam bor, lekin kesish tufayli ularning katta qismiga yetib borilmaydi.

Bir xil hajmli idishlar haqida alohida oʻylash shart emas. Rekursiya idishlarni hajmi boʻyicha emas, **oʻrni** (`i`) boʻyicha tanlaydi. Shuning uchun ikki beshlik oʻz-oʻzidan alohida sanaladi.

---

## 2-qism: nechta idish ishlatildi?

Qidiruvni qaytadan yozish kerak emas. Rekursiyaga bitta parametr qoʻshamiz — `used`, yaʼni hozirgacha nechta idish olingani. Har bir topilgan usul `ways[used]` ga yoziladi:

```python
def count_by_size(sizes, i, left, used, ways):
    if left == 0:
        ways[used] += 1
        return
    if left < 0 or i == len(sizes):
        return
    count_by_size(sizes, i + 1, left - sizes[i], used + 1, ways)
    count_by_size(sizes, i + 1, left, used, ways)
```

Misolda `ways = [0, 0, 3, 1, 0, 0]`: 2 ta idish bilan 3 usul, 3 ta idish bilan 1 usul. Javob — birinchi noldan farqli qiymat, yaʼni 3. Qiziq tomoni: `ways` ning yigʻindisi (3 + 1 = 4) 1-qism javobining oʻzi. Bitta qidiruv ikkala savolga javob beradi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Python**, **Go** va **Java** deyarli bir xil yozilgan: `i` indeksi, `left` qoldigʻi va ikkita rekursiv chaqiruv.

**Rust** indeks oʻrniga **slice** (massivning boʻlagi) ishlatadi. `sizes.split_first()` massivni "birinchi element" va "qolgan qism"ga ajratadi. `match` esa toʻxtash shartlarini bitta jadval kabi yozadi:

```rust
match (left, sizes.split_first()) {
    (0, _) => 1,
    (l, _) if l < 0 => 0,
    (_, None) => 0,
    (l, Some((&first, rest))) => count(rest, l - first) + count(rest, l),
}
```

Har bir qator — bitta holat. Qaysi holat qaysi javobni berishi bir qarashda koʻrinadi.

Hamma tillarda bitta kichik isrof bor: 1-qism va 2-qism alohida qidiruv qiladi, holbuki `ways` yigʻindisi 1-qism javobini ham beradi. 20 ta idishda bu sezilmaydi: repodagi oʻlchovda kun Rust'da 5 ms, Go'da 6 ms, Python'da 40 ms, Java'da 87 ms (asosan JVM ishga tushishi). Java versiyasining bu kunda alohida zaif joyi yoʻq: u Python bilan qatorma-qator bir xil, farq faqat ishga tushish vaqtida.

Idishlar koʻp boʻlsa, boshqa usul kerak boʻladi — **dinamik dasturlash**. Har bir hajm uchun "shu hajmni necha usulda yigʻish mumkin" jadvalini tutamiz:

```python
def count_dp(sizes, total):
    ways = [1] + [0] * total          # 0 litrni yigʻish — bitta usul (hech narsa olmaslik)
    for s in sizes:
        for v in range(total, s - 1, -1):
            ways[v] += ways[v - s]
    return ways[total]
```

Bu `idishlar soni × 150` qadam oladi, 2²⁰ emas. Misolda ham javob 4. Ichki sikl teskari yuradi, shunda har bir idish faqat bir marta ishlatiladi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Subset sum va ryukzak masalasi

"Berilgan sonlardan qaysilari aynan kerakli yigʻindini beradi?" — bu **subset sum** masalasi. Uning qarindoshi — **ryukzak** (knapsack) masalasi: sigʻimi cheklangan sumkaga eng qimmatli narsalarni joylash. Richard Karp 1972-yilgi "Reducibility Among Combinatorial Problems" maqolasida 21 ta NP-toʻliq masalani koʻrsatgan va ryukzak ular orasida. Oddiy tilda bu shuni anglatadi: umumiy holat uchun tez algoritm maʼlum emas. Lekin yigʻindi kichik boʻlsa, yuqoridagi dinamik dasturlash yaxshi ishlaydi, elementlar kam boʻlsa — 17-kundagi rekursiya.

### 2. Byudjet taqsimoti

Boʻlimga yil uchun maʼlum byudjet ajratildi va bir nechta loyiha taklif qilindi, har birining oʻz narxi bor. "Qaysi loyihalarni olsak, byudjet aynan yoki deyarli toʻliq ishlatiladi?" Har bir loyiha uchun savol oʻsha-oʻsha: olamizmi yoki yoʻq. 2-qismdagi gʻoya ham bu yerda kerak: bir xil summaga yetadigan variantlardan eng kam loyihali variant boshqaruv uchun soddaroq.

### 3. Kichik paketga maʼlumot joylash

LoRaWAN qurilmasining bitta paketiga sigʻadigan baytlar soni cheklangan. Datchikda esa koʻp oʻlchov bor: suv sathi, harorat, batareya, signal kuchi, har biri oʻz hajmida. Qaysilarini shu paketga joylash, qolganlarini keyingisiga qoldirish kerak? Bu ham "olamizmi yoki yoʻq" tanlovi. Oʻlchovlar 5–10 ta boʻlsa, barcha variantlarni sinab koʻrish bir lahzalik ish. Muhimlik darajasi ham qoʻshilsa, bu toʻliq ryukzak masalasiga aylanadi.

---

## Xulosa

- **Har bir element uchun ikki tanlov — olamiz yoki olmaymiz.** Bu rekursiya barcha toʻplamlarni hech birini oʻtkazib yubormasdan koʻrib chiqadi.
- **Oshib ketgan shoxni darhol kesing.** `left < 0` sharti ishni bir necha barobar qisqartiradi.
- **Bir qidiruvdan bir nechta javob oling.** `ways[used]` ham 2-qismni, ham yigʻindisi bilan 1-qismni beradi.
- **Element koʻp, yigʻindi kichik boʻlsa — dinamik dasturlash.** Jadval 2ⁿ oʻrniga `n × yigʻindi` qadam oladi.

---

**Sizga savol:** ishingizda "shu cheklovga sigʻadigan eng yaxshi toʻplamni tanlash" kerak boʻlgan joy bormi? Uni hozir qanday hal qilyapsiz — qoʻlda, qoida bilan yoki algoritm bilan?

*Keyingi maqola — 18-kun: chiroqlar toʻri va Hayot oʻyini.*
