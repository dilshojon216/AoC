use md5::{Digest, Md5};
use std::io::Write;

/// key+n ning MD5 hashi `zeros` ta hex nol bilan boshlanadigan eng kichik n
fn mine(key: &str, zeros: usize, start: u64) -> u64 {
    // Kalit qismini bir marta hasherga beramiz, keyin nusxalaymiz
    let mut base = Md5::new();
    base.update(key.as_bytes());
    let mut buf = Vec::with_capacity(20);
    let mut n = start;
    loop {
        buf.clear();
        write!(buf, "{n}").unwrap();
        let mut h = base.clone();
        h.update(&buf);
        let sum = h.finalize();
        if leading_zeros(&sum, zeros) {
            return n;
        }
        n += 1;
    }
}

/// Har bir bayt = 2 hex belgi; satrga aylantirmasdan tekshiramiz
fn leading_zeros(sum: &[u8], zeros: usize) -> bool {
    sum[..zeros / 2].iter().all(|&b| b == 0) && (zeros % 2 == 0 || sum[zeros / 2] >> 4 == 0)
}

pub fn part1(input: &str) -> String {
    mine(input, 5, 0).to_string()
}

pub fn part2(input: &str) -> String {
    // 6 nolli hash 5 nolli ham bo'ladi — 1-qism javobidan davom etamiz
    mine(input, 6, mine(input, 5, 0)).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert_eq!(part1("abcdef"), "609043");
        assert_eq!(part1("pqrstuv"), "1048970");
    }
}
