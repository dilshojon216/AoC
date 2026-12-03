// Bir xil raqamlar guruhini "soni + raqam" ga almashtiramiz.
// Vec<u8> bufer: satrni qayta-qayta qo'shmaymiz, faqat oxiriga push qilamiz
fn look_and_say(digits: &[u8]) -> Vec<u8> {
    let mut out = Vec::with_capacity(digits.len() * 2);
    // chunk_by: ketma-ket bir xil elementlarni guruhlaydi
    for run in digits.chunk_by(|a, b| a == b) {
        // guruh uzunligi hech qachon 3 dan oshmaydi, shuning uchun bitta raqam
        out.push(b'0' + run.len() as u8);
        out.push(run[0]);
    }
    out
}

fn play(input: &str, rounds: usize) -> usize {
    let mut s = input.trim().as_bytes().to_vec();
    for _ in 0..rounds {
        s = look_and_say(&s);
    }
    s.len()
}

pub fn part1(input: &str) -> String {
    play(input, 40).to_string()
}

pub fn part2(input: &str) -> String {
    play(input, 50).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        // 1 -> 11 -> 21 -> 1211 -> 111221 -> 312211
        let mut s = b"1".to_vec();
        for want in ["11", "21", "1211", "111221", "312211"] {
            s = look_and_say(&s);
            assert_eq!(s, want.as_bytes());
        }
    }
}
