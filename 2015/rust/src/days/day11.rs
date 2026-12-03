// AoC 2015 - Day 11: Corporate Policy

/// Parolni 26 lik sanoq tizimidagi son kabi bittaga oshiramiz.
fn increment(pw: &mut [u8]) {
    for c in pw.iter_mut().rev() {
        if *c == b'z' {
            *c = b'a'; // ko'chirish: chapdagi harfga o'tamiz
            continue;
        }
        *c += 1;
        if matches!(*c, b'i' | b'o' | b'l') {
            *c += 1; // taqiqlangan harfni darrov o'tkazib yuboramiz
        }
        return;
    }
}

/// Parolda i/o/l bo'lsa, birinchisini oshirib, o'ng tomonini 'a' qilamiz (katta sakrash).
fn skip_forbidden(pw: &mut [u8]) {
    if let Some(k) = pw.iter().position(|c| matches!(c, b'i' | b'o' | b'l')) {
        pw[k] += 1;
        pw[k + 1..].fill(b'a');
    }
}

fn is_valid(pw: &[u8]) -> bool {
    let straight = pw.windows(3).any(|w| w[0] + 1 == w[1] && w[1] + 1 == w[2]);
    let forbidden = pw.iter().any(|c| matches!(c, b'i' | b'o' | b'l'));
    // bir-birini kesmaydigan ikkita turli juftlik
    let mut pairs: Vec<u8> = Vec::new();
    let mut i = 0;
    while i + 1 < pw.len() {
        if pw[i] == pw[i + 1] {
            if !pairs.contains(&pw[i]) {
                pairs.push(pw[i]);
            }
            i += 2;
        } else {
            i += 1;
        }
    }
    straight && !forbidden && pairs.len() >= 2
}

fn next_password(s: &str) -> String {
    let mut pw = s.as_bytes().to_vec();
    increment(&mut pw);
    skip_forbidden(&mut pw);
    while !is_valid(&pw) {
        increment(&mut pw);
    }
    String::from_utf8(pw).unwrap()
}

pub fn part1(input: &str) -> String {
    next_password(input.trim())
}

pub fn part2(input: &str) -> String {
    // 2-qism: 1-qism javobidan keyingi yaroqli parol
    next_password(&next_password(input.trim()))
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn misollar() {
        assert!(!is_valid(b"hijklmmn"));
        assert!(!is_valid(b"abbceffg"));
        assert!(is_valid(b"abcdffaa"));
        assert_eq!(part1("abcdefgh"), "abcdffaa");
        assert_eq!(part1("ghijklmn"), "ghjaabcc");
    }
}
