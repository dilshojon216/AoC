// AoC 2015 - Day 12: JSAbacusFramework.io
// serde yo'q, shuning uchun kichik rekursiv JSON o'quvchi yozamiz.

struct Reader<'a> {
    s: &'a [u8],
    pos: usize,
}

impl<'a> Reader<'a> {
    fn peek(&self) -> u8 {
        self.s[self.pos]
    }

    /// Bitta qiymatni o'qiydi va ichidagi sonlar yig'indisini qaytaradi.
    fn value(&mut self, skip_red: bool) -> i64 {
        match self.peek() {
            b'{' => self.object(skip_red),
            b'[' => self.array(skip_red),
            b'"' => {
                self.string();
                0
            }
            _ => self.number(),
        }
    }

    fn number(&mut self) -> i64 {
        let start = self.pos;
        if self.peek() == b'-' {
            self.pos += 1;
        }
        while self.pos < self.s.len() && self.peek().is_ascii_digit() {
            self.pos += 1;
        }
        std::str::from_utf8(&self.s[start..self.pos])
            .unwrap()
            .parse()
            .unwrap()
    }

    fn string(&mut self) -> &'a [u8] {
        self.pos += 1; // "
        let start = self.pos;
        while self.peek() != b'"' {
            self.pos += 1;
        }
        self.pos += 1; // "
        &self.s[start..self.pos - 1]
    }

    fn array(&mut self, skip_red: bool) -> i64 {
        self.pos += 1; // [
        let mut sum = 0;
        while self.peek() != b']' {
            sum += self.value(skip_red);
            if self.peek() == b',' {
                self.pos += 1;
            }
        }
        self.pos += 1; // ]
        sum
    }

    fn object(&mut self, skip_red: bool) -> i64 {
        self.pos += 1; // {
        let (mut sum, mut red) = (0, false);
        while self.peek() != b'}' {
            self.string(); // kalit
            self.pos += 1; // :
            if self.peek() == b'"' {
                red |= self.string() == b"red";
            } else {
                sum += self.value(skip_red);
            }
            if self.peek() == b',' {
                self.pos += 1;
            }
        }
        self.pos += 1; // }
                       // obyektni oxirigacha o'qib bo'lishimiz shart, faqat keyin "red" ni hisobga olamiz
        if skip_red && red {
            0
        } else {
            sum
        }
    }
}

fn solve(input: &str, skip_red: bool) -> i64 {
    Reader {
        s: input.trim().as_bytes(),
        pos: 0,
    }
    .value(skip_red)
}

pub fn part1(input: &str) -> String {
    solve(input, false).to_string()
}

pub fn part2(input: &str) -> String {
    solve(input, true).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn misollar() {
        assert_eq!(solve(r#"[1,2,3]"#, false), 6);
        assert_eq!(solve(r#"{"a":{"b":4},"c":-1}"#, false), 3);
        assert_eq!(solve(r#"[1,{"c":"red","b":2},3]"#, true), 4);
        assert_eq!(solve(r#"{"d":"red","e":[1,2,3,4],"f":5}"#, true), 0);
        assert_eq!(solve(r#"[1,"red",5]"#, true), 6);
    }
}
