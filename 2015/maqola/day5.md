---
title: "Yaxshi satr, yomon satr: regex qayerda yordam beradi, qayerda xavfli"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 5
date: 2026-12-05
tags: [advent-of-code, algoritmlar, regex, validatsiya, python, go, rust, java]
---

# Yaxshi satr, yomon satr: regex qayerda yordam beradi, qayerda xavfli

*Advent of Code 2015 · 5-kun: Doesn't He Have Intern-Elves For This?*

## Masala: elfning satrlar roʻyxati

Santada ming qatorli roʻyxat bor, har bir qatorda 16 ta kichik lotin harfidan iborat tasodifiy satr. Elflardan biri qaysi satr "yaxshi" (nice), qaysisi "yomon" (naughty) ekanini aniqlashi kerak.

**1-qism.** Satr yaxshi boʻlishi uchun uchala shart bajarilishi kerak:

1. kamida **uchta unli** harf bor (`a e i o u`);
2. kamida bir marta **ketma-ket ikki bir xil harf** bor (`xx`, `dd`);
3. `ab`, `cd`, `pq`, `xy` juftliklaridan **hech biri yoʻq**.

**2-qism.** Qoidalar butunlay almashadi:

1. qandaydir **ikki harfli juftlik satrda ikki marta** uchraydi va ikkalasi bir-birining ustiga tushmaydi (`xyxy` toʻgʻri, `aaa` notoʻgʻri);
2. **bir harf, orada bitta boshqa harf, keyin yana oʻsha harf** (`xyx`, `aaa`).

| Satr | 1-qism | Nega |
|---|:-:|---|
| `ugknbfddgicrmopn` | yaxshi | 3 unli, `dd`, taqiq yoʻq |
| `haegwjzuvuyypxyu` | yomon | `xy` bor |
| `dvszwmarrgswjxmb` | yomon | faqat bitta unli |

| Satr | 2-qism | Nega |
|---|:-:|---|
| `qjhvhtzxzqqjkmpb` | yaxshi | `qj` ikki marta, `zxz` |
| `aaa` | yomon | `aa` ikki marta bor, lekin ular bitta `a` ni boʻlishadi |
| `aaaa` | yaxshi | `aa` + `aa` ustma-ust emas, `aaa` ham bor |

---

## Oddiy tilda

Saytda roʻyxatdan oʻtayotganingizni eslang: «Parol kamida 8 belgi boʻlsin, bitta katta harf va bitta raqam boʻlsin». Har bir talab — alohida tekshiruv. Parol hammasidan oʻtsa, qabul qilinadi.

Elfning ishi aynan shu. Faqat sayt parolni tekshiradi, elf esa satrni. Masalaning asosiy saboqlari ham shu turdagi tekshiruvlarga tegishli: ularni qanday tartibli yozish va qaysi vositani tanlash.

---

## 1-qism: har bir qoida — alohida funksiya

Uchta qoidani bitta katta `if` ga tiqib yuborish mumkin. Lekin har birini alohida, nomi bor qatorga ajratish ancha yaxshi:

```python
VOWELS = set("aeiou")
FORBIDDEN = ("ab", "cd", "pq", "xy")

def is_nice_part1(s: str) -> bool:
    vowels = sum(1 for ch in s if ch in VOWELS)
    has_double = any(a == b for a, b in zip(s, s[1:]))
    has_forbidden = any(f in s for f in FORBIDDEN)
    return vowels >= 3 and has_double and not has_forbidden
```

`zip(s, s[1:])` — har bir harfni oʻzidan keyingisi bilan juftlab beradigan kichik hiyla. `"abba"` uchun u `(a,b), (b,b), (b,a)` juftliklarini beradi.

Natijani topish oddiy: yaxshi satrlarni sanash kifoya.

```python
def part1(text: str) -> int:
    return sum(is_nice_part1(line) for line in text.splitlines())
```

---

## 2-qism: regex bitta qatorda yechadi

2-qism qoidalarini **regex** (muntazam ifoda) bilan yozish juda qisqa chiqadi. Regex — matndan naqsh qidirish uchun maxsus kichik til.

```python
PAIR_TWICE = re.compile(r"([a-z]{2}).*\1")
REPEAT_GAP = re.compile(r"([a-z]).\1")
```

Ularni oʻqib chiqaylik:

- `([a-z]{2})` — istalgan ikki harfni "eslab qol";
- `.*` — keyin istalgan narsa;
- `\1` — "eslab qolgan narsang yana kelsin".

Mana shu `\1` **backreference** (orqaga havola) deyiladi. U regex'ga xotira beradi: "oldin nimani koʻrganingni esla va uni yana qidir".

`aaa` nega yomon? Regex birinchi `aa` ni eslab qoladi va qidiruvni ulardan **keyin** davom ettiradi. Qolgan narsa bitta `a`, ikkinchi `aa` uchun joy yoʻq. Shart talab qilgan "ustma-ust emas" qoidasi ana shunday oʻz-oʻzidan bajariladi.

<!-- animatsiya -->

---

## Kutilmagan muammo: Go va Rust buni qila olmaydi

Python va Java'da yuqoridagi ikki qatorlik regex ishlaydi. Yechimni Go'ga koʻchirganimda esa xato chiqdi: Go'ning `regexp` paketi `\1` ni umuman tanimaydi. Rust'ning `regex` kutubxonasi ham tanimaydi.

Bu kamchilik emas, **ongli tanlov.** Buning uchun regex qanday ishlashini bilish kerak.

Backreference'li regex keraklisini topish uchun "sinab koʻrish va orqaga qaytish" usulidan foydalanadi. Bitta yoʻlni sinaydi, chiqmasa orqaga qaytadi va boshqasini sinaydi. Oddiy holatlarda bu tez ishlaydi. Lekin maxsus tuzilgan satrda variantlar soni portlaydi va bitta tekshiruv soatlab davom etishi mumkin.

Go va Rust regex'lari boshqa usul bilan qurilgan va **har doim satr uzunligiga proporsional vaqtda** ishlaydi. Buning evaziga ular backreference'dan voz kechgan. Ular uchun kafolat qulaylikdan muhimroq.

Shuning uchun Go versiyasida qoidalar qoʻlda yozilgan:

```go
// juftlik i+2 dan keyin yana uchrasa, ular ustma-ust emas
for i := 0; i+1 < len(s); i++ {
    if strings.Contains(s[i+2:], s[i:i+2]) {
        pairTwice = true
        break
    }
}
// x?x: har bir harfni ikki pozitsiya oldingisi bilan solishtirish
for i := 2; i < len(s); i++ {
    if s[i] == s[i-2] {
        repeatGap = true
        break
    }
}
```

Uzunroq, lekin aniq: nima tekshirilayotgani koʻrinib turibdi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Bitta regex butun saytni toʻxtatgan

Yuqorida aytilgan "variantlar portlashi" faqat nazariyada qolgan xavf emas. 2016-yil 20-iyulda Stack Overflow sayti 34 daqiqaga ishdan chiqdi. Sabab — satr boshi va oxiridagi boʻsh joylarni tozalaydigan oddiy bir regex. Bir postda ketma-ket 20 mingga yaqin boʻsh joy bor edi va regex shu postni tekshirishga tiqilib, serverlar protsessorini band qilib qoʻydi. Xatodan keyin jamoa bu regex'ni oddiy satr funksiyasi bilan almashtirdi.

2019-yil 2-iyulda Cloudflare'da shunga oʻxshash voqea boʻldi. Firewall'ga qoʻshilgan yangi qoidadagi regex orqaga qaytishga berilib ketdi va dunyo boʻylab HTTP trafikni tashiydigan barcha protsessor yadrolarini band qilib qoʻydi. Cloudflare orqali ishlaydigan saytlar 27 daqiqa davomida 502 xato koʻrsatdi.

Bu xavf **ReDoS** (regex orqali xizmatni ishdan chiqarish) deb ataladi. Go va Rust'ning tanlovi aynan shundan himoya qiladi.

### 2. Validatsiya: form, telefon raqami, IMEI

Har bir backend'da kiruvchi maʼlumotni tekshiradigan joy bor: email, telefon raqami, qurilmaning seriya raqami. 5-kunning birinchi saboqi bu yerda ham ishlaydi. Har bir qoida alohida funksiya boʻlsa:

- qaysi qoida buzilganini foydalanuvchiga aniq aytish mumkin ("raqam 12 ta boʻlishi kerak");
- har bir qoidani alohida test qilish mumkin;
- yangi qoida qoʻshish mavjud kodni buzmaydi.

Bitta ulkan regex esa faqat "notoʻgʻri" deydi, sababini aytmaydi.

### 3. Regex qachon kerak, qachon kerak emas

Oddiy qoida chiqdi:

- **Regex** — naqsh qisqa, kirish sizning nazoratingizda va tushunarliroq boʻlsa.
- **Oddiy kod** — kirish foydalanuvchidan kelsa, naqsh murakkab boʻlsa yoki qoida buzilganda tushunarli xabar kerak boʻlsa.

---

## Xulosa

- **Murakkab shartni kichik boʻlaklarga boʻling.** Har bir qoida alohida qator boʻlsa, uni oʻqish ham, tekshirish ham oson.
- **Regex kuchli, lekin uning ham chegarasi bor.** Backreference qulay, lekin notoʻgʻri ishlatilsa, butun serverni toʻxtatib qoʻyishi mumkin.
- **Tilning cheklovi baʼzan foydali.** Go "buni qilolmayman" deydi, chunki "har doim tez ishlayman" degan vaʼdani buzmoqchi emas.

---

**Sizga savol:** loyihangizdagi eng uzun regex qaysi? Uni hozir oʻqib, nima qilishini 30 soniyada tushuntira olasizmi?

*Keyingi maqola — 6-kun: million chiroq, toʻrtburchaklar va «0 dan pastga tushmaydi» qoidasi.*
