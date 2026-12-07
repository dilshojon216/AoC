use std::collections::HashMap;

type Point = (i64, i64);

enum Rule<'a> {
    Offset(&'a str, i64, i64),
    Between(&'a str, &'a str),
}

fn pair(text: &str) -> Point {
    let (x, y) = text.split_once(',').expect("`x,y` kutilgan edi");
    (x.parse().unwrap(), y.parse().unwrap())
}

/// Yangi nuqta chiqmay qolguncha ko'rsatmalarni takror-takror qo'llaydi.
fn resolve<'a>(data: &[&'a str]) -> HashMap<&'a str, Point> {
    let mut known = HashMap::new();
    let mut pending = Vec::new();
    for line in data {
        let words: Vec<&'a str> = line.split_whitespace().collect();
        match words[..] {
            [name, "is", "at", xy] => {
                known.insert(name, pair(xy));
            }
            [name, "is", "between", a, "and", b] => pending.push((name, Rule::Between(a, b))),
            [name, "is", delta, "from", base] => {
                let (dx, dy) = pair(delta);
                pending.push((name, Rule::Offset(base, dx, dy)));
            }
            _ => {}
        }
    }

    let mut changed = true;
    while changed {
        changed = false;
        for (name, rule) in &pending {
            if known.contains_key(name) {
                continue;
            }
            let point = match *rule {
                Rule::Offset(base, dx, dy) => known.get(base).map(|&(x, y)| (x + dx, y + dy)),
                Rule::Between(a, b) => match (known.get(a), known.get(b)) {
                    (Some(&(ax, ay)), Some(&(bx, by))) => Some(((ax + bx) / 2, (ay + by) / 2)),
                    _ => None,
                },
            };
            if let Some(point) = point {
                known.insert(name, point);
                changed = true;
            }
        }
    }
    known
}

/// Javob "x,y" ko'rinishida; `i64` qaytarish uchun `x * 1_000_000 + y` ga o'ralgan.
pub fn solution1(data: &[&str]) -> i64 {
    let (x, y) = resolve(data)["SHOVEL"];
    x * 1_000_000 + y
}

/// Hisob tub modul bo'yicha: 1/2 ham aniq, yaxlitlash xatosi yo'q.
const MOD: i64 = 1_000_000_007;

type Row<'a> = HashMap<&'a str, i64>;
/// sum(coef * nuqta) = (x, y)
type Equation<'a> = (Row<'a>, Point);

fn add<'a>(row: &mut Row<'a>, name: &'a str, coef: i64) {
    let sum = (row.get(name).copied().unwrap_or(0) + coef).rem_euclid(MOD);
    if sum == 0 {
        row.remove(name);
    } else {
        row.insert(name, sum);
    }
}

fn equation(line: &str) -> Option<Equation<'_>> {
    let words: Vec<&str> = line.split_whitespace().collect();
    let (terms, (x, y)) = match words[..] {
        [name, "is", "at", xy] => (vec![(name, 1)], pair(xy)),
        [name, "is", "between", a, "and", b] => (vec![(name, 2), (a, -1), (b, -1)], (0, 0)),
        [name, "is", delta, "from", base] => (vec![(name, 1), (base, -1)], pair(delta)),
        _ => return None,
    };
    let mut row = Row::new();
    for (name, coef) in terms {
        add(&mut row, name, coef);
    }
    Some((row, (x.rem_euclid(MOD), y.rem_euclid(MOD))))
}

/// target -= factor * other
fn subtract<'a>(target: &mut Equation<'a>, other: &Equation<'a>, factor: i64) {
    for (&name, &coef) in &other.0 {
        add(&mut target.0, name, -(factor * coef % MOD));
    }
    target.1 .0 = (target.1 .0 - factor * other.1 .0 % MOD).rem_euclid(MOD);
    target.1 .1 = (target.1 .1 - factor * other.1 .1 % MOD).rem_euclid(MOD);
}

fn power(mut base: i64, mut exponent: i64) -> i64 {
    let mut result = 1;
    while exponent > 0 {
        if exponent & 1 == 1 {
            result = result * base % MOD;
        }
        base = base * base % MOD;
        exponent >>= 1;
    }
    result
}

/// Gauss-Jordan: bir-biriga bog'liq ko'rsatmalarni ham yechadi.
fn eliminate<'a>(data: &[&'a str]) -> HashMap<&'a str, Point> {
    let mut pivots: HashMap<&'a str, Equation<'a>> = HashMap::new();
    for mut eq in data.iter().filter_map(|&line| equation(line)) {
        let names: Vec<&str> = eq.0.keys().copied().collect();
        for name in names {
            if let (Some(other), Some(&coef)) = (pivots.get(name), eq.0.get(name)) {
                subtract(&mut eq, other, coef);
            }
        }
        let Some(&pivot) = eq.0.keys().next() else {
            assert_eq!(eq.1, (0, 0), "ko'rsatmalar bir-biriga zid");
            continue;
        };
        let inverse = power(eq.0[pivot], MOD - 2);
        eq.0.values_mut().for_each(|c| *c = *c * inverse % MOD);
        eq.1 = (eq.1 .0 * inverse % MOD, eq.1 .1 * inverse % MOD);
        for other in pivots.values_mut() {
            if let Some(&coef) = other.0.get(pivot) {
                subtract(other, &eq, coef);
            }
        }
        pivots.insert(pivot, eq);
    }
    let signed = |v: i64| if v > MOD / 2 { v - MOD } else { v };
    pivots
        .into_iter()
        .filter(|(_, eq)| eq.0.len() == 1)
        .map(|(name, eq)| (name, (signed(eq.1 .0), signed(eq.1 .1))))
        .collect()
}

pub fn solution2(data: &[&str]) -> i64 {
    let (x, y) = eliminate(data)["X"];
    x * 1_000_000 + y
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn solves_circular_rules() {
        // X va Q bir-biriga bog'liq: X = (P + Q) / 2, Q = X + (4, 6)  =>  X = P + (4, 6)
        let notes = ["P is at 10,20", "X is between P and Q", "Q is +4,+6 from X"];
        assert_eq!(solution2(&notes), 14_000_026);
    }

    #[test]
    fn resolves_in_any_order() {
        let notes = [
            "SHOVEL is between P and Q",
            "Q is +4,-2 from P",
            "Q is +0,+0 from NOWHERE",
            "P is at 100,200",
        ];
        assert_eq!(solution1(&notes), 102_000_199);
    }
}
