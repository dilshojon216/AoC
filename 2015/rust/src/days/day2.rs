/// Har bir "LxWxH" qatorini (l, w, h) ga aylantiradi
fn boxes(input: &str) -> impl Iterator<Item = (u64, u64, u64)> + '_ {
    input.lines().filter(|l| !l.trim().is_empty()).map(|line| {
        let v: Vec<u64> = line.trim().split('x').map(|n| n.parse().unwrap()).collect();
        (v[0], v[1], v[2])
    })
}

pub fn part1(input: &str) -> String {
    boxes(input)
        .map(|(l, w, h)| {
            let sides = [l * w, w * h, h * l];
            // Quti yuzasi + eng kichik tomon (zaxira)
            2 * sides.iter().sum::<u64>() + sides.iter().min().unwrap()
        })
        .sum::<u64>()
        .to_string()
}

pub fn part2(input: &str) -> String {
    // Eng kichik perimetr (2 * ikki kichik o'lcham) + bant uchun hajm
    boxes(input)
        .map(|(l, w, h)| 2 * (l + w + h - l.max(w).max(h)) + l * w * h)
        .sum::<u64>()
        .to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert_eq!(part1("2x3x4"), "58");
        assert_eq!(part1("1x1x10"), "43");
        assert_eq!(part2("2x3x4"), "34");
        assert_eq!(part2("1x1x10"), "14");
    }
}
