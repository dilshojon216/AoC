//! AoC 2015 - Day 16: Aunt Sue

// MFCSAM ko'rsatgan natija
const TAPE: [(&str, u32); 10] = [
    ("children", 3),
    ("cats", 7),
    ("samoyeds", 2),
    ("pomeranians", 3),
    ("akitas", 0),
    ("vizslas", 0),
    ("goldfish", 5),
    ("trees", 3),
    ("cars", 2),
    ("perfumes", 1),
];

fn tape(key: &str) -> Option<u32> {
    TAPE.iter().find(|(k, _)| *k == key).map(|&(_, v)| v)
}

fn exact(key: &str, have: u32) -> bool {
    tape(key) == Some(have)
}

// "Sue 1: cars: 9, akitas: 3, goldfish: 0" -> (1, [("cars", 9), ...])
fn parse(line: &str) -> Option<(u32, Vec<(&str, u32)>)> {
    let (head, rest) = line.split_once(": ")?;
    let n = head.strip_prefix("Sue ")?.parse().ok()?;
    let props = rest
        .split(", ")
        .filter_map(|p| {
            let (k, v) = p.split_once(": ")?;
            Some((k, v.parse().ok()?))
        })
        .collect();
    Some((n, props))
}

// Xotirada yo'q narsalar tekshirilmaydi: faqat ma'lumlari mos kelsa yetarli
fn find(input: &str, ok: fn(&str, u32) -> bool) -> Option<u32> {
    input
        .lines()
        .filter_map(parse)
        .find(|(_, props)| props.iter().all(|&(k, v)| ok(k, v)))
        .map(|(n, _)| n)
}

pub fn part1(input: &str) -> String {
    find(input, exact).map_or("-1".to_string(), |n| n.to_string())
}

// cats/trees -> ko'proq, pomeranians/goldfish -> kamroq, qolganlari aynan teng
fn ranged(key: &str, have: u32) -> bool {
    match (key, tape(key)) {
        ("cats" | "trees", Some(t)) => have > t,
        ("pomeranians" | "goldfish", Some(t)) => have < t,
        _ => exact(key, have),
    }
}

pub fn part2(input: &str) -> String {
    find(input, ranged).map_or("-1".to_string(), |n| n.to_string())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn matching() {
        let input = "Sue 1: cars: 9, akitas: 3, goldfish: 0\nSue 2: cats: 7, trees: 3, cars: 2";
        assert_eq!(part1(input), "2");
        // 2-qismda cats: 7 endi mos emas (7 dan ko'p bo'lishi kerak)
        assert_eq!(
            part2("Sue 1: cats: 8, trees: 4, goldfish: 4\nSue 2: cats: 7, trees: 3, cars: 2"),
            "1"
        );
    }
}
