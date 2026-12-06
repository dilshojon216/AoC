---
title: "Rudolf uchun dori: molekula grammatikasi va CYK jadvali"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 19
date: 2026-12-19
tags: [advent-of-code, algoritmlar, grammatika, cyk, dinamik-dasturlash, parser, kompilyator, python, go, rust, java]
---

# Rudolf uchun dori: molekula grammatikasi va CYK jadvali

*Advent of Code 2015 · 19-kun: Medicine for Rudolph*

## Masala: molekula zavodi

Shimol bugʻusi Rudolf kasal boʻlib qoldi. Unga maxsus molekuladan dori kerak. Shimoliy qutbdagi laboratoriya molekulalarni **almashtirish qoidalari** bilan yasaydi. Har bir qoida bitta atomni bir yoki bir nechta atomga almashtiradi.

Masaladagi kichik misolda uchta qoida bor:

```
H => HO
H => OH
O => HH
```

Molekula `HOH` boʻlsin. Bitta almashtirish bilan nima hosil qilish mumkin?

| Qaysi atom | Qoida | Natija |
|---|---|---|
| 1-H | H => HO | **HOOH** |
| 1-H | H => OH | OHOH |
| O | O => HH | HHHH |
| 2-H | H => HO | HOHO |
| 2-H | H => OH | **HOOH** |

Beshta almashtirish, lekin `HOOH` ikki marta chiqdi. Har xil molekulalar — 4 ta.

**1-qism:** berilgan molekuladan bitta almashtirish bilan nechta **har xil** molekula hosil boʻladi? Misolda `HOH` uchun 4, `HOHOHO` uchun 7.

**2-qism:** endi teskari savol. Har qanday molekula yagona `e` (elektron) belgisidan boshlanadi. Misolga ikkita qoida qoʻshiladi: `e => H` va `e => O`. Kerakli molekulani yasash uchun **eng kamida** nechta qadam kerak? `HOH` uchun 3 qadam: `e → O → HH → HOH`. `HOHOHO` uchun 6 qadam.

---

## Oddiy tilda

Maktabdagi ona tili darsini eslang. Oʻqituvchi doskaga gap yozadi va soʻraydi: "Bu gap qanday tuzilgan?" Biz tahlil qilamiz: gap — ega va kesimdan iborat, ega — aniqlovchi va otdan, va hokazo. Har bir boʻlak qandaydir qoida boʻyicha kattaroq boʻlakdan "oʻsib chiqqan".

19-kunning qoidalari — xuddi shunday **grammatika**. `e` — "gap" degan eng umumiy tushuncha. Qoidalar uni boʻlib-boʻlib, oxirida tayyor molekulaga yetkazadi.

1-qism oson savol: "gapdagi bitta soʻzni almashtirsak, nechta yangi gap chiqadi?"

2-qism esa grammatik tahlil: "tayyor gapni qaysi qoidalar bilan, eng kam qadamda yasash mumkin?" Bu savolga kompyuter tillari ham har kuni javob beradi. Siz yozgan har bir Python yoki TypeScript fayl kompilyator yoki interpretator ichida aynan shunday tahlil qilinadi.

---

## 1-qism: barcha almashtirishlar va toʻplam

```python
def replace_once(rules, molecule):
    result = set()
    for src, dst in rules:
        i = molecule.find(src)
        while i >= 0:
            result.add(molecule[:i] + dst + molecule[i + len(src):])
            i = molecule.find(src, i + 1)
    return result
```

`molecule.find(src)` — `src` matnining birinchi uchrashgan oʻrnini qaytaradi, topilmasa −1. `molecule[:i]` — boshidan `i` gacha boʻlak, `molecule[i + len(src):]` — almashtirilgan qismdan keyingi qoldiq. Ular orasiga yangi boʻlak qoʻyiladi.

Ikki nozik joy bor.

**Takrorlar.** Natijalar **toʻplamga** (set) yigʻiladi. Toʻplam bir xil elementni ikki marta saqlamaydi, shuning uchun `HOOH` bir marta sanaladi. Takrorni qoʻlda izlashga hojat yoʻq.

**Qidiruvni bitta belgiga surish.** Keyingi qidiruv `i + 1` dan boshlanadi, `i + len(src)` dan emas. Agar qoidaning chap tomoni ikki harfli boʻlsa va molekulada ustma-ust tushsa, uzun sakrash baʼzi uchrashlarni yoʻqotardi.

Yana bir kichik tuzoq: qoida atrofga qaramaydi. Masaladagi misol: `H => OO` qoidasi `H2O` molekulasida faqat `H` ni almashtiradi va natija bitta.

---

## 2-qism: nega oson yoʻllar ishlamaydi

Birinchi fikr: molekuladan **orqaga** yuramiz. Qoidalarni teskari qoʻllaymiz (`HO` → `H`, `HH` → `O`, ...) va `e` gacha qisqartiramiz. Har bir teskari qadam — bitta oldinga qadam.

### Ochkoʻz usul tiqilib qoladi

**Ochkoʻz** (greedy) algoritm har qadamda birinchi koʻzga tashlangan imkoniyatni oladi va ortga qaytmaydi. Kichik misol toʻqib chiqaramiz (bu masalaning maʼlumoti emas):

```
e => AB
A => C
B => C
```

Molekula `CC`. Ochkoʻz usul birinchi `C` ni koʻradi va birinchi mos qoida boʻyicha `A` ga qaytaradi: `AC`. Keyin ikkinchi `C` ni ham `A` ga: `AA`. `AA` ni hech bir qoida yasamaydi — **tiqilib qoldik**. Toʻgʻri yoʻl esa `C → A`, `C → B`, keyin `AB → e`: 3 qadam. Ochkoʻz usul bir marta notoʻgʻri tanlov qildi va qaytib kelolmadi.

### Ortga qaytish juda sekin

Keyingi fikr: hamma variantni sinash. Bunga **chuqurlikka qidiruv** (DFS) deyiladi — bir yoʻldan oxirigacha borib, tiqilsa ortga qaytib boshqa yoʻlni sinash. Kichik misolda bu ishlaydi. Lekin katta molekulada har qadamda oʻnlab teskari almashtirish mumkin va ular bir-biriga bogʻliq emas. Bir xil natijaga minglab tartibda kelish mumkin. Variantlar soni portlab ketadi.

### Maxsus formula — faqat maxsus inputga

Internetda bu kun uchun mashhur qisqa formula bor: `atomlar soni − Rn soni − Ar soni − 2 × Y soni − 1`. U katta inputning maxsus tuzilishiga tayanadi: undagi har bir qoida yo atomlar sonini aynan bittaga oshiradi, yo `Rn … Y … Ar` qavsga oʻxshash naqsh qoʻshadi, `e` dan esa doim ikkita atom chiqadi.

Shartdagi misolda bu kafolat yoʻq: `e => H` bitta atom beradi. Formula `HOH` uchun 3 − 1 = **2** beradi, toʻgʻri javob esa 3. `HOHOHO` uchun 5, toʻgʻrisi 6. Formula kuzatuvdan chiqqan hiyla. U grammatikaning umumiy yechimi emas.

---

## CYK: kichik boʻlaklardan kattasiga

Toʻgʻri va kafolatli usul — **CYK algoritmi**. Nomi uch olim — Cocke, Younger va Kasami familiyalarining bosh harflaridan. U **kontekstsiz grammatika** uchun ishlaydi: har bir qoidaning chap tomoni bitta belgi va u atrofga qaramaydi. 19-kunning qoidalari aynan shunday.

Gʻoya **dinamik dasturlash**: katta masalani kichik boʻlaklarga boʻlamiz va har bir boʻlak javobini bir marta hisoblab, jadvalda saqlaymiz.

Jadval katagi shunday savolga javob beradi: "`i` oʻrnidan boshlangan `n` ta atomni **qaysi belgidan** va **necha qadamda** yasash mumkin?"

`HOH` uchun jadval:

| Boʻlak | Qaysi belgidan, necha qadamda |
|---|---|
| `H` | H: 0, e: 1 |
| `O` | O: 0, e: 1 |
| `HO` | H: 1 (`H => HO`), e: 2 |
| `OH` | H: 1 (`H => OH`), e: 2 |
| `HOH` | O: 2 (`O => HH`), e: **3** |

Oxirgi qatorni qanday topdik? `HOH` ni ikki xil boʻlish mumkin: `H | OH` yoki `HO | H`. Birinchisida chap boʻlak `H` (0 qadam), oʻng boʻlak ham `H` boʻla oladi (1 qadam). `H H` ni esa `O => HH` qoidasi yasaydi: 0 + 1 + 1 = 2 qadam. Keyin `O` dan `e` ga yana bitta qadam: jami 3.

Kodning yuragi — uchta ichma-ich sikl:

```python
for n in range(1, size + 1):                 # boʻlak uzunligi
    for i in range(size - n + 1):            # boʻlak boshi
        cell = table[i][n]
        for k in range(1, n):                # qayerdan ikkiga boʻlamiz
            left, right = table[i][k], table[i + k][n - k]
            for b, cb in left.items():
                for c, cc in right.items():
                    for a, w in binary.get((b, c), ()):
                        relax(cell, a, cb + cc + w)
        close_units(cell, unit)
```

`relax` — "yangi narx eskisidan arzon boʻlsa, yozib qoʻy". `close_units` — bitta atomni bitta atomga almashtiradigan qoidalar (`e => H` kabi) uchun: agar boʻlakni `H` dan yasash mumkin boʻlsa, `e` dan ham bir qadam qimmatroq yasash mumkin.

### Uzun qoidalarni ikkiga boʻlish

CYK har bir boʻlakni faqat **ikki** qismga boʻladi. Qoida esa uch, toʻrt, besh atom berishi mumkin. Toʻqilgan misol: `X => ABCD`. Yechim — qoidani zanjirga aylantirish:

```
X       => A + [B+C+D]     narx 1
[B+C+D] => B + [C+D]       narx 0
[C+D]   => C + D           narx 0
```

`[B+C+D]` — sunʼiy yordamchi belgi. Narx faqat zanjirning **birinchi** boʻgʻinida, chunki haqiqatda bu bitta qadam. Qolgan boʻgʻinlar faqat tuzilish uchun. Kodda bu `build_grammar` funksiyasi.

### Nega bu tez?

Uchta ichma-ich sikl `n³` qadam beradi va bu qoʻrqinchli koʻrinadi. Lekin amalda jadvalning katta qismi **boʻsh**: koʻp boʻlaklarni hech bir belgidan yasab boʻlmaydi. Kod `if not left or not right: continue` bilan ularni darhol tashlab ketadi. Repodagi oʻlchovda Python'da kun 218 ms ichida tugaydi.

CYK ning eng katta afzalligi — **kafolat**. U har bir boʻlak uchun eng arzon yoʻlni eslab qoladi, shuning uchun javob har doim minimum. Ochkoʻz usul kabi tiqilmaydi, DFS kabi portlamaydi, formula kabi maxsus inputga bogʻliq emas.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Toʻrttala til ham bir xil yoʻldan boradi: 1-qismda toʻplam, 2-qismda CYK va uzun qoidalarni zanjirga boʻlish. Farqlar mayda joylarda.

**Atomlarga boʻlish.** Python, Go va Java bitta **regulyar ifoda** ishlatadi: `[A-Z][a-z]?|e` — "katta harf va ixtiyoriy bitta kichik harf, yoki yolgʻiz `e`". Rust esa qoʻlda yozilgan sikl ishlatadi: kichik harfni oldingi atomga qoʻshadi, lekin `e` harfini doim alohida atom deb oladi. AoC qoidalarida `Ne` yoki `Fe` kabi atomlar yoʻq, shuning uchun bu ishlaydi. Lekin bunday atom paydo boʻlsa, Rust uni jim ravishda ikkiga boʻlib yuboradi. Bu — yashirin zaif joy.

**Kalitlar.** Go juftlikni `[2]string` massiv kalit bilan saqlaydi, Java esa `record Pair(String left, String right)` bilan. Rust har bir qidiruvda `(b.clone(), c.clone())` yasaydi — har safar ikki satr nusxalanadi. Bu ortiqcha xotira ajratish, lekin jadval siyrak boʻlgani uchun natija tez.

**Tezlik.**

| Til | Vaqt |
|---|--:|
| Rust | 26 ms |
| Go | 36 ms |
| Python | 218 ms |
| Java | 283 ms |

Bu kunda Java Python'dan sekin chiqdi. Taxminiy sabablar: JVM ishga tushishi (eng oddiy kunlarda ham Java 67–100 ms oladi), `Map<String, Integer>` dagi har bir son alohida obyektga oʻraladi va har bir qidiruvda yangi `Pair` obyekti yaratiladi. Uzun qoidalarni boʻlishda esa `subList` ustiga `subList` qatlamlanadi. Kichik dasturda JIT kompilyator qizishga ulgurmaydi. Bu aniq profillanmagan, faqat koddan koʻrinadigan nomzodlar.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Kompilyator va parserlar

Har bir dasturlash tili grammatika bilan taʼriflanadi: "funksiya — `def`, nom, qavs ichida parametrlar, ikki nuqta va tana". Kompilyator kodni oʻqiganda aynan 2-qismdagi savolni beradi: "bu matnni grammatika qoidalari bilan qanday yasash mumkin?" Natijada **sintaksis daraxti** chiqadi. Amaliy kompilyatorlar CYK oʻrniga tezroq LL yoki LR parserlardan foydalanadi. Lekin ular grammatikaga qoʻshimcha cheklov qoʻyadi, CYK esa har qanday kontekstsiz grammatikada ishlaydi. TypeScript, JSON yoki SQL — hammasining ichida parser bor.

### 2. Tabiiy tilni tahlil qilish

Inson tilida bitta gap bir nechta usulda tushunilishi mumkin: "Men durbinli odamni koʻrdim" — durbin kimda? Kompyuter lingvistikasida CYK ning ehtimollik bilan ishlaydigan varianti qoʻllanadi. U har bir tahlil yoʻliga ehtimol beradi va eng ehtimolli daraxtni tanlaydi. Bu 2-qismdagi "eng kam qadam" ning aynan oʻzi, faqat qadamlar oʻrniga ehtimollar.

### 3. Bitta tahrir bilan hosil boʻladigan variantlar

1-qismning gʻoyasi — "bitta oʻzgarish bilan hosil boʻladigan barcha variantlar, takrorsiz" — imlo tekshiruvchilarda ishlaydi. Notoʻgʻri yozilgan soʻzdan bitta harfni oʻchirish, almashtirish, qoʻshish yoki ikki qoʻshni harfni oʻrin almashtirish bilan barcha nomzodlar yasaladi. Keyin ular toʻplamga yigʻilib, lugʻat bilan solishtiriladi. Qurilma nomlari yoki MQTT mavzularida xato yozilgan nomni topish uchun ham shu usul yaraydi.

---

## Xulosa

- **Takrorlarni toʻplam oʻzi tozalaydi.** 1-qismda 5 almashtirishdan 4 ta har xil natija chiqadi va buni qoʻlda kuzatish shart emas.
- **Ochkoʻz usul tiqilib qolishi mumkin.** Bitta notoʻgʻri tanlov `CC` misolini `AA` ga olib keladi va undan chiqish yoʻq.
- **Formula — kuzatuv, isbot emas.** Atomlarni sanash formulasi maxsus inputda toʻgʻri, `HOH` da esa 3 oʻrniga 2 beradi.
- **Qoidalar grammatika boʻlsa, CYK minimumni kafolatlaydi.** Har bir boʻlak uchun "qaysi belgidan, necha qadamda" jadvali eng arzon yoʻlni saqlaydi.

---

**Sizga savol:** loyihangizda qandaydir "mini-til" bormi — konfiguratsiya formati, qidiruv soʻrovi yoki qurilma buyruqlari? Uni hozir qanday tahlil qilyapsiz: `split` va `if` lar bilan yoki grammatika va parser bilan?

*Keyingi maqola — 20-kun: cheksiz elflar, elak (sieve) usuli va xotira tezligi.*
