---
title: "Halqa, soat va `%`: manfiy son tuzogʻi"
seriya: "Advent of Code 2026 — har kuni bitta masala"
kun: 2
date: 2026-12-12
tags: [advent-of-code, algoritmlar, modul-arifmetika, greedy, python, go, rust, java, javascript]
---

# Halqa, soat va `%`: manfiy son tuzogʻi

*Advent of Code 2026 · 2-kun: Fulminating Farmland*

## Masala: rangli nuqtalar boʻylab yuradigan robot

Poyezd momaqaldiroqdan energiya yigʻadigan fermaga yetib keldi. Elflar bu yerda dalani sugʻoradigan, oʻgʻitlaydigan va begona oʻtlarni yulib tashlaydigan robotni sozlashyapti.

Robot dala boʻylab rangli nuqtalardan oʻtadi. Ranglar doim bir xil tartibda takrorlanadi:

```
r o y g b v r o y g b v r o y …
(qizil, toʻq sariq, sariq, yashil, koʻk, binafsha)
```

Robot qizil nuqtadan boshlaydi. Dastur — harflar ketma-ketligi. Har bir harf robotga "shu rangdagi **keyingi** nuqtagacha yur" deydi. Bosib oʻtilgan qadamlar yigʻiladi.

**1-qism:** butun dastur bajarilganda robot jami necha qadam yuradi?

| Dastur | Jami qadam |
|---|:-:|
| `obbvb` | 16 (1 + 3 + 6 + 1 + 5) |
| `roygbv` | 11 |
| `vbgyor` | 30 |
| `vvvvvv` | 35 |

**2-qism:** endi buyruqlarni istalgan tartibda bajarish mumkin, lekin har bir buyruq bir martadan ishlatiladi. Eng uzun yoʻl qancha boʻladi? Masalan, `ggoorr` va `roygbv` ikkalasi ham 31 qadam beradi.

---

## Oddiy tilda

Devordagi soatni koʻz oldingizga keltiring. Hozir soat 10. Soat 2 gacha necha soat bor? 2 − 10 = −8 emas, albatta. Toʻgʻri javob — 4 soat. Soat milini oldinga aylantirasiz: 11, 12, 1, 2.

Robotning yoʻli aynan shunday. Faqat uning "soati"da 12 emas, oltita rang bor. Hozir sariqda (2-oʻrin) turgan boʻlsa va qizilga (0-oʻrin) borishi kerak boʻlsa, orqaga qaytmaydi: oldinga aylanib 4 qadam yuradi.

Bitta nozik joyi bor. Agar robot qizilda turgan boʻlsa va unga "qizilga bor" deyilsa, u joyida qolmaydi. Keyingi qizil nuqtagacha butun aylanani bosib oʻtadi, yaʼni 6 qadam. Soatda ham shunday: soat 3 da turib "keyingi soat 3 gacha" desangiz, javob 0 emas, 12 soat.

---

## Yechim: `%` va bitta `or`

Matematikada bunday "aylanuvchi" hisob **modul arifmetikasi** deyiladi. Dasturlashda u `%` (qoldiq) belgisi bilan yoziladi:

```python
WAYPOINTS = "roygbv"

def distance(cur, color):
    d = (WAYPOINTS.index(color) - cur) % 6
    return d or 6      # 0 chiqsa — bu toʻliq aylana, yaʼni 6
```

`(keyingi − hozirgi) % 6` ikki rang orasidagi masofani beradi. Natija 0 boʻlsa, bu "shu rangning keyingi nuqtasi", demak 6. Python'da `d or 6` shu qoidani bitta soʻz bilan yozadi.

1-qism shunchaki shu masofalarni yigʻadi:

```python
def total_distance(program):
    total, cur = 0, 0
    for c in program:
        total += distance(cur, c)
        cur = WAYPOINTS.index(c)
    return total
```

---

## 2-qism: ochkoʻzlik bu safar ishlaydi

Endi buyruqlarni oʻzimiz tartiblaymiz. Eng uzun yoʻlni qanday topamiz?

Birinchi xayolga keladigan usul — **greedy** (ochkoʻz) yondashuv: har qadamda eng uzoqqa olib boradigan rangni tanlash. Odatda bunday yondashuv xavfli. Bugungi foyda ertangi zararga olib kelishi mumkin. Lekin bu masalada u xatosiz ishlaydi va sababi chiroyli.

Istalgan nuqtada turib qolgan oltita rangga qarang. Ularning masofalari har doim aynan 1, 2, 3, 4, 5, 6 boʻladi, har biri bir martadan. Demak "eng uzoq" rang har doim **yagona**, tanlovda ikkilanish yoʻq.

Eng uzoq masofa (6) esa robot turgan rangning oʻzi. Shuning uchun greedy usul imkon boricha bir xil rangni ketma-ket bajaradi va deyarli har qadamda 6 ta yuradi. Animatsiyadagi demo dasturda 1 000 ta sakrashdan 995 tasi 6 qadamli boʻlib chiqdi. 1-qismda oʻrtacha 3,58 qadam edi, 2-qismda esa 6,00.

2-qism uchun dasturdagi tartib ham, harflarning oʻzi ham kerak emas. Faqat **har bir rang necha marta** uchragani muhim. Shuning uchun kod avval ranglarni sanaydi (1-kundagi `Counter` yana qaytdi), keyin har qadamda oltita rangdan eng uzoqini tanlaydi.

<!-- animatsiya -->

---

## Asosiy tuzoq: `−1 % 6` nechaga teng?

Python'da `−1 % 6 = 5`. Bu soatdagi mantiqqa mos: bir qadam orqada turish — besh qadam oldinda turish bilan bir xil.

Java, Go, JavaScript va C'da esa `−1 % 6 = −1`. Ular qoldiqning ishorasini boʻlinuvchidan oladi. Agar `(keyingi − hozirgi) % 6` ni shu tillarga oʻylamasdan koʻchirsangiz, robot "−1 qadam" yuradi va jami notoʻgʻri chiqadi.

Beshta til bu tuzoqni turlicha hal qiladi:

| Til | Yozuv |
|---|---|
| Python | `(next - cur) % 6 or 6` |
| Java | `Math.floorMod(next - cur, 6)` |
| Go | `(color - cur + 6) % 6` |
| JavaScript | `(next - cur + 6) % 6`, 0 boʻlsa 6 |
| Rust | `(next + n - cur) % n` |

Go va JavaScript oldindan 6 ni qoʻshib qoʻyadi, shunda ayirma hech qachon manfiy boʻlmaydi. Java buning uchun maxsus `floorMod` funksiyasidan foydalanadi. Rust'da esa vaziyat yanada qattiq: indekslar `usize` turida, yaʼni manfiy boʻla olmaydi. `next − cur` manfiy chiqsa, dastur debug rejimida darhol xato bilan toʻxtaydi. Shuning uchun Rust'da ham ayirishdan oldin `n` qoʻshiladi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Halqa bufer: mikrokontrollerning xotirasi

STM32 kabi mikrokontrollerlarda UART orqali kelayotgan baytlar koʻpincha **halqa bufer**ga yoziladi. Bu cheklangan oʻlchamdagi massiv: oxiriga yetganda yozish yana boshidan davom etadi. Yozish va oʻqish indekslari aynan robot kabi aylanadi: `(index + 1) % SIZE`.

Bufferdagi baytlar sonini hisoblash uchun `(write − read) % SIZE` yoziladi. C tilida bu ayirma manfiy chiqsa, natija ham manfiy boʻladi va bufer "minus 3 bayt" saqlayotgandek koʻrinadi. 2-kundagi tuzoqning oʻzi, faqat endi u qurilma ichida jimgina maʼlumot yoʻqotadi. Bunga qarshi oddiy hiyla bor: bufer oʻlchamini 2 ning darajasi (64, 128, 256) qilib, `%` oʻrniga `& (SIZE − 1)` yozish.

### 2. Hafta kunlari va smenalar

"Bugun shanba, 10 kundan keyin qaysi kun?" Bu ham modul arifmetikasi: (6 + 10) % 7 = 2, yaʼni seshanba. Navbatchilik jadvali, uch smenali ish yoki aylanma ravishda sugʻoriladigan dala zonalari ham xuddi shunday hisoblanadi. Navbat oxiriga yetsa, yana boshidan boshlanadi.

### 3. Ochkoʻz tanlov qachon xavfsiz?

Hayotda greedy qaror koʻp: eng yaqin doʻkonga borish, eng arzon tarifni tanlash, eng tez navbatga turish. Koʻpincha bu yaxshi natija beradi, lekin har doim ham eng yaxshisini emas. 2-kun shuni koʻrsatadi: greedy usulni ishlatishdan oldin u nega ishlashini isbotlash kerak. Bu masalada isbot bir jumla: "masofalar hamisha har xil va hamisha 1 dan 6 gacha". Boshqa masalada bunday isbot topilmasa, greedy javob jimgina notoʻgʻri chiqishi mumkin.

---

## Xulosa

- **Aylanma narsa uchun `%` ishlating.** Soat, hafta kunlari, halqa bufer, rangli nuqtalar — hammasi bir xil hisoblanadi.
- **`%` har tilda bir xil emas.** Python manfiy ayirmadan musbat qoldiq beradi, Java, Go, JavaScript va C esa manfiy qoldiq. Tilni almashtirganda shu qatorni albatta tekshiring.
- **0 ham maʼno bildiradi.** "Shu rangning keyingi nuqtasi" 0 qadam emas, toʻliq aylana.
- **Greedy usulni isbotsiz ishlatmang.** Bu yerda u ishlaydi, chunki tanlov har doim yagona.

---

**Sizga savol:** kodingizda `%` qayerlarda ishlatilgan? Ulardan qaysi birida ayirma manfiy chiqishi mumkin?

*Keyingi maqola — 3-kun: tuman ichidagi oʻrmon, daraxtlardan yasalgan kvadratlar va vektorni 90 gradusga burish.*
