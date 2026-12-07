---
title: "Eng arzon gʻalaba: sehrgar jangi va Dijkstra algoritmi"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 22
date: 2026-12-22
tags: [advent-of-code, algoritmlar, dijkstra, graf, holatlar-fazosi, ustuvor-navbat, python, go, rust, java]
---

# Eng arzon gʻalaba: sehrgar jangi va Dijkstra algoritmi

*Advent of Code 2015 · 22-kun: Wizard Simulator 20XX*

## Masala: qilich oʻrniga sehr

Bu safar qahramonimiz sehrgar. Uning qurol-yarogʻi yoʻq, faqat **mana** bor — sehr uchun sarflanadigan kuch. Oʻyinchi 50 HP (hayot ochkosi) va 500 mana bilan boshlaydi. Boss esa oʻz HP va zarbasi bilan keladi (ular input faylida beriladi).

Navbatlar almashinadi: avval oʻyinchi, keyin boss. Oʻyinchi har navbatda bitta sehr tanlashi **shart**. Sehrlar beshta:

| Sehr | Narx (mana) | Nima qiladi |
|---|--:|---|
| Magic Missile | 53 | darhol 4 zarar |
| Drain | 73 | 2 zarar, oʻyinchiga 2 HP |
| Shield | 113 | 6 navbat davomida zirh +7 |
| Poison | 173 | 6 navbat davomida har navbat bossga 3 zarar |
| Recharge | 229 | 5 navbat davomida har navbat +101 mana |

Oxirgi uchtasi — **taʼsirlar**: ular bir necha navbat ishlaydi. Bir taʼsir hali ishlayotgan boʻlsa, uni qayta qoʻyib boʻlmaydi. Mana yetmasa, oʻyinchi yutqazadi.

**1-qism:** bossni yengish uchun eng kamida qancha mana sarflash kerak?

**2-qism:** "qiyin rejim": oʻyinchi har navbati boshida qoʻshimcha 1 HP yoʻqotadi. Endi eng kam mana qancha?

Masaladagi kichik misollar (oʻyinchi 10 HP, 250 mana, boss zarbasi 8):

| Boss HP | Sehrlar ketma-ketligi | Jami mana |
|--:|---|--:|
| 13 | Poison → Magic Missile | 226 |
| 14 | Recharge → Shield → Drain → Poison → Magic Missile | 641 |

Repodagi kod ham aynan shu ikki narxni eng arzon deb topadi.

---

## Oddiy tilda

Toshkentdan Samarqandga borishingiz kerak, yoʻl haqini esa imkon qadar kam toʻlamoqchisiz. Yoʻlda koʻp shahar va bekat bor, har bir oraliq yoʻlning oʻz narxi bor. Barcha yoʻnalishlarni qogʻozga yozib, birma-bir hisoblash uzoq ish.

Aqlli usul bunday: doim **hozircha eng arzon yetib borilgan** joydan davom etasiz. Avval eng arzon bekatlarni tekshirasiz, qimmatlarini keyinga qoldirasiz. Samarqandga birinchi marta yetganingizda, bu albatta eng arzon yoʻl boʻladi. Chunki undan arzonroq barcha yoʻllarni allaqachon koʻrib chiqqansiz.

22-kunda "shahar" — oʻyinning bir lahzasi: oʻyinchining HP va manasi, bossning HP va qaysi taʼsirga necha navbat qolgani. "Yoʻl haqi" — tanlangan sehrning narxi. "Samarqand" — boss yiqilgan har qanday lahza.

---

## 1-qism: oʻyinni graf sifatida koʻrish

**Graf** — nuqtalar (tugunlar) va ularni bogʻlovchi chiziqlar (qirralar) toʻplami. Bu yerda tugun — oʻyin **holati**, qirra — sehr. Holatni bitta kortej bilan yozamiz:

```python
state = (hp, mana, boss, shield, poison, recharge)
```

Oxirgi uchtasi — taymerlar: har taʼsirga yana necha navbat qolgani. Taymer 0 boʻlsa, taʼsir ishlamayapti.

Bir navbat boshida nima boʻlishini alohida funksiya hisoblaydi:

```python
def tick(mana, boss, shield, poison, recharge):
    armor = 7 if shield else 0
    if poison:
        boss -= 3
    if recharge:
        mana += 101
    return armor, mana, boss, max(0, shield - 1), max(0, poison - 1), max(0, recharge - 1)
```

Taʼsirlar **ikkala** navbat boshida ishlaydi: oʻyinchinikida ham, bossnikida ham. Taymer shu paytda kamayadi. Shuning uchun oxirgi navbatida tugagan taʼsirni oʻyinchi oʻsha navbatning oʻzida yana qoʻya oladi. Bu masaladagi eng nozik qoida.

Endi qidiruvning oʻzi. Holatlar **ustuvor navbatda** (priority queue) turadi. Bu oddiy navbat emas: undan har doim eng kichik qiymatli element chiqadi. Bizda bu qiymat — hozirgacha sarflangan mana:

```python
queue = [(0, hp, mana, boss_hp, 0, 0, 0)]
seen = set()
while queue:
    spent, hp, mana, boss, shield, poison, recharge = heapq.heappop(queue)
    if boss <= 0:
        return spent
    state = (hp, mana, boss, shield, poison, recharge)
    if state in seen:
        continue
    seen.add(state)
    # ... oʻyinchi navbati, keyin har bir sehr uchun boss navbati
```

Bu **Dijkstra algoritmi**. Uning bitta vaʼdasi bor: navbatdan holatlar sarf boʻyicha oʻsib boruvchi tartibda chiqadi. Demak boss yiqilgan birinchi holat — eng arzon gʻalaba. Qolgan variantlarni oxirigacha oʻynash shart emas.

`seen` toʻplami — **koʻrilganlar roʻyxati**. Bir xil holatga ikkinchi marta kelinsa, bu yoʻl albatta qimmatroq (chunki arzonrogʻi navbatdan oldinroq chiqqan). Uni tashlab yuboramiz. `spent` kalitga kirmaydi, aynan shu sababli. Bu toʻplamsiz qidiruv bir xil holatlarni qayta-qayta ochib, portlab ketardi.

Sehr tanlashda uch xil cheklov tekshiriladi: mana yetadimi, taʼsir hali ishlayaptimi, boss oʻlmagan boʻlsa oʻyinchi uning zarbasidan keyin tirikmi. Boss zarbasi zirh bilan kamayadi, lekin kamida 1 boʻladi: `max(1, boss_damage - armor)`.

---

## 2-qism: har navbat 1 HP

Qiyin rejim uchun yangi algoritm kerak emas. Oʻyinchi navbati boshiga uch qator qoʻshiladi:

```python
if hard:
    hp -= 1
    if hp <= 0:
        continue
```

Qoidalar bir oz oʻzgardi, qidiruv esa oʻsha-oʻsha. Bu holatlar fazosi bilan ishlashning kuchli tomoni: masala shartini oʻzgartirish — faqat "bir qadam"ni oʻzgartirish. Endi oʻyinchi tezroq HP yoʻqotadi, shuning uchun 1-qismdagi baʼzi arzon yoʻllar oʻlim bilan tugaydi. Qidiruv ularni oʻzi tashlab yuboradi va keyingi arzonroq yoʻlni topadi. Shu sababli javob 1-qismdagidan kam boʻla olmaydi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Toʻrt yechim bir xil tuzilgan: holat, `tick`, ustuvor navbat va koʻrilganlar toʻplami. Farq navbatni qanday yasashda.

**Python** `heapq` modulidan foydalanadi. Kortejlar birinchi elementi boʻyicha solishtiriladi, shuning uchun `spent` ni boshiga qoʻyish kifoya.

**Go** standart kutubxonasida tayyor navbat turi yoʻq. `container/heap` faqat qoidani beradi, turini esa oʻzingiz yozasiz: `Len`, `Less`, `Swap`, `Push`, `Pop` — beshta metod. Bu Go yechimidagi eng uzun qism, algoritmning oʻzi emas.

**Rust** `BinaryHeap` doim **eng kattasini** chiqaradi. Eng kichigi kerak, shuning uchun holat `Reverse(...)` ichiga oʻraladi. Holatlarni solishtirish qoidasi `#[derive(Ord)]` bilan avtomatik yasaladi va maydonlar tartibida ishlaydi. Shuning uchun `spent` struct ichida birinchi turadi — kod izohida "tartib muhim" deb yozilgan.

**Java** `PriorityQueue` ga solishtirgich (comparator) beradi, holat esa `record`. Record uchun `equals` va `hashCode` avtomatik yoziladi, shuning uchun u `HashSet` ga kalit boʻlib bemalol tushadi. Kichik zaif joyi: zirh qiymati boss navbatida `tick` ichida emas, alohida qatorda hisoblanadi (`cast.shield() > 0 ? 7 : 0`). Qoida ikki joyda yashaydi, oʻzgarsa ikkalasini tuzatish kerak. Boshqa tillarda `tick` zirhni oʻzi qaytaradi.

Tezlik boʻyicha repodagi oʻlchov: Rust 8 ms, Go 10 ms, Python 57 ms, Java 128 ms (asosan JVM ishga tushishi). Holatlar soni bir necha mingta, shuning uchun hammasi bir zumda tugaydi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Xarita va tarmoq yoʻllari

Edsger Dijkstra bu algoritmni 1956-yilda oʻylab topgan va uch yil oʻtib chop etgan. U keyinroq buni "20 daqiqalik ixtiro" deb atagan: Amsterdamda qahvaxona terassasida, qalam-qogʻozsiz. Birinchi namoyishi ham sodda edi: Niderlandiya xaritasida Rotterdamdan Groningenga eng qisqa yoʻl. Bugun shu oilaga mansub usullar navigatsiya ilovalarida va internet marshrutlash protokollarida (masalan, OSPF) ishlaydi. Router har bir ulanishga "narx" beradi va paketlar uchun eng arzon yoʻlni hisoblaydi.

### 2. Darvozalarni boshqarish ketma-ketligi

Kanaldagi bir nechta darvoza (zatvor) bor, har birini ochish yoki yopish mumkin. Maqsad — pastdagi uchastkalarda kerakli suv sathiga erishish. Har bir buyruqning "narxi" bor: elektr, vaqt yoki isrof boʻlgan suv. Holat — darvozalar holati va sathlar, qirra — PLC ga yuboriladigan bitta Modbus buyrugʻi. "Kerakli sathga eng arzon buyruqlar ketma-ketligi qaysi?" — bu aynan 22-kundagi savol. Holatlar soni kichik boʻlsa, Dijkstra rejani toʻgʻridan-toʻgʻri topadi.

### 3. Robot va oʻyin rejalashtiruvchilari

Ombordagi robot, oʻyindagi raqib yoki avtomatik test generatori ham "holat → harakat → yangi holat" grafida yuradi. Koʻp hollarda Dijkstraning kengaytmasi **A\*** ishlatiladi. U qolgan yoʻlni taxmin qiluvchi funksiya qoʻshadi va kerakli tomonga tezroq yuradi. Asos esa oʻsha: eng arzon holatni birinchi ochish.

---

## Xulosa

- **Oʻyin ham graf.** Holat — tugun, harakat — qirra, narx — qirra ogʻirligi. "Eng kam mana" savoli "eng qisqa yoʻl" savoliga aylanadi.
- **Eng arzonini birinchi oching.** Ustuvor navbat tufayli Dijkstra topgan birinchi gʻalaba eng arzon gʻalaba boʻladi.
- **Koʻrilgan holatga qaytmang.** `seen` toʻplami qidiruvni portlashdan saqlaydi.
- **Qoidalar tartibini ehtiyot qiling.** Taʼsirlar ikkala navbat boshida ishlaydi — xatolarning koʻpi aynan shu yerda.

---

**Sizga savol:** ishingizda "eng arzon harakatlar ketma-ketligi" kerak boʻlgan jarayon bormi — qurilmani ishga tushirish, buyruqlar navbati yoki ish rejasi? Uni holatlar grafi sifatida chizib koʻrsangiz, nechta holat chiqadi?

*Keyingi maqola — 23-kun: ikki registrli kompyuter va Collatz ketma-ketligi.*
