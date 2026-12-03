//! AoC 2026 - Day 1: Dusty Shed
use std::collections::HashMap;

// Har bir ID necha marta uchrashini sanaymiz
fn count_ids(data: &[&str]) -> Vec<(i64, usize)> {
    let mut counts: HashMap<i64, usize> = HashMap::new();
    for line in data.iter().map(|l| l.trim()).filter(|l| !l.is_empty()) {
        *counts
            .entry(line.parse().expect("ID son bo'lishi kerak"))
            .or_insert(0) += 1;
    }
    counts.into_iter().collect()
}

pub fn solution1(data: &[&str]) -> i64 {
    // Eng ko'p uchraydigan 3 ta ID ni ko'paytiramiz
    let mut counts = count_ids(data);
    counts.sort_by(|a, b| b.1.cmp(&a.1));
    counts.iter().take(3).map(|(id, _)| id).product()
}

pub fn solution2(data: &[&str]) -> i64 {
    // Eng kam uchraydigan 3 ta ID ni ko'paytiramiz
    let mut counts = count_ids(data);
    counts.sort_by(|a, b| a.1.cmp(&b.1));
    counts.iter().take(3).map(|(id, _)| id).product()
}

#[cfg(test)]
mod tests {
    use super::*;

    const EXAMPLE: &str = "57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76";

    #[test]
    fn example() {
        let data: Vec<&str> = EXAMPLE.split_whitespace().collect();
        assert_eq!(solution1(&data), 186276);
        assert_eq!(solution2(&data), 193050);
    }
}
