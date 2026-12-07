use std::collections::HashSet;

/// 0=Shimol 1=Sharq 2=Janub 3=G'arb
const MOVES: [(i32, i32); 4] = [(0, 1), (1, 0), (0, -1), (-1, 0)];

/// Har bir buyruqni (yo'nalish, uzunlik) juftligiga aylantiradi
fn walk(input: &str) -> impl Iterator<Item = (usize, i32)> + '_ {
    input.split(", ").scan(0, |direction, step| {
        let (turn, length) = step.split_at(1);
        // usize manfiy bo'lolmaydi: chapga burilish = +3
        *direction = (*direction + if turn == "R" { 1 } else { 3 }) % 4;
        Some((*direction, length.parse().expect("son emas")))
    })
}

pub fn part1(input: &str) -> String {
    let (x, y) = walk(input).fold((0i32, 0i32), |(x, y), (d, length)| {
        (x + MOVES[d].0 * length, y + MOVES[d].1 * length)
    });
    (x.abs() + y.abs()).to_string()
}

pub fn part2(input: &str) -> String {
    let (mut x, mut y) = (0i32, 0i32);
    let mut visited = HashSet::from([(x, y)]);
    for (d, length) in walk(input) {
        for _ in 0..length {
            x += MOVES[d].0;
            y += MOVES[d].1;
            // insert false qaytarsa, nuqta avval bosilgan
            if !visited.insert((x, y)) {
                return (x.abs() + y.abs()).to_string();
            }
        }
    }
    "-1".to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert_eq!(part1("R4, L2"), "6");
        assert_eq!(part1("L3, L3, L3"), "3");
        assert_eq!(part1("R1, R1, R1, R1, R3"), "3");
        assert_eq!(part2("R5, R2, R2, R5"), "3");
        assert_eq!(part2("R10, R4, R3, R9"), "7");
    }
}
