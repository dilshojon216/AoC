// 2026, 11-kun: Sprawling Warehouse — bitta registrli (acc) dastur

const START: i64 = 2026;

/// Bitta buyruq: `add` bo'lsa acc = acc + x, aks holda acc = x - acc.
/// `cond`: None, Some(('<', y)) yoki Some(('>', y)).
struct Instr {
    add: bool,
    x: i64,
    cond: Option<(char, i64)>,
}

fn parse(data: &[&str]) -> Vec<Instr> {
    data.iter()
        .filter(|line| !line.trim().is_empty())
        .map(|line| {
            let w: Vec<&str> = line.split_whitespace().collect();
            let (add, x) = if w[2] == "acc" {
                (true, w[4].parse().unwrap())
            } else {
                (false, w[2].parse().unwrap())
            };
            let cond = w.iter().position(|&t| t == "if").map(|at| {
                (w[at + 2].chars().next().unwrap(), w[at + 3].parse().unwrap())
            });
            Instr { add, x, cond }
        })
        .collect()
}

fn run(program: &[Instr], mut acc: i64) -> i64 {
    for ins in program {
        let ok = match ins.cond {
            Some(('<', y)) => acc < y,
            Some((_, y)) => acc > y,
            None => true,
        };
        if ok {
            acc = if ins.add { acc + ins.x } else { ins.x - acc };
        }
    }
    acc
}

pub fn solution1(data: &[&str]) -> i64 {
    run(&parse(data), START)
}

const INF: i64 = 1_000_000_000_000_000_000;

/// Kesishgan yoki yonma-yon oraliqlarni birlashtiradi
fn merge(mut spans: Vec<(i64, i64)>) -> Vec<(i64, i64)> {
    spans.sort_unstable();
    let mut out: Vec<(i64, i64)> = Vec::with_capacity(spans.len());
    for (a, b) in spans {
        match out.last_mut() {
            Some(last) if a <= last.1 + 1 => last.1 = last.1.max(b),
            _ => out.push((a, b)),
        }
    }
    out
}

fn clip(spans: &[(i64, i64)], lo: i64, hi: i64, out: &mut Vec<(i64, i64)>) {
    for &(a, b) in spans {
        let (a, b) = (a.max(lo), b.min(hi));
        if a <= b {
            out.push((a, b));
        }
    }
}

/// Oxiridan boshiga: qaysi boshlang'ich qiymatlar `target`ga olib keladi
fn preimage(program: &[Instr], target: i64) -> Vec<(i64, i64)> {
    let mut spans = vec![(target, target)];
    for ins in program.iter().rev() {
        let moved: Vec<(i64, i64)> = spans
            .iter()
            .map(|&(a, b)| if ins.add { (a - ins.x, b - ins.x) } else { (ins.x - b, ins.x - a) })
            .collect();
        spans = match ins.cond {
            None => merge(moved),
            Some((sign, y)) => {
                let (run, skip) = if sign == '<' {
                    ((-INF, y - 1), (y, INF))
                } else {
                    ((y + 1, INF), (-INF, y))
                };
                let mut next = Vec::new();
                clip(&spans, skip.0, skip.1, &mut next);
                clip(&moved, run.0, run.1, &mut next);
                merge(next)
            }
        };
    }
    spans
}

pub fn solution2(data: &[&str]) -> i64 {
    preimage(&parse(data), START).iter().map(|&(a, b)| b - a + 1).sum()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn small_program() {
        let data = ["acc = acc + 10", "acc = 100 - acc if acc > 50", "acc = acc + 7 if acc > 70"];
        assert_eq!(solution1(&data), -1936);
        // 2026 ga olib keladiganlar: 2025, 2026, 2974, 2975
        assert_eq!(solution2(&["acc = 5000 - acc if acc > 2500", "acc = acc + 1 if acc < 2026"]), 4);
    }
}
