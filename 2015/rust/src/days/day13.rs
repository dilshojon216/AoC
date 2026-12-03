// AoC 2015 - Day 13: Knights of the Dinner Table
use std::collections::{BTreeSet, HashMap};

type Happy = HashMap<(String, String), i32>;

fn parse(input: &str) -> (Happy, Vec<String>) {
    let mut happy = Happy::new();
    let mut guests = BTreeSet::new();
    for line in input.lines() {
        // "Alice would gain 54 happiness units by sitting next to Bob."
        let w: Vec<&str> = line
            .trim()
            .trim_end_matches('.')
            .split_whitespace()
            .collect();
        if w.len() < 11 {
            continue;
        }
        let n: i32 = w[3].parse().unwrap();
        let n = if w[2] == "lose" { -n } else { n };
        happy.insert((w[0].to_string(), w[10].to_string()), n);
        guests.insert(w[0].to_string());
    }
    (happy, guests.into_iter().collect())
}

fn score(happy: &Happy, seats: &[String]) -> i32 {
    let get = |a: &String, b: &String| *happy.get(&(a.clone(), b.clone())).unwrap_or(&0);
    (0..seats.len())
        .map(|i| {
            let (a, b) = (&seats[i], &seats[(i + 1) % seats.len()]);
            get(a, b) + get(b, a)
        })
        .sum()
}

/// Doira stol: 0-o'rindagi mehmon joyida, qolganlarini almashtirib aylantiramiz.
fn best(happy: &Happy, seats: &mut Vec<String>, k: usize) -> i32 {
    if k == seats.len() {
        return score(happy, seats);
    }
    let mut top = i32::MIN;
    for i in k..seats.len() {
        seats.swap(k, i);
        top = top.max(best(happy, seats, k + 1));
        seats.swap(k, i); // orqaga qaytarish
    }
    top
}

pub fn part1(input: &str) -> String {
    let (happy, mut guests) = parse(input);
    best(&happy, &mut guests, 1).to_string()
}

pub fn part2(input: &str) -> String {
    // 2-qism: "Me" qo'shiladi, u bilan baxt hammaga 0
    let (happy, mut guests) = parse(input);
    guests.push("Me".to_string());
    best(&happy, &mut guests, 1).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    const MISOL: &str = "Alice would gain 54 happiness units by sitting next to Bob.
Alice would lose 79 happiness units by sitting next to Carol.
Alice would lose 2 happiness units by sitting next to David.
Bob would gain 83 happiness units by sitting next to Alice.
Bob would lose 7 happiness units by sitting next to Carol.
Bob would lose 63 happiness units by sitting next to David.
Carol would lose 62 happiness units by sitting next to Alice.
Carol would gain 60 happiness units by sitting next to Bob.
Carol would gain 55 happiness units by sitting next to David.
David would gain 46 happiness units by sitting next to Alice.
David would lose 7 happiness units by sitting next to Bob.
David would gain 41 happiness units by sitting next to Carol.";

    #[test]
    fn misol() {
        assert_eq!(part1(MISOL), "330");
    }
}
