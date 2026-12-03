//! AoC 2015 - Day 17: No Such Thing as Too Much

const EGGNOG: i32 = 150;

fn parse(input: &str) -> Vec<i32> {
    input
        .split_whitespace()
        .filter_map(|w| w.parse().ok())
        .collect()
}

// sizes[i..] dan "left" litrni aynan to'ldiradigan kombinatsiyalar soni.
// Har bir idish uchun ikki tanlov: olamiz yoki olmaymiz.
fn count(sizes: &[i32], left: i32) -> u32 {
    match (left, sizes.split_first()) {
        (0, _) => 1,
        (l, _) if l < 0 => 0,
        (_, None) => 0,
        (l, Some((&first, rest))) => count(rest, l - first) + count(rest, l),
    }
}

pub fn part1(input: &str) -> String {
    count(&parse(input), EGGNOG).to_string()
}

// Xuddi shu qidiruv, lekin ways[k] = aynan k ta idish bilan to'ldirish usullari soni
fn count_by_size(sizes: &[i32], left: i32, used: usize, ways: &mut [u32]) {
    if left == 0 {
        ways[used] += 1;
        return;
    }
    if left < 0 {
        return;
    }
    if let Some((&first, rest)) = sizes.split_first() {
        count_by_size(rest, left - first, used + 1, ways);
        count_by_size(rest, left, used, ways);
    }
}

// Eng kam idish soni uchun usullar soni: birinchi noldan farqli qiymat
fn min_ways(sizes: &[i32], total: i32) -> u32 {
    let mut ways = vec![0; sizes.len() + 1];
    count_by_size(sizes, total, 0, &mut ways);
    ways.into_iter().find(|&w| w > 0).unwrap_or(0)
}

pub fn part2(input: &str) -> String {
    min_ways(&parse(input), EGGNOG).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        assert_eq!(count(&[20, 15, 10, 5, 5], 25), 4);
        assert_eq!(min_ways(&[20, 15, 10, 5, 5], 25), 3);
    }
}
