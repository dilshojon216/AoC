//! AoC 2015 - Day 22: Wizard Simulator 20XX

use std::cmp::Reverse;
use std::collections::{BinaryHeap, HashSet};

fn numbers(input: &str) -> Vec<i64> {
    input
        .split(|c: char| !c.is_ascii_digit())
        .filter_map(|s| s.parse().ok())
        .collect()
}

// tartib muhim: birinchi maydon (spent) bo'yicha saralanadi
#[derive(Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct State {
    spent: i64,
    hp: i64,
    mana: i64,
    boss: i64,
    shield: i64,
    poison: i64,
    recharge: i64,
}

impl State {
    // har navbat boshida ta'sirlar ishlaydi, zirh qiymatini qaytaradi
    fn tick(&mut self) -> i64 {
        let mut armor = 0;
        if self.shield > 0 {
            armor = 7;
            self.shield -= 1;
        }
        if self.poison > 0 {
            self.boss -= 3;
            self.poison -= 1;
        }
        if self.recharge > 0 {
            self.mana += 101;
            self.recharge -= 1;
        }
        armor
    }
}

// Dijkstra: sarflangan mana bo'yicha eng arzon holat birinchi chiqadi
fn cheapest(hp: i64, mana: i64, boss: i64, boss_damage: i64, hard: bool) -> i64 {
    // (narx, zarar, davolash, shield, poison, recharge)
    let spells = [(53, 4, 0, 0, 0, 0), (73, 2, 2, 0, 0, 0), (113, 0, 0, 6, 0, 0),
                  (173, 0, 0, 0, 6, 0), (229, 0, 0, 0, 0, 5)];
    let start = State { spent: 0, hp, mana, boss, shield: 0, poison: 0, recharge: 0 };
    let mut queue = BinaryHeap::from([Reverse(start)]);
    let mut seen = HashSet::new();
    while let Some(Reverse(mut now)) = queue.pop() {
        if now.boss <= 0 {
            return now.spent;
        }
        if !seen.insert(State { spent: 0, ..now }) {
            continue;
        }
        if hard {
            // qiyin rejim: o'yinchi navbati boshida 1 HP ketadi
            now.hp -= 1;
            if now.hp <= 0 {
                continue;
            }
        }
        now.tick(); // o'yinchi navbati
        if now.boss <= 0 {
            return now.spent;
        }
        for (cost, damage, heal, s, p, r) in spells {
            if cost > now.mana || (s > 0 && now.shield > 0) || (p > 0 && now.poison > 0) || (r > 0 && now.recharge > 0) {
                continue;
            }
            let mut next = now;
            next.spent += cost;
            next.mana -= cost;
            next.boss -= damage;
            next.hp += heal;
            next.shield += s;
            next.poison += p;
            next.recharge += r;
            let armor = next.tick(); // boss navbati
            if next.boss > 0 {
                next.hp -= (boss_damage - armor).max(1);
                if next.hp <= 0 {
                    continue;
                }
            }
            queue.push(Reverse(next));
        }
    }
    -1
}

pub fn part1(input: &str) -> String {
    let n = numbers(input);
    cheapest(50, 500, n[0], n[1], false).to_string()
}

pub fn part2(input: &str) -> String {
    let n = numbers(input);
    cheapest(50, 500, n[0], n[1], true).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        assert_eq!(cheapest(10, 250, 13, 8, false), 226);
        assert_eq!(cheapest(10, 250, 14, 8, false), 641);
    }
}
