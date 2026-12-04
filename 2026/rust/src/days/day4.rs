//! AoC 2026 - Day 4: Perilous Pier

// p mos keladi, agar i % p bir xil bo'lgan o'rinlardagi har bir ma'lum rang
// shu guruhdagi boshqa ma'lum ranglar bilan bir xil bo'lsa ('?' istalgan rang).
fn fits(code: &[u8], p: usize) -> bool {
    (0..p).all(|start| {
        let mut known = code[start..].iter().step_by(p).filter(|&&c| c != b'?');
        match known.next() {
            Some(first) => known.all(|c| c == first),
            None => true,
        }
    })
}

fn shortest_period(code: &str) -> usize {
    let code = code.as_bytes();
    (1..code.len()).find(|&p| fits(code, p)).unwrap_or(code.len())
}

pub fn solution1(data: &[&str]) -> i64 {
    data.iter()
        .map(|line| line.trim())
        .filter(|line| !line.is_empty())
        .map(|line| shortest_period(line) as i64)
        .sum()
}

// Hamma qatorlar aslida bitta uzun barkod
pub fn solution2(data: &[&str]) -> i64 {
    let code: String = data.iter().map(|line| line.trim()).collect();
    shortest_period(&code) as i64
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        let data = [
            "rgbrgbrgbr",
            "?rv",
            "o??v???y",
            "??bg?v??",
            "??b?????",
            "???",
        ];
        let periods: Vec<usize> = data.iter().map(|c| shortest_period(c)).collect();
        assert_eq!(periods, [3, 2, 5, 4, 1, 1]);
        assert_eq!(solution1(&data), 16);
    }

    #[test]
    fn joined_example() {
        let data = [
            "rro??", "?g", "?g???", "??r?????", "??g?", "??", "yy?v?o", "???v", "b?g??",
            "?y??v?or", "????r?o", "??", "?????", "?r??v?r",
        ];
        assert_eq!(solution2(&data), 16);
    }
}
