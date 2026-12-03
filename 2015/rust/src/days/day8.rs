// Qo'shtirnoq ichidagi satr xotirada nechta belgi egallashini sanaymiz
fn memory_len(line: &str) -> usize {
    let body = &line.as_bytes()[1..line.len() - 1];
    let (mut i, mut count) = (0, 0);
    while i < body.len() {
        i += match (body[i], body.get(i + 1)) {
            (b'\\', Some(b'x')) => 4, // \x.. -> bitta belgi
            (b'\\', _) => 2,          // \\ yoki \" -> bitta belgi
            _ => 1,
        };
        count += 1;
    }
    count
}

// " va \ oldiga \ qo'shiladi, atrofiga yangi "" qo'yiladi
fn encoded_len(line: &str) -> usize {
    line.len() + line.bytes().filter(|&b| b == b'"' || b == b'\\').count() + 2
}

pub fn part1(input: &str) -> String {
    let total: usize = input
        .lines()
        .map(|l| l.trim())
        .map(|l| l.len() - memory_len(l))
        .sum();
    total.to_string()
}

pub fn part2(input: &str) -> String {
    let total: usize = input
        .lines()
        .map(|l| l.trim())
        .map(|l| encoded_len(l) - l.len())
        .sum();
    total.to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    // Masaladagi misol: "", "abc", "aaa\"aaa", "\x27"
    const EXAMPLE: &str = "\"\"\n\"abc\"\n\"aaa\\\"aaa\"\n\"\\x27\"";

    #[test]
    fn example() {
        assert_eq!(part1(EXAMPLE), "12");
        assert_eq!(part2(EXAMPLE), "19");
    }
}
