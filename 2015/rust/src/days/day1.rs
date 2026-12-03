/// "(" bir qavat yuqoriga, ")" bir qavat pastga
fn step(c: char) -> i32 {
    match c {
        '(' => 1,
        ')' => -1,
        _ => 0,
    }
}

pub fn part1(input: &str) -> String {
    input.chars().map(step).sum::<i32>().to_string()
}

pub fn part2(input: &str) -> String {
    let mut floor = 0;
    for (i, c) in input.chars().enumerate() {
        floor += step(c);
        // Birinchi marta yerto'laga (-1) tushgan pozitsiya, 1 dan sanaladi
        if floor == -1 {
            return (i + 1).to_string();
        }
    }
    "-1".to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert_eq!(part1("(())"), "0");
        assert_eq!(part1("))((((("), "3");
        assert_eq!(part1(")())())"), "-3");
        assert_eq!(part2(")"), "1");
        assert_eq!(part2("()())"), "5");
    }
}
