use std::collections::HashSet;

/// Yo'nalishlar bo'yicha yurib, tashrif buyurilgan uylarni `seen` ga qo'shadi
fn walk(dirs: impl Iterator<Item = char>, seen: &mut HashSet<(i32, i32)>) {
    let (mut x, mut y) = (0, 0);
    seen.insert((x, y));
    for d in dirs {
        match d {
            '^' => y += 1,
            'v' => y -= 1,
            '>' => x += 1,
            '<' => x -= 1,
            _ => continue,
        }
        seen.insert((x, y));
    }
}

pub fn part1(input: &str) -> String {
    let mut seen = HashSet::new();
    walk(input.chars(), &mut seen);
    seen.len().to_string()
}

pub fn part2(input: &str) -> String {
    let mut seen = HashSet::new();
    // Juft qadamlar Santaga, toq qadamlar Robo-Santaga
    walk(input.chars().step_by(2), &mut seen);
    walk(input.chars().skip(1).step_by(2), &mut seen);
    seen.len().to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert_eq!(part1(">"), "2");
        assert_eq!(part1("^>v<"), "4");
        assert_eq!(part1("^v^v^v^v^v"), "2");
        assert_eq!(part2("^v"), "3");
        assert_eq!(part2("^>v<"), "3");
        assert_eq!(part2("^v^v^v^v^v"), "11");
    }
}
