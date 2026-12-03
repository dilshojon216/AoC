enum Action {
    On,
    Off,
    Toggle,
}

struct Cmd {
    action: Action,
    x1: usize,
    y1: usize,
    x2: usize,
    y2: usize,
}

// "toggle 0,0 through 999,0" => Cmd { Toggle, 0, 0, 999, 0 }
fn parse(input: &str) -> Vec<Cmd> {
    input
        .lines()
        .map(|line| {
            let (action, rest) = if let Some(r) = line.strip_prefix("turn on ") {
                (Action::On, r)
            } else if let Some(r) = line.strip_prefix("turn off ") {
                (Action::Off, r)
            } else {
                (Action::Toggle, line.strip_prefix("toggle ").unwrap())
            };
            let (a, b) = rest.split_once(" through ").unwrap();
            let xy = |s: &str| {
                let (x, y) = s.split_once(',').unwrap();
                (x.parse().unwrap(), y.parse().unwrap())
            };
            let ((x1, y1), (x2, y2)) = (xy(a), xy(b));
            Cmd {
                action,
                x1,
                y1,
                x2,
                y2,
            }
        })
        .collect()
}

// har bir to'rtburchakdagi chiroqqa f ni qo'llab, yig'indini qaytaradi
fn run(input: &str, f: impl Fn(&Action, u32) -> u32) -> u32 {
    let mut grid = vec![0u32; 1000 * 1000];
    for c in parse(input) {
        for x in c.x1..=c.x2 {
            for y in c.y1..=c.y2 {
                let i = x * 1000 + y;
                grid[i] = f(&c.action, grid[i]);
            }
        }
    }
    grid.iter().sum()
}

pub fn part1(input: &str) -> String {
    run(input, |a, v| match a {
        Action::On => 1,
        Action::Off => 0,
        Action::Toggle => 1 - v,
    })
    .to_string()
}

pub fn part2(input: &str) -> String {
    // yorqinlik: off da 0 dan pastga tushmaydi (saturating_sub)
    run(input, |a, v| match a {
        Action::On => v + 1,
        Action::Off => v.saturating_sub(1),
        Action::Toggle => v + 2,
    })
    .to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        assert_eq!(part1("turn on 0,0 through 999,999"), "1000000");
        assert_eq!(part1("toggle 0,0 through 999,0"), "1000");
        assert_eq!(part2("turn on 0,0 through 0,0"), "1");
        assert_eq!(part2("toggle 0,0 through 999,999"), "2000000");
    }
}
