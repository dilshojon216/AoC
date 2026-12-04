---
title: "Parolni bittaga oshirish: harflar bilan sanash va Excel ustunlari"
seriya: "Advent of Code 2015 — har kuni bitta masala"
kun: 11
date: 2026-12-11
tags: [advent-of-code, algoritmlar, sanoq-tizimi, brute-force, validatsiya, python, go, rust, java]
---

# Parolni bittaga oshirish: harflar bilan sanash va Excel ustunlari

*Advent of Code 2015 · 11-kun: Corporate Policy*

## Masala: Santaning paroli eskirdi

Santaning paroli muddati oʻtgan. U yangisini oʻylab topishga erinadi va eski parolni shunchaki **"bittaga oshiradi"**: `xx` → `xy` → `xz` → `ya` → `yb`. Oxirgi harf `z` dan oʻtsa, `a` ga qaytadi va chapdagi harf oshadi.

Lekin kompaniyada parol qoidalari bor. Parol 8 ta kichik harfdan iborat va:

1. ketma-ket oʻsuvchi **uchta harf** boʻlishi kerak: `abc`, `bcd`, `xyz`;
2. **`i`, `o`, `l`** harflari boʻlmasligi kerak (boshqa harflarga oʻxshab ketadi);
3. bir-birini kesmaydigan **ikkita har xil juftlik** boʻlishi kerak: `aa` va `bb`.

| Parol | Holat | Nega |
|---|---|---|
| `hijklmmn` | yaroqsiz | `hij` bor, lekin `i` va `l` taqiqlangan |
| `abbceffg` | yaroqsiz | juftliklar bor, ketma-ket uchta harf yoʻq |
| `abbcegjk` | yaroqsiz | faqat bitta juftlik |
| `abcdffaa` | yaroqli | `abc`, `ff`, `aa` |

`abcdefgh` dan keyingi yaroqli parol — `abcdffaa`. `ghijklmn` dan keyingisi — `ghjaabcc`.

**1-qism:** Santaning hozirgi parolidan keyingi yaroqli parol qaysi?

**2-qism:** u ham muddati oʻtdi. Undan keyingisi qaysi?

---

## Oddiy tilda

Avtomobil spidometridagi probeg hisoblagichini eslang: `0 0 9 9`. Bir kilometr qoʻshilsa, oxirgi `9` nolga qaytadi va chapdagi raqam oshadi. U ham `9` boʻlgani uchun nolga qaytadi va yana chapga oʻtadi: `0 1 0 0`. Bu **koʻchirish** (carry) deyiladi.

Santaning paroli xuddi shunday hisoblagich, faqat gʻildiraklarda 0–9 raqamlar emas, `a`–`z` harflar. 10 ta raqam emas, 26 ta harf. Shuning uchun bu **26 lik sanoq tizimi** deyiladi. `z` bu yerda `9` ning vazifasini bajaradi.

---

## Yechim: oshir, tekshir, takrorla

Oshirish funksiyasi oʻngdan chapga yuradi:

```python
def increment(pw: str) -> str:
    chars = list(pw)                 # satr oʻzgarmas, roʻyxatga oʻgiramiz
    i = len(chars) - 1
    while i >= 0:
        if chars[i] == "z":
            chars[i] = "a"           # koʻchirish: chapga oʻtamiz
            i -= 1
        else:
            chars[i] = chr(ord(chars[i]) + 1)
            if chars[i] in "iol":    # taqiqlangan harfni darrov oʻtkazamiz
                chars[i] = chr(ord(chars[i]) + 1)
            break
    return "".join(chars)
```

`ord` harfning raqamli kodini beradi, `chr` esa koddan harfni qaytaradi. `ord("a") + 1` — bu `b` ning kodi.

Keyin oddiy sikl: oshiramiz va qoidalarni tekshiramiz, toki parol yaroqli boʻlguncha.

```python
def next_password(pw: str) -> str:
    pw = skip_forbidden(increment(pw))
    while not is_valid(pw):
        pw = increment(pw)
    return pw
```

Muhim nozik joy: sikl avval **bir marta oshiradi**, keyin tekshiradi. 1-qism javobi oʻzi yaroqli. Agar avval tekshirsak, 2-qism oʻsha parolni qaytarib berardi. 2-qism shuning uchun shunchaki `next_password(next_password(x))`.

### Katta sakrash

`skip_forbidden` vaqtni juda tejaydi. `ghijklmn` da `i` bor. `i` qatnashgan har qanday parol yaroqsiz, shuning uchun `ghi.....` bilan boshlanadigan barcha variantlarni tekshirishning keragi yoʻq. Funksiya birinchi `i` ni `j` ga oshiradi va oʻng tomonni `a` bilan toʻldiradi: `ghjaaaaa`. Bitta qadamda millionlab nomzod tashlab yuboriladi.

<!-- animatsiya -->

---

## Toʻrt til, bitta gʻoya

**Go** va **Rust**'da parol baytlar massivi va uni joyida oʻzgartirish tabiiy. Rust'da oshirish `iter_mut().rev()` bilan oʻngdan chapga yuradi. Ketma-ket uchta harf esa `windows(3)` bilan tekshiriladi: u massivdan uzunligi 3 boʻlgan barcha "derazalar"ni beradi.

**Java**'dagi eski yechimda ikkita saboq bor.

Birinchisi — nom. U yerdagi `isValidPassword` funksiyasi parol **yaroqsiz** boʻlsa `true` qaytaradi. `while (isValidPassword(...))` aslida "yaroqsiz ekan, davom et" degani. Kod ishlaydi, lekin oʻqigan odam teskarisini tushunadi. Python, Go va Rust portlarida nom toʻgʻrilangan: `is_valid` rostdan "yaroqli" degani.

Ikkinchisi — juftliklar regex'i: `(\w)\1.*(\w)\2`. U ikki juftlik ustma-ust tushmasligini taʼminlaydi, lekin ularning **har xil** boʻlishini talab qilmaydi. `aaxaa` ham bu tekshiruvdan oʻtadi, holbuki unda bitta xil juftlik ikki marta bor. Boshqa portlar topilgan juftlik harflarini toʻplamga yigʻadi va kamida ikkitasi borligini tekshiradi. Koʻp kirish maʼlumotlarida ikkala usul bir xil javob beradi, lekin har doim emas.

Java oshirishni rekursiya va `substring` bilan qiladi. Ishlaydi, lekin har qadamda yangi satrlar yaratiladi. Repodagi oʻlchovlarda bu kun Rust'da 21 ms, Go'da 50 ms, Java'da 164 ms, Python'da 791 ms oladi.

---

## Hayotda bu gʻoya qayerda ishlaydi

### 1. Excel ustunlari: `Z` dan keyin `AA`

Excel'da ustunlar `A`, `B`, …, `Z`, keyin `AA`, `AB`, …, `AZ`, `BA` deb nomlanadi. Bu ham 26 lik sanoq, faqat bitta farqi bor: unda "nol" yoʻq. Shuning uchun ustun raqamini nomga aylantirishda klassik `n % 26` yetmaydi, oldin bittani ayirish kerak:

```python
def column_name(n: int) -> str:
    s = ""
    while n:
        n, r = divmod(n - 1, 26)
        s = chr(ord("A") + r) + s
    return s
```

`column_name(27)` → `AA`, `column_name(703)` → `AAA`. Excel varagʻida 16 384 ta ustun bor, va bu funksiya oxirgisi uchun `XFD` qaytaradi. Hisobotni Excel'ga eksport qiladigan backend yozsangiz, bu funksiya albatta kerak boʻladi.

### 2. Davlat raqamlari va seriya raqamlari

Avtomobil raqamlari, hujjat seriyalari va buyurtma kodlari koʻpincha harf va raqam aralash, ketma-ket beriladi. "Keyingi raqam qaysi?" degan savol 11-kundagi `increment` ning oʻzi: oʻngdan boshlab oshir, toʻlib qolsa koʻchir. Chalkashlik tugʻdiradigan harflarni (`O` va `0`, `I` va `1`) tashlab yuborish qoidasi ham koʻp tizimlarda bor. Bu esa 2-qoidaning aynan oʻzi.

### 3. Qisqa ID'lar

IoT qurilmalarga yoki buyurtmalarga qisqa, oʻqilishi oson ID berish kerak boʻlsa, raqamni 36 lik (0–9 va A–Z) yoki 32 lik tizimga oʻtkazish keng tarqalgan usul. Chalkashtiradigan belgilarni olib tashlangan alifbolar ham bor. Redis'dagi `INCR` hisoblagichi raqamni beradi, uni qisqa matnga aylantirish esa 11-kundagi gʻoya.

---

## Xulosa

- **Harflar ham son boʻla oladi.** Parolni oshirish — 26 lik tizimda bittani qoʻshish va koʻchirish.
- **Yaroqsiz qismni bir sakrashda oʻtkazib yuboring.** Taqiqlangan harf topilsa, undan keyingi hamma variantni tekshirish shart emas.
- **Funksiya nomi u qaytaradigan javobga mos boʻlsin.** Teskari nom kodni ishlatadi, lekin oʻqiganni chalgʻitadi.
- **Regex "nima" ni tekshiradi, "qanday farqli" ni emas.** Juftliklar har xil boʻlishi kerak boʻlsa, buni alohida tekshiring.

---

**Sizga savol:** loyihangizda `is...` yoki `has...` bilan boshlanib, aslida teskarisini qaytaradigan funksiya bormi?

*Keyingi maqola — 12-kun: JSON ichidagi sonlar, rekursiya va «red» obyektlar.*
