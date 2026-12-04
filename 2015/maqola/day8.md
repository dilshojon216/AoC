---
title: "Teskari chiziq, qoʻshtirnoq va SQL injection: belgi qachon belgi emas"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 8
date: 2026-12-08
tags: [advent-of-code, algoritmlar, satrlar, escape, xavfsizlik, sql-injection, python, go, rust, java, javascript]
---

# Teskari chiziq, qoʻshtirnoq va SQL injection: belgi qachon belgi emas

*Advent of Code 2015 · 8-kun: Matchsticks*

## Masala: Santaning raqamli roʻyxati

Santa roʻyxatni endi qogʻozda emas, faylda saqlaydi. Har bir qator — qoʻshtirnoq ichidagi satr, xuddi dastur kodidagidek. Muammo shundaki, ichida maxsus belgilar ham bor va ular **escape** qilingan. Escape — belgini oʻzi emas, uni bildiruvchi kichik "kod" bilan yozish degani. Bu faylda uch xil kod uchraydi:

- `\\` — bitta teskari chiziq (`\`);
- `\"` — bitta qoʻshtirnoq;
- `\x` va ikki oʻn oltilik raqam, masalan `\x27` — shu kodli bitta belgi.

Har bir qatorni ikki xil oʻlchash mumkin. **Koddagi uzunlik** — faylda nechta belgi yozilgan, qoʻshtirnoqlar bilan birga. **Xotiradagi uzunlik** — satr dasturda "ochilgandan" keyin nechta belgi qoladi.

| Qator (fayldagi koʻrinishi) | Koddagi | Xotiradagi |
|---|:-:|:-:|
| `""` | 2 | 0 |
| `"abc"` | 5 | 3 |
| `"aaa\"aaa"` | 10 | 7 |
| `"\x27"` | 6 | 1 |

**1-qism:** barcha qatorlar uchun "koddagi minus xotiradagi" yigʻindisi qancha? Bu misolda: (2 + 5 + 10 + 6) − (0 + 3 + 7 + 1) = 23 − 11 = **12**.

**2-qism:** endi teskarisini qilamiz: har bir qatorni yana bir marta kodlaymiz. Har bir `"` va `\` oldiga `\` qoʻyiladi, atrofiga esa yangi qoʻshtirnoqlar. `""` qatori `"\"\""` ga aylanadi (6 belgi), `"\x27"` esa `"\"\\x27\""` ga (11 belgi). Yangi uzunlik minus asl uzunlik yigʻindisi soʻraladi. Misolda javob **19**.

---

## Oddiy tilda

Doʻstingizga SMS yozyapsiz: *Ustoz «ertaga keling» dedi.* Endi shu gapni boshqa birovning gapi ichida keltirish kerak boʻlsa-chi? Qoʻshtirnoq ichida yana qoʻshtirnoq paydo boʻladi va oʻquvchi qayerda gap tugashini adashtirib qoʻyishi mumkin. Shuning uchun yozuvda ichki qoʻshtirnoqlarni boshqacha belgilaymiz.

Dasturlash tilida ham xuddi shunday. Satr `"` bilan boshlanib, `"` bilan tugaydi. Satr ichida qoʻshtirnoq kerak boʻlsa, dastur uni "satr tugadi" deb oʻylamasligi uchun oldiga `\` qoʻyamiz. `\` esa "keyingi belgi oddiy emas" degan ishora. Unda `\` ning oʻzi kerak boʻlsa-chi? Uni ham ishora bilan yozamiz: `\\`.

Pochta konvertini tasavvur qiling. Konvert ustida yozilgan narsalar (manzil, marka) — "koddagi" qism. Ochganingizda ichida qoladigan xat — "xotiradagi" qism. 1-qism konvertni ochib, ortiqcha qogʻoz qancha ekanini sanaydi. 2-qism esa xatni yana bitta, kattaroq konvertga solib, qancha qogʻoz qoʻshilganini sanaydi.

Bu bolalarcha masala boʻlib koʻrinadi. Lekin aynan shu "belgi qachon maʼlumot, qachon buyruq" degan savol internetdagi eng mashhur hujumlarning ildizi. Bunga maqola oxirida qaytamiz.

---

## 1-qism: chapdan oʻngga bir marta oʻqish

Eng ishonchli usul — satrni harfma-harf oʻqib chiqish. Bu usul **skaner** deyiladi: koʻrsatkich (`i`) chapdan oʻngga yuradi va har qadamda "hozir nima turibdi?" deb soʻraydi.

- Oddiy belgi boʻlsa — bitta belgi sanaymiz, bir qadam oldinga.
- `\` boʻlsa, keyingisiga qaraymiz: `x` boʻlsa, toʻrt belgi (`\x27`) xotirada bitta belgi boʻladi. Aks holda (`\\` yoki `\"`) ikki belgi bitta boʻladi.

```python
def memory_len(line: str) -> int:
    body = line[1:-1]            # tashqi qoʻshtirnoqlarsiz
    i, count = 0, 0
    while i < len(body):
        if body[i] == "\\":
            i += 4 if body[i + 1] == "x" else 2
        else:
            i += 1
        count += 1               # har qadamda xotirada bitta belgi
    return count

def part1(text: str):
    return sum(len(line) - memory_len(line) for line in text.splitlines())
```

Bu yerda muhim narsa bor: **har bir belgi aynan bir marta koʻriladi.** `\\x27` kabi qiyin holatni olaylik. Skaner avval `\\` ni koʻradi, uni bitta `\` deb sanaydi va ikki qadam sakraydi. Keyin `x`, `2`, `7` ni oddiy harflar deb sanaydi. Toʻgʻri natija: 4 ta belgi. Hech narsa ikki marta "ochilmaydi".

`len(line)` — satr uzunligi. `memory_len` esa yuqoridagi skaner. Ularning farqi bitta qator uchun "ortiqcha" belgilar soni.

<!-- animatsiya -->

---

## 2-qism: yangi satr qurish shart emas

Birinchi fikr: har bir qatorni haqiqatan ham kodlab, yangi satr yasash va uzunligini oʻlchash. Ishlaydi, lekin keraksiz. Kodlash nima qilishiga qarang:

- har bir `"` va har bir `\` oldiga bittadan `\` qoʻshiladi;
- atrofga ikkita yangi `"` qoʻyiladi.

Demak, qoʻshiladigan belgilar soni = `"` lar soni + `\` lar soni + 2. Satr yasashning hojati yoʻq, sanash kifoya:

```python
def encoded_len(line: str) -> int:
    return len(line) + line.count('"') + line.count("\\") + 2

def part2(text: str):
    return sum(encoded_len(line) - len(line) for line in text.splitlines())
```

`"\x27"` misolida: ikkita `"` va bitta `\`. 6 + 2 + 1 + 2 = 11. Jadvaldagi bilan bir xil.

Bu kichik, lekin foydali odat: **natija soni soʻralgan boʻlsa, avval oraliq maʼlumotni qurmasdan hisoblash mumkinmi, deb oʻylang.**

---

## Toʻrt til, bitta gʻoya

Python, Go va Rust yechimlari bir xil skaner gʻoyasida qurilgan. Farqlar kichik, lekin ibratli.

**Go** satrni bayt sifatida oʻqiydi: `len(line)` baytlar sonini beradi. Bu fayl faqat ASCII belgilardan iborat boʻlgani uchun toʻgʻri. Agar ichida oʻzbekcha `oʻ` yoki emoji boʻlganida, bayt va belgi soni ajralib qolardi. Go va Rust versiyalari har bir qatorni alohida `TrimSpace` / `trim()` qiladi. Windows'da saqlangan faylning har bir qatori oxirida koʻrinmas `\r` boʻladi va u uzunlikni bittaga buzardi.

**Rust**'da uchta holat bitta `match` bilan ajratiladi:

```rust
i += match (body[i], body.get(i + 1)) {
    (b'\\', Some(b'x')) => 4,
    (b'\\', _) => 2,
    _ => 1,
};
```

`body.get(i + 1)` qiymat boʻlmasa `None` qaytaradi, dastur yiqilmaydi. Python'dagi `body[i + 1]` esa satr `\` bilan tugasa xato beradi. Toʻgʻri faylda bunday boʻlmaydi, lekin Rust buni kafolatlaydi, Python esa ishonadi.

**Java**'dagi eski yechim boshqa yoʻldan ketgan va bu yerda eng qiziq saboq bor. U skaner oʻrniga uchta almashtirishni ketma-ket bajaradi:

```java
withoutQuotes.replaceAll("\\\\\\\\", "\\\\")   // \\ -> \
             .replaceAll("\\\\\"", "\"")       // \" -> "
             .replaceAll("\\\\x[0-9a-fA-F]{2}", "?")  // \x.. -> ?
```

Muammo shundaki, **birinchi almashtirishning natijasi keyingisining kirishiga aylanadi.** `"ab\\x41"` qatorini olaylik. Toʻgʻri javob: xotirada `ab\x41`, yaʼni 6 belgi. Java esa avval `\\` ni `\` ga aylantiradi va `ab\x41` hosil boʻladi. Uchinchi almashtirish buni "hex kod" deb oʻylab, yana qisqartiradi: `ab?`, 3 belgi. Bitta qatorning oʻzida 3 ta xato.

Java kodining oxirida `return sumPart1-3;` qatori bor. Bu tuzatish emas, yamoq: muallif bitta faylda farqni koʻrib, qoʻlda 3 ni ayirgan. Boshqa faylda bunday qatorlar soni boshqacha boʻlsa, javob yana notoʻgʻri chiqadi. 2-qismda esa Java toʻgʻri ishlaydi, chunki `replace` oddiy almashtirish va tartibi toʻgʻri: avval `\`, keyin `"`.

**JavaScript** versiyasi eng qisqa:

```js
line.length - eval(line).length
```

`eval` — matnni JavaScript kodi sifatida bajaradigan funksiya. Qator `"abc"` boʻlgani uchun `eval` uni satr deb ochib beradi. Qulay, lekin xavfli odat: `eval` faylda nima yozilgan boʻlsa, hammasini bajaradi. Qatorlardan birida satr oʻrniga buyruq boʻlsa, u ham ishlaydi. Bu yerda fayl bizniki, xavf yoʻq. Lekin aynan shu "maʼlumotni kod sifatida bajarish" keyingi boʻlimning mavzusi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. SQL injection: maʼlumot buyruqqa aylanganda

Tasavvur qiling, saytda ism kiritiladigan maydon bor va server soʻrovni shunday yigʻadi:

```python
sql = "INSERT INTO students (name) VALUES ('" + name + "')"
```

Foydalanuvchi `Ali` yozsa, hammasi joyida. Lekin u `Robert'); DROP TABLE students;--` yozsa-chi? Birinchi `'` satrni yopadi, qolgan qism esa maʼlumot emas, **buyruq** sifatida bajariladi: jadval oʻchadi. Bu **SQL injection** deyiladi.

Dasturchilar buni xkcd'ning 327-komiksidan yaxshi biladi (2007-yil 10-oktabr). Unda maktab onaga qoʻngʻiroq qilib, oʻgʻlining ismi rostdan ham shunaqami, deb soʻraydi. Bolani "Kichkina Bobby Tables" deb atashadi. Ha, 7-kundagi sxema sovgʻa qilingan bola ham oʻsha.

8-kun bilan bogʻliqligi oddiy: qoʻshtirnoq satr chegarasini belgilaydi va uni escape qilmaslik chegarani buzadi. Lekin yechim qoʻlda escape qilish emas. Java misoli koʻrsatganidek, qoʻlda yozilgan almashtirishlar zanjiri oson adashadi. Toʻgʻri yoʻl — **parametrli soʻrov**:

```python
cursor.execute("INSERT INTO students (name) VALUES (%s)", (name,))
```

Bu holda maʼlumot va buyruq umuman alohida yuboriladi. Maʼlumot nima boʻlishidan qatʼi nazar, buyruqqa aylana olmaydi. NestJS'da TypeORM yoki Prisma ishlatsangiz, ular ham ichkarida aynan shunday qiladi. Lekin `query()` ga satrni qoʻl bilan yigʻib bersangiz, himoya yoʻqoladi.

### 2. XSS: HTML ichidagi qoʻshtirnoq

Brauzerda ham xuddi shu muammo. Foydalanuvchi izohiga `<script>...</script>` yozsa va sayt uni HTML'ga toʻgʻridan-toʻgʻri qoʻysa, skript boshqa foydalanuvchilarning brauzerida bajariladi. Bu **XSS** (saytlararo skript) deyiladi.

Himoya — yana escape: `<` belgisi `&lt;` ga, `"` esa `&quot;` ga aylanadi. Bu 2-qismning aynan oʻzi: maxsus belgilar oldiga "bu oddiy belgi" degan belgi qoʻyiladi. Zamonaviy freymvorklar (React, Angular) buni avtomatik qiladi. Xavf odatda avtomatikani chetlab oʻtgan joyda paydo boʻladi.

### 3. JSON va MQTT: escape har kuni ishlaydi

IoT qurilma MQTT orqali `{"name": "Nasos \"A\"", "level": 3.2}` kabi xabar yuborsa, ichidagi qoʻshtirnoqlar escape qilinishi shart. Aks holda qabul qiluvchi tomondagi JSON parser xabarni oʻqiy olmaydi. Mikrokontrollerda JSON'ni `sprintf` bilan qoʻlda yigʻish keng tarqalgan odat. Datchik nomi yoki xato matnida `"` yoki `\` paydo boʻlishi bilan butun xabar buziladi. Kichik qurilmalarda ham tayyor JSON kutubxonasidan foydalanish shuning uchun yaxshi.

---

## Xulosa

- **Escape — bu "keyingi belgi oddiy emas" degan ishora.** Satr chegarasini qoʻshtirnoq belgilaydi, ichki qoʻshtirnoqni esa `\` himoya qiladi.
- **Satrni bir marta, chapdan oʻngga oʻqing.** Ketma-ket almashtirishlar bir-birining natijasini qayta ochib yuboradi va xato yamoq bilan yashiriladi.
- **Sanash mumkin boʻlsa, qurish shart emas.** 2-qism yangi satr yasamasdan, faqat belgilarni sanab yechiladi.
- **Maʼlumot hech qachon buyruqqa aylanmasin.** SQL'da parametrli soʻrov, HTML'da avtomatik escape, kodda esa `eval` dan qochish — hammasi bitta qoidaning turli koʻrinishi.

---

**Sizga savol:** loyihangizda satr qoʻl bilan yigʻilib, keyin SQL, shell yoki HTML'ga uzatiladigan joy bormi? Uni topish uchun `+ "'"` ni qidirib koʻring.

*Keyingi maqola — 9-kun: sakkiz shahar, 40 320 marshrut va kommivoyajer masalasi.*
