//! AoC 2015 - Day 25: Let It Snow

fn numbers(input: &str) -> Vec<i64> {
    input
        .split(|c: char| !c.is_ascii_digit())
        .filter_map(|s| s.parse().ok())
        .collect()
}

fn code(row: i64, col: i64) -> i64 {
    const MOD: i64 = 33554393;
    let diagonal = row + col - 1;
    let index = diagonal * (diagonal - 1) / 2 + col;
    // FIRST * MULT^(index-1) mod MOD, darajani tez ko'tarish bilan
    let (mut result, mut base, mut e) = (20151125, 252533, index - 1);
    while e > 0 {
        if e & 1 == 1 {
            result = result * base % MOD;
        }
        base = base * base % MOD;
        e >>= 1;
    }
    result
}

pub fn part1(input: &str) -> String {
    let n = numbers(input);
    code(n[0], n[1]).to_string()
}

pub fn part2(_input: &str) -> String {
    "yo'q (49 yulduz kerak)".to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        assert_eq!(code(1, 1), 20151125);
        assert_eq!(code(2, 1), 31916031);
        assert_eq!(code(6, 6), 27995004);
        assert_eq!(code(4, 2), 32451966);
    }
}
