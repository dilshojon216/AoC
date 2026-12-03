//! AoC 2015 - Day 20: Infinite Elves and Infinite Houses

pub fn part1(input: &str) -> String {
    let target: usize = input.trim().parse().expect("input son bo'lishi kerak");
    // n-elf n-uyga 10*n beradi, demak javob target/10 dan katta emas
    let limit = target / 10 + 1;
    let mut houses = vec![0usize; limit + 1];
    // Sieve: har bir elfni o'zi boradigan uylarga yuritamiz
    for elf in 1..=limit {
        for house in (elf..=limit).step_by(elf) {
            houses[house] += elf * 10;
        }
    }
    (1..=limit)
        .find(|&n| houses[n] >= target)
        .map_or("-1".to_string(), |n| n.to_string())
}

pub fn part2(input: &str) -> String {
    let target: usize = input.trim().parse().expect("input son bo'lishi kerak");
    // Endi sovg'a 11*elf, demak javob target/11 dan katta emas
    let limit = target / 11 + 1;
    let mut houses = vec![0usize; limit + 1];
    for elf in 1..=limit {
        // har bir elf faqat birinchi 50 ta uyiga boradi
        for house in (elf..=limit).step_by(elf).take(50) {
            houses[house] += elf * 11;
        }
    }
    (1..=limit)
        .find(|&n| houses[n] >= target)
        .map_or("-1".to_string(), |n| n.to_string())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        for (target, want) in [("10", "1"), ("70", "4"), ("100", "6"), ("150", "8")] {
            assert_eq!(part1(target), want);
        }
        for (target, want) in [("11", "1"), ("132", "6"), ("150", "8")] {
            assert_eq!(part2(target), want);
        }
    }
}
