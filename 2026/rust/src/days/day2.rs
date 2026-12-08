//! AoC 2026 - Day 2: Fulminating Farmland

// Nuqtalar shu tartibda takrorlanadi; robot qizildan (r) boshlaydi
const WAYPOINTS: &str = "roygbv";

// cur dan keyingi `color` nuqtasigacha masofa: 1..6 (xuddi shu rangga to'liq sikl = 6)
fn distance(cur: usize, next: usize) -> i64 {
    let n = WAYPOINTS.len();
    match (next + n - cur) % n {
        0 => n as i64,
        d => d as i64,
    }
}

fn total_distance(data: &[&str]) -> i64 {
    let mut total = 0;
    let mut cur = 0;
    for c in data.iter().flat_map(|line| line.chars()) {
        // bo'shliq va qator oxirlari o'tkazib yuboriladi
        if let Some(next) = WAYPOINTS.find(c) {
            total += distance(cur, next);
            cur = next;
        }
    }
    total
}

pub fn solution1(data: &[&str]) -> i64 {
    total_distance(data)
}

// Har qadamda qolgan ranglar ichidan eng uzoq masofa beradiganini tanlaymiz (greedy).
// Masofalar har xil (1..6), shuning uchun tanlov doim yagona.
fn max_distance(data: &[&str]) -> i64 {
    let mut left = [0usize; 6];
    for c in data.iter().flat_map(|line| line.chars()) {
        if let Some(i) = WAYPOINTS.find(c) {
            left[i] += 1;
        }
    }
    let mut total = 0;
    let mut cur = 0;
    while let Some(next) = (0..left.len())
        .filter(|&i| left[i] > 0)
        .max_by_key(|&i| distance(cur, i))
    {
        total += distance(cur, next);
        left[next] -= 1;
        cur = next;
    }
    total
}

pub fn solution2(data: &[&str]) -> i64 {
    max_distance(data)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        // o'zimiz tuzgan misollar
        assert_eq!(solution1(&["gyrbo"]), 19);
        assert_eq!(solution1(&["ooggbb"]), 22);
        assert_eq!(solution1(&["bryvgo"]), 19);
        assert_eq!(solution1(&["bbbbb"]), 28);
        assert_eq!(solution2(&["ggoorr"]), 31);
        assert_eq!(solution2(&["yvyoyr"]), 31);
        assert_eq!(solution2(&["vbbrgggyr"]), 50);
        assert_eq!(solution2(&["ooyyggbbvvrr"]), 67);

    }
}
