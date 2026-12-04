---
title: "JSON ichida adashmaslik: sonlarni yigʻish va «qizil» obyektlar"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 12
date: 2026-12-12
tags: [advent-of-code, algoritmlar, json, rekursiya, parser, regex, python, go, rust, java, javascript]
---

# JSON ichida adashmaslik: sonlarni yigʻish va «qizil» obyektlar

*Advent of Code 2015 · 12-kun: JSAbacusFramework.io*

## Masala: elflarning buxgalteriyasi

Santaning buxgalter elflari hisobotni bitta katta **JSON** faylda saqlaydi. JSON — maʼlumotni matn koʻrinishida yozish formati. Unda toʻrt xil narsa bor: sonlar, satrlar (`"apple"`), massivlar (`[1,2,3]`) va obyektlar (`{"a":1,"b":2}`). Massiv va obyektlar bir-birining ichiga istalgan chuqurlikda joylashishi mumkin.

**1-qism:** fayldagi barcha sonlar yigʻindisi qancha?

| JSON | Yigʻindi |
|---|--:|
| `[1,2,3]` | 6 |
| `{"a":2,"b":4}` | 6 |
| `[[[3]]]` | 3 |
| `{"a":{"b":4},"c":-1}` | 3 |
| `[-1,{"a":1}]` | 0 |
| `[]` va `{}` | 0 |

**2-qism:** biror obyektning qiymatlaridan biri `"red"` boʻlsa, shu obyekt va uning **ichidagi hamma narsa** hisobga olinmaydi. Qoida faqat obyektlarga tegishli, massivlarga emas.

| JSON | Yigʻindi |
|---|--:|
| `[1,{"c":"red","b":2},3]` | 4 |
| `{"d":"red","e":[1,2,3,4],"f":5}` | 0 |
| `[1,"red",5]` | 6 |

---

## Oddiy tilda

Ombordagi qutilarni tasavvur qiling. Katta quti ichida kichikroq qutilar, ular ichida yana qutilar, eng ichkarida esa tangalar. Vazifa: barcha tangalarni sanash.

1-qism uchun qutilarni ochish shart emas: hammasini agʻdarib, tushgan tangalarni sanash kifoya. 2-qismda esa ichida qizil yorliq bor qutini **ochmasdan** chetga qoʻyish kerak, ichidagi qutilar bilan birga. Buning uchun endi qaysi tanga qaysi qutida ekanini bilish kerak. Agʻdarish usuli yaramaydi, qutilarni birma-bir ochib koʻrish kerak.

---

## 1-qism: tuzilmani bilmasdan

Sonlar qayerda turganining ahamiyati yoʻq. Shuning uchun JSON'ni oddiy matn deb, undan barcha sonlarni **regex** bilan ajratib olish yetarli:

```python
import re

def part1(text: str):
    return sum(int(n) for n in re.findall(r"-?\d+", text))
```

`\d+` — bir yoki bir nechta raqam. `-?` — oldida minus boʻlishi mumkin. Minusni unutish eng koʻp uchraydigan xato: `\d+` oʻzi `-1` ni `1` deb oladi va yigʻindi notoʻgʻri chiqadi.

---

## 2-qism: daraxtni aylanib chiqish

Endi "bu son qaysi obyekt ichida?" degan savol bor. Matn yetmaydi, tuzilma kerak. Python'dagi `json.loads` matnni lugʻat va roʻyxatlardan iborat **daraxt**ga aylantiradi. Keyin uni **rekursiya** bilan aylanamiz: funksiya har bir tugun uchun oʻzini oʻzi chaqiradi.

```python
import json

def total(node) -> int:
    if isinstance(node, int):
        return node
    if isinstance(node, list):
        return sum(total(x) for x in node)
    if isinstance(node, dict):
        if "red" in node.values():       # qizil yorliqli quti
            return 0
        return sum(total(v) for v in node.values())
    return 0                             # satrlar

def part2(text: str):
    return total(json.loads(text))
```

`isinstance(node, list)` — "bu tugun roʻyxatmi?" degan savol. Har bir turi uchun bitta qoida: son oʻzini qaytaradi, roʻyxat ichidagilarning yigʻindisini, obyekt esa yo 0 ni, yo qiymatlarining yigʻindisini.

Eʼtibor bering: `"red"` faqat **qiymatlar** ichidan qidiriladi (`node.values()`). Kalit `"red"` boʻlsa, obyekt tashlanmaydi. Massiv ichidagi `"red"` ham hech narsaga taʼsir qilmaydi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Bu kunda tillar orasidagi eng katta farq algoritmda emas, **standart kutubxonada**.

**Python** va **Go**'da JSON oʻquvchi tayyor. Go'da `switch v := node.(type)` har bir tur uchun alohida tarmoq beradi. Bitta nozik joy bor: Go'ning `encoding/json` paketi hamma sonni `float64` qilib oʻqiydi. Bu input uchun yetarli, lekin juda katta butun sonlarda aniqlik yoʻqolishi mumkin.

**Rust**'ning standart kutubxonasida JSON yoʻq (keng tarqalgan `serde` tashqi kutubxona). **Java** versiyasi ham kutubxonasiz yozilgan. Shuning uchun ikkalasida kichik qoʻlda yozilgan oʻquvchi bor: `pos` koʻrsatkichi matn boʻylab yuradi va har bir belgi turi (`{`, `[`, `"`, raqam) oʻz funksiyasiga boradi.

Bu oʻquvchining bitta muhim qoidasi bor: obyekt ichida `"red"` topilsa ham, uni **`}` gacha oxirigacha oʻqish shart**. Erta chiqib ketsa, `pos` obyekt oʻrtasida qolib ketadi va qolgan matn notoʻgʻri oʻqiladi. Shuning uchun kod `red = true` deb belgilaydi, oʻqishni davom ettiradi va faqat oxirida yigʻindini tashlaydi. Python va Go bu muammoga duch kelmaydi: ular butun daraxtni avval xotiraga olgan.

Java'ning qoʻlda yozilgan oʻquvchisi boʻshliqlarni (probel, yangi qator) oʻtkazib yubormaydi. Masala fayli bir qatorda va boʻshliqsiz, shuning uchun ishlaydi. Chiroyli formatlangan JSON'da esa yiqiladi.

**JavaScript** versiyasi eng ixcham va eng ayyor. `JSON.parse` ning ikkinchi argumenti — **reviver** funksiyasi — har bir obyektni oʻqish paytida koʻrib chiqadi. Qiymatlarida `"red"` bor obyektni u boʻsh `{}` bilan almashtiradi. Keyin natija yana matnga aylantiriladi va 1-qismdagi regex bilan sonlar yigʻiladi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. API javoblarini oʻqish

Tashqi API'dan kelgan javob koʻpincha chuqur ichma-ich: `data.items[3].meta.price`. "Barcha buyurtmalar summasi" yoki "hamma xatolar soni" kerak boʻlsa, 12-kundagi rekursiv funksiya ayni oʻsha ishni qiladi. 2-qismdagi qoida ham hayotda bor: `"status": "cancelled"` boʻlgan buyurtmani ichidagi barcha mahsulotlari bilan hisobdan chiqarish.

### 2. MQTT xabarlari va tozalash

IoT qurilmalar MQTT orqali JSON yuboradi. Baʼzan qurilma xato holatda boʻlsa, xabarda `"state": "fault"` kabi belgi keladi va shu xabardagi barcha oʻlchovlar ishonchsiz boʻladi. Ularni hisobotdan chiqarish — "red" obyektni tashlashning aynan oʻzi. Belgi obyektning qiymatlarida tekshiriladi, ichidagi maʼlumot esa butunlay chetga qoʻyiladi.

### 3. Regex qachon yetadi, qachon yetmaydi

1-qism koʻrsatdiki, baʼzan tuzilmani tushunmasdan ham natijaga erishish mumkin. Loglardan barcha xato kodlarini sanash uchun regex yetarli. Lekin savol "qaysi obyekt ichida" degan maʼnoga borishi bilan regex yetmay qoladi. JSON, HTML yoki XML'ni regex bilan "tahlil qilish" urinishlari odatda birinchi kutilmagan ichma-ich holatda buziladi. Tuzilma kerak boʻlsa, haqiqiy parser ishlating.

---

## Xulosa

- **Savolga qarab vosita tanlang.** "Hamma sonlar" uchun regex yetadi, "qaysi obyekt ichida" uchun parser kerak.
- **Ichma-ich tuzilmani rekursiya bilan aylaning.** Har bir tur uchun bitta qoida yozing, qolganini rekursiya bajaradi.
- **Qoʻlda yozilgan parser intizom talab qiladi.** Natija keraksiz boʻlsa ham, obyektni oxirigacha oʻqish shart.
- **Minus belgisini unutmang.** `\d+` va `-?\d+` orasidagi farq — notoʻgʻri va toʻgʻri javob orasidagi farq.

---

**Sizga savol:** loyihangizda JSON'dan maʼlumotni regex yoki `split` bilan "sugʻurib oladigan" joy bormi? U qaysi kirish maʼlumotida buziladi?

*Keyingi maqola — 13-kun: davra stoli, baxt ballari va eng yaxshi oʻtirish tartibi.*
