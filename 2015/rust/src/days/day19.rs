//! AoC 2015 - Day 19: Medicine for Rudolph
use std::collections::{HashMap, HashSet};

// Qoidalar va molekula (oxirgi qator)
fn parse(input: &str) -> (Vec<(&str, &str)>, &str) {
    let rules = input
        .lines()
        .filter_map(|l| l.trim().split_once(" => "))
        .collect();
    let molecule = input.trim().lines().last().unwrap_or("").trim();
    (rules, molecule)
}

// Bitta almashtirish bilan hosil bo'ladigan barcha HAR XIL molekulalar
fn replace_once(rules: &[(&str, &str)], molecule: &str) -> HashSet<String> {
    let mut result = HashSet::new();
    for &(from, to) in rules {
        // from ning har bir uchrashi (ustma-ust tushsa ham) alohida variant
        for (i, _) in molecule.char_indices() {
            if molecule[i..].starts_with(from) {
                result.insert(format!(
                    "{}{}{}",
                    &molecule[..i],
                    to,
                    &molecule[i + from.len()..]
                ));
            }
        }
    }
    result
}

pub fn part1(input: &str) -> String {
    let (rules, molecule) = parse(input);
    replace_once(&rules, molecule).len().to_string()
}

// "CRnAr" -> ["C", "Rn", "Ar"]; "e" alohida atom
fn atoms(molecule: &str) -> Vec<String> {
    let mut out: Vec<String> = Vec::new();
    for c in molecule.chars() {
        match out.last_mut() {
            Some(last) if c.is_ascii_lowercase() && c != 'e' => last.push(c),
            _ => out.push(c.to_string()),
        }
    }
    out
}

fn relax(cell: &mut HashMap<String, u32>, symbol: &str, cost: u32) -> bool {
    if cell.get(symbol).is_some_and(|&old| old <= cost) {
        return false;
    }
    cell.insert(symbol.to_string(), cost);
    true
}

// CYK: table[i][n] = i dan boshlangan n ta atomni qaysi belgidan, necha qadamda yasash mumkin
fn min_steps(rules: &[(&str, &str)], molecule: &str) -> Option<u32> {
    let mut binary: HashMap<(String, String), Vec<(String, u32)>> = HashMap::new(); // A -> B C
    let mut unit: HashMap<String, Vec<String>> = HashMap::new(); // A -> B (1 qadam)
    for &(from, to) in rules {
        let mut parts = atoms(to);
        if parts.len() == 1 {
            unit.entry(parts.remove(0))
                .or_default()
                .push(from.to_string());
            continue;
        }
        let (mut head, mut cost) = (from.to_string(), 1);
        // Uzun o'ng tomon zanjirga bo'linadi; narx faqat birinchi bo'g'inda
        while parts.len() > 2 {
            let first = parts.remove(0);
            let rest = parts.join("+");
            binary
                .entry((first, rest.clone()))
                .or_default()
                .push((head, cost));
            (head, cost) = (rest, 0);
        }
        binary
            .entry((parts[0].clone(), parts[1].clone()))
            .or_default()
            .push((head, cost));
    }

    let tokens = atoms(molecule);
    let size = tokens.len();
    let mut table: Vec<Vec<HashMap<String, u32>>> = vec![vec![HashMap::new(); size + 1]; size];
    for n in 1..=size {
        for i in 0..=size - n {
            let mut cell = HashMap::new();
            if n == 1 {
                cell.insert(tokens[i].clone(), 0);
            }
            for k in 1..n {
                let (left, right) = (&table[i][k], &table[i + k][n - k]);
                if left.is_empty() || right.is_empty() {
                    continue;
                }
                for (b, cb) in left {
                    for (c, cc) in right {
                        if let Some(heads) = binary.get(&(b.clone(), c.clone())) {
                            for (a, w) in heads {
                                relax(&mut cell, a, cb + cc + w);
                            }
                        }
                    }
                }
            }
            let mut todo: Vec<String> = cell.keys().cloned().collect();
            while let Some(b) = todo.pop() {
                for a in unit.get(&b).into_iter().flatten() {
                    let cost = cell[&b] + 1;
                    if relax(&mut cell, a, cost) {
                        todo.push(a.clone());
                    }
                }
            }
            table[i][n] = cell;
        }
    }
    table.first()?.get(size)?.get("e").copied()
}

pub fn part2(input: &str) -> String {
    let (rules, molecule) = parse(input);
    min_steps(&rules, molecule).map_or("-1".to_string(), |s| s.to_string())
}

#[cfg(test)]
mod tests {
    use super::*;

    const RULES: &str = "H => HO\nH => OH\nO => HH\n\n";

    #[test]
    fn example() {
        assert_eq!(part1(&format!("{RULES}HOH")), "4");
        assert_eq!(part1(&format!("{RULES}HOHOHO")), "7");
        assert_eq!(part1("H => OO\n\nH2O"), "1");
        assert_eq!(part2(&format!("e => H\ne => O\n{RULES}HOH")), "3");
        assert_eq!(part2(&format!("e => H\ne => O\n{RULES}HOHOHO")), "6");
    }
}
