//! AoC 2015 - Day 21: RPG Simulator 20XX

fn numbers(input: &str) -> Vec<i64> {
    input
        .split(|c: char| !c.is_ascii_digit())
        .filter_map(|s| s.parse().ok())
        .collect()
}

fn wins(hp: i64, damage: i64, armor: i64, boss: (i64, i64, i64)) -> bool {
    let mine = (damage - boss.2).max(1);
    let his = (boss.1 - armor).max(1);
    // nechta zarbada o'ldirishini solishtiramiz (o'yinchi birinchi uradi)
    (boss.0 + mine - 1) / mine <= (hp + his - 1) / his
}

// (eng arzon g'alaba, eng qimmat mag'lubiyat)
fn costs(input: &str) -> (i64, i64) {
    let n = numbers(input);
    let boss = (n[0], n[1], n[2]);
    // (narx, zarar, zirh)
    let weapons = [(8, 4, 0), (10, 5, 0), (25, 6, 0), (40, 7, 0), (74, 8, 0)];
    let armors = [(0, 0, 0), (13, 0, 1), (31, 0, 2), (53, 0, 3), (75, 0, 4), (102, 0, 5)];
    // 0-indeks "uzuk yo'q"
    let rings = [(0, 0, 0), (25, 1, 0), (50, 2, 0), (100, 3, 0), (20, 0, 1), (40, 0, 2), (80, 0, 3)];
    let (mut best, mut worst) = (i64::MAX, 0);
    for w in weapons {
        for a in armors {
            for (i, x) in rings.iter().enumerate() {
                for (j, y) in rings.iter().enumerate() {
                    // bir xil uzukni ikki marta olib bo'lmaydi
                    if i == j && i != 0 {
                        continue;
                    }
                    let cost = w.0 + a.0 + x.0 + y.0;
                    if wins(100, w.1 + a.1 + x.1 + y.1, w.2 + a.2 + x.2 + y.2, boss) {
                        best = best.min(cost);
                    } else {
                        worst = worst.max(cost);
                    }
                }
            }
        }
    }
    (best, worst)
}

pub fn part1(input: &str) -> String {
    costs(input).0.to_string()
}

pub fn part2(input: &str) -> String {
    costs(input).1.to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        assert!(wins(8, 5, 5, (12, 7, 2)));
    }
}
