//! AoC 2026 - Day 8: Word Pass

fn value<'a>(data: &[&'a str], row: usize) -> &'a str {
    data[row].split(':').nth(1).expect("':' yo'q").trim()
}

// N-qadamda N-harfdan boshlab N ta harf teskari tartibda oxiriga qo'shiladi
fn extend(seed: &str, size: usize) -> Vec<u8> {
    let mut text = seed.as_bytes().to_vec();
    let mut n = 1;
    while text.len() < size {
        for i in (n - 1..2 * n - 1).rev() {
            text.push(text[i]);
        }
        n += 1;
    }
    text
}

pub fn solution1(data: &[&str]) -> String {
    let start: usize = value(data, 1).parse::<usize>().expect("son emas") - 1; // sanoq 1 dan
    let end = start + value(data, 2).parse::<usize>().expect("son emas");
    String::from_utf8_lossy(&extend(value(data, 0), end)[start..end]).into_owned()
}

const SHIFT: u64 = 100_000_000_000_000;

// Cheksiz satrning p-harfi (sanoq 1 dan): qayerdan ko'chirilganini orqaga kuzatamiz
fn letter(seed: &[u8], mut p: u64) -> u8 {
    let len = seed.len() as u64;
    while p > len {
        let m = p - len;
        let mut n = (((8 * m + 1) as f64).sqrt() as u64 - 1) / 2;
        while n * (n + 1) / 2 < m {
            n += 1;
        }
        while n * (n - 1) / 2 >= m {
            n -= 1;
        }
        p = 2 * n - (m - n * (n - 1) / 2);
    }
    seed[p as usize - 1]
}

pub fn solution2(data: &[&str]) -> String {
    let seed = value(data, 0).as_bytes();
    let start = value(data, 1).parse::<u64>().expect("son emas") + SHIFT;
    let length: u64 = value(data, 2).parse().expect("son emas");
    (0..length).map(|i| letter(seed, start + i) as char).collect()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn letter_matches_built_string() {
        let text = extend("xyz", 500);
        for (i, &c) in text.iter().enumerate() {
            assert_eq!(letter(b"xyz", i as u64 + 1), c);
        }
    }

    #[test]
    fn examples() {
        // o'zimiz tuzgan misol
        let data = ["Seed: xyz", "Password start: 10", "Password length: 5"];
        assert_eq!(solution1(&data), "zyzxz");
    }
}
