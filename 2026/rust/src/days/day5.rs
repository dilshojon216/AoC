use std::collections::HashSet;

fn number(text: &str) -> u64 {
    text.parse().expect("son kutilgan edi")
}

fn press(value: u64, button: &str) -> u64 {
    let op = button.trim_start_matches('[').trim_end_matches(']');
    if op == "oct" {
        number(&format!("{value:o}"))
    } else if op == "bksp" {
        value / 10
    } else if let Some((old, new)) = op.split_once("->") {
        number(&value.to_string().replace(old, new))
    } else if let Some(factor) = op.strip_prefix('*') {
        value * number(factor)
    } else if let Some(divisor) = op.strip_prefix('/') {
        value / number(divisor)
    } else {
        number(&format!("{value}{op}"))
    }
}

const SCREEN_MAX: u64 = 9999;

fn reachable(buttons: &[&str], presses: usize, limit: u64) -> HashSet<u64> {
    let mut seen = HashSet::from([0]);
    let mut frontier = vec![0];
    for _ in 0..presses {
        if frontier.is_empty() {
            break;
        }
        let mut next = Vec::new();
        for &value in &frontier {
            for button in buttons {
                let result = press(value, button);
                if result <= limit && seen.insert(result) {
                    next.push(result);
                }
            }
        }
        frontier = next;
    }
    seen
}

fn total(data: &[&str], presses: usize, limit: u64) -> i64 {
    let buttons: Vec<&str> = data.iter().flat_map(|line| line.split_whitespace()).collect();
    reachable(&buttons, presses, limit).iter().sum::<u64>() as i64
}

pub fn solution1(data: &[&str]) -> i64 {
    total(data, 3, u64::MAX)
}

pub fn solution2(data: &[&str]) -> i64 {
    total(data, usize::MAX, SCREEN_MAX)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn small_buttons() {
        // 0 -> 7 -> 77, 14 -> 777, 147, 154, 28
        assert_eq!(solution1(&["[7] [*2]"]), 7 + 77 + 14 + 777 + 154 + 147 + 28);
    }

    #[test]
    fn screen_limit_stops_search() {
        // 9, 99, 999, 9999; beshinchi bosish ishlamaydi
        assert_eq!(solution2(&["[9]"]), 9 + 99 + 999 + 9999);
    }

    #[test]
    fn replace_drops_leading_zeros() {
        assert_eq!(press(100, "[1->0]"), 0);
        assert_eq!(press(0, "[0->8]"), 8);
    }
}
