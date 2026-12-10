/// Panellar rasm ko'rinishida: bo'sh joy (' ') — tugma yo'q
const SQUARE: [&str; 3] = ["123", "456", "789"];
const DIAMOND: [&str; 5] = ["  1  ", " 234 ", "56789", " ABC ", "  D  "];

/// Har bir qator oxirida turgan tugmani yig'adi
fn press(input: &str, pad: &[&str]) -> String {
    let pad: Vec<&[u8]> = pad.iter().map(|line| line.as_bytes()).collect();
    // 5 tugmasidan boshlaymiz
    let mut row = pad.iter().position(|line| line.contains(&b'5')).expect("5 yo'q");
    let mut col = pad[row].iter().position(|&b| b == b'5').unwrap();
    let mut code = String::new();
    for line in input.split_whitespace() {
        for letter in line.bytes() {
            // usize manfiy bo'lolmaydi: 0 dan chiqib ketsa wrapping juda katta son beradi
            let (r, c) = match letter {
                b'U' => (row.wrapping_sub(1), col),
                b'D' => (row + 1, col),
                b'L' => (row, col.wrapping_sub(1)),
                b'R' => (row, col + 1),
                _ => panic!("noma'lum harf"),
            };
            // panel ichida va u yerda tugma bo'lsagina yuramiz, aks holda joyida qolamiz
            if pad.get(r).and_then(|line| line.get(c)).is_some_and(|&b| b != b' ') {
                (row, col) = (r, c);
            }
        }
        // qator tugadi: shu tugmani yozamiz
        code.push(pad[row][col] as char);
    }
    code
}

pub fn part1(input: &str) -> String {
    press(input, &SQUARE)
}

pub fn part2(input: &str) -> String {
    press(input, &DIAMOND)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        // o'zimiz tuzgan misol
        let input = "RRDD\nLLUUL\nDRDRDR\nUUULD";
        assert_eq!(part1(input), "9195");
        assert_eq!(part2(input), "D6D6");
    }
}
