//! AoC 2015 - Day 23: Opening the Turing Lock

use std::collections::HashMap;

fn run(input: &str, a: u64) -> (u64, u64) {
    let program: Vec<Vec<String>> = input
        .trim()
        .lines()
        .map(|l| l.replace(',', "").split_whitespace().map(String::from).collect())
        .collect();
    let mut reg: HashMap<&str, u64> = HashMap::from([("a", a), ("b", 0)]);
    let mut i: i64 = 0;
    while i >= 0 && (i as usize) < program.len() {
        let op = &program[i as usize];
        let arg = op[1].as_str();
        let mut step = 1;
        match op[0].as_str() {
            "hlf" => *reg.get_mut(arg).unwrap() /= 2,
            "tpl" => *reg.get_mut(arg).unwrap() *= 3,
            "inc" => *reg.get_mut(arg).unwrap() += 1,
            "jmp" => step = arg.parse().unwrap(),
            "jie" if reg[arg] % 2 == 0 => step = op[2].parse().unwrap(),
            // "one": registr 1 ga teng bo'lsa
            "jio" if reg[arg] == 1 => step = op[2].parse().unwrap(),
            _ => {}
        }
        i += step;
    }
    (reg["a"], reg["b"])
}

pub fn part1(input: &str) -> String {
    run(input, 0).1.to_string()
}

pub fn part2(input: &str) -> String {
    run(input, 1).1.to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        assert_eq!(run("inc a\njio a, +2\ntpl a\ninc a", 0).0, 2);
    }
}
