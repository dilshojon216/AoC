---
title: "Koʻrdim, aytdim: oʻzini oʻzi tasvirlaydigan sonlar"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 10
date: 2026-12-10
tags: [advent-of-code, algoritmlar, run-length-encoding, satrlar, samaradorlik, python, go, rust, java]
---

# Koʻrdim, aytdim: oʻzini oʻzi tasvirlaydigan sonlar

*Advent of Code 2015 · 10-kun: Elves Look, Elves Say*

## Masala: elflarning oʻyini

Elflar yangi oʻyin oʻylab topishdi. Bir qator raqam olinadi va uni **ovoz chiqarib tasvirlash** kerak: "nechta, qaysi raqam". Tasvir yangi qatorga aylanadi va oʻyin davom etadi.

| Qator | Qanday oʻqiladi | Keyingi qator |
|---|---|---|
| `1` | bitta 1 | `11` |
| `11` | ikkita 1 | `21` |
| `21` | bitta 2, bitta 1 | `1211` |
| `1211` | bitta 1, bitta 2, ikkita 1 | `111221` |
| `111221` | uchta 1, ikkita 2, bitta 1 | `312211` |

**1-qism:** boshlangʻich qatorga bu jarayonni 40 marta qoʻllang. Natija necha raqamdan iborat?

**2-qism:** xuddi shu, lekin 50 marta.

---

## Oddiy tilda

Doʻstingizga telefonda raqam aytayotganingizni tasavvur qiling: "uchta yetti, ikkita nol, bitta besh". Siz `777005` ni aytmadingiz, uning **tasvirini** aytdingiz. 10-kundagi oʻyin shu: har bir qadamda oldingi qatorning tasviri yangi qatorga aylanadi.

Kutilmagan narsa — qator qanchalik tez oʻsishi. Bitta `1` dan boshlasak, 40 qadamdan keyin 82 350 ta raqam boʻladi. Har qadamda qator taxminan uchdan bir qismga uzayadi va bu oʻsish toʻxtamaydi.

---

## Yechim: guruhlab sanash

Har bir qadamda qatorni chapdan oʻngga oʻqiymiz. Bir xil raqamlar ketma-ketligi — bitta **guruh**. Har bir guruh uchun ikki narsa yoziladi: uzunligi va raqami.

```python
def look_and_say(digits: str) -> str:
    out = []
    i, n = 0, len(digits)
    while i < n:
        d = digits[i]
        j = i
        while j < n and digits[j] == d:   # guruh oxirigacha yugur
            j += 1
        out.append(str(j - i))            # nechta
        out.append(d)                     # qaysi raqam
        i = j                             # keyingi guruhga sakra
    return "".join(out)
```

Ikki koʻrsatkich ishlaydi: `i` guruh boshida turadi, `j` esa guruh tugaguncha oldinga yuguradi. Keyin `i` toʻgʻridan-toʻgʻri `j` ga sakraydi. Shuning uchun har bir raqam faqat bir marta koʻriladi.

Natijani darrov satrga qoʻshib bormaymiz. Boʻlaklarni roʻyxatga (`out`) yigʻamiz va oxirida bitta `"".join(out)` bilan birlashtiramiz. Nega bunday — keyingi boʻlimda.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

Bu masalada asosiy dushman — **satrni qayta-qayta qoʻshish**.

Javada satrlar oʻzgarmas. `result = result + count + digit` yozilsa, har safar butun satr yangi joyga nusxalanadi. Qator million belgiga yetganda, har bir kichik qoʻshish million belgini koʻchiradi. Natijada ish hajmi kvadrat boʻyicha oʻsadi va 2-qism tugamay qoladi. Repodagi eski Java versiyasi aynan shunday edi. Endi u `StringBuilder` ishlatadi: bu oʻzgaruvchan bufer, oxiriga qoʻshish arzon. Kodda buni eslatuvchi izoh ham qoldirilgan.

Boshqa tillarda ham xuddi shu gʻoya, faqat oʻz vositasi bilan:

| Til | Bufer |
|---|---|
| Python | roʻyxat + oxirida `"".join` |
| Java | `StringBuilder` |
| Go | `[]byte` + `append`, oldindan `make(..., 0, 2n)` joy |
| Rust | `Vec<u8>` + `push`, oldindan `with_capacity` |

Rust versiyasi yana chiroyli hiyla ishlatadi. Tayyor `chunk_by` metodi ketma-ket bir xil elementlarni oʻzi guruhlaydi. Guruh uzunligini esa `b'0' + len` bilan toʻgʻridan-toʻgʻri raqam-baytga aylantiradi. Bu faqat uzunlik har doim bitta raqam boʻlsagina toʻgʻri. Bu oʻyinda shunday: boshlangʻich qatorda bir xil raqam toʻrt marta ketma-ket kelmasa, keyin ham hech qachon kelmaydi, shuning uchun guruh uzunligi 1, 2 yoki 3 boʻladi.

Repodagi oʻlchovlarga koʻra ikkala qism birga Rust'da 36 millisekund, Java'da 198 millisekund, Python'da esa 2,4 soniya atrofida oladi. Farq katta, lekin hammasi bufer tufayli tugaydi. Bufersiz yondashuv esa hech bir tilda tugamaydi.

Java yechimining bitta yutugʻi bor: 2-qism 40-qadam natijasidan davom etadi va faqat 10 qadam qoʻshadi. Python, Go va Rust esa 50 qadamni boshidan hisoblaydi. Bu soddaroq, lekin 40 qadam ikki marta bajariladi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Run-length encoding: eng oddiy siqish

"Uchta yetti, ikkita nol" — bu **run-length encoding** (RLE), yaʼni takrorlanuvchi qismlarni "soni + qiymat" koʻrinishida yozish. U eng oddiy siqish usullaridan biri. Bir xil rangli katta maydonlari koʻp boʻlgan rasmlar, faks tasvirlari va oq-qora sxemalar shunday siqiladi. 10-kunning qiziq tomoni: RLE bu yerda siqmaydi, aksincha uzaytiradi, chunki takrorlar juda qisqa.

### 2. Datchik maʼlumotini siqish

Suv sathi datchigi har soniyada qiymat yuboradi, lekin koʻpincha qiymat oʻzgarmaydi: `3.20, 3.20, 3.20, 3.21`. Bularning hammasini saqlash oʻrniga "3.20 — 3 marta" deb yozish mumkin. Vaqt qatorlari bazalarida (time-series) shu va shunga oʻxshash usullar diskni bir necha barobar tejaydi. Muhim narsa — qiymat oʻzgargan paytni yoʻqotmaslik.

### 3. Conway doimiysi

Matematik John Conway bu ketma-ketlikni chuqur oʻrgangan va qator uzunligi har qadamda taxminan bir xil songa koʻpayishini isbotlagan. Bu son **Conway doimiysi** deyiladi: λ ≈ 1,303577. Eng qizigʻi, u 71-darajali koʻphadning ildizi. Bitta `1` dan boshlaganda 49- va 50-qadamlar orasidagi nisbat allaqachon 1,3038 ga yaqin. Oddiy bolalar oʻyinidan jiddiy matematika chiqqan.

---

## Xulosa

- **Satrni qayta-qayta qoʻshmang.** Boʻlaklarni buferga yigʻing va oxirida bir marta birlashtiring.
- **Ikki koʻrsatkich — guruhlashning eng oddiy usuli.** Biri guruh boshida turadi, ikkinchisi oxirigacha yuguradi.
- **Eksponensial oʻsishni hurmat qiling.** Har qadamda 30 foizlik oʻsish 50 qadamda millionlab belgiga aylanadi.
- **Kerakli natijani saqlab qoʻying.** 2-qism 1-qismdan davom etishi mumkin boʻlsa, boshidan hisoblash shart emas.

---

**Sizga savol:** loyihangizda tsikl ichida satr yoki roʻyxatni `+` bilan yigʻadigan joy bormi? Maʼlumot oʻn barobar koʻpaysa, u qancha sekinlashadi?

*Keyingi maqola — 11-kun: parolni «bittaga oshirish», 26 lik sanoq tizimi va Excel ustunlari.*
