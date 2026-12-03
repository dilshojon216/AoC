// 1-qism: 3 ta unli, ketma-ket ikki bir xil harf, taqiqlangan juftlik yo'q
fn is_nice_part1(s: &str) -> bool {
    let b = s.as_bytes();
    let vowels = b.iter().filter(|c| b"aeiou".contains(c)).count();
    let has_double = b.windows(2).any(|w| w[0] == w[1]);
    let has_forbidden = ["ab", "cd", "pq", "xy"].iter().any(|f| s.contains(f));
    vowels >= 3 && has_double && !has_forbidden
}

// 2-qism: juftlik ikki marta (ustma-ust emas) va x?x ko'rinishi.
// std da regex yo'q, shuning uchun baytlar bilan qo'lda tekshiramiz.
fn is_nice_part2(s: &str) -> bool {
    let b = s.as_bytes();
    let pair_twice =
        (0..b.len().saturating_sub(1)).any(|i| b[i + 2..].windows(2).any(|w| w == &b[i..i + 2]));
    let repeat_gap = b.windows(3).any(|w| w[0] == w[2]);
    pair_twice && repeat_gap
}

pub fn part1(input: &str) -> String {
    input
        .lines()
        .filter(|l| is_nice_part1(l))
        .count()
        .to_string()
}

pub fn part2(input: &str) -> String {
    input
        .lines()
        .filter(|l| is_nice_part2(l))
        .count()
        .to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert!(is_nice_part1("ugknbfddgicrmopn"));
        assert!(is_nice_part1("aaa"));
        assert!(!is_nice_part1("jchzalrnumimnmhp"));
        assert!(!is_nice_part1("haegwjzuvuyypxyu"));
        assert!(!is_nice_part1("dvszwmarrgswjxmb"));
        assert!(is_nice_part2("qjhvhtzxzqqjkmpb"));
        assert!(is_nice_part2("xxyxx"));
        assert!(!is_nice_part2("uurcxstgmygtbstg"));
        assert!(!is_nice_part2("ieodomkazucvgmuy"));
        assert!(!is_nice_part2("aaa")); // "aa" ustma-ust, hisobga olinmaydi
    }
}
