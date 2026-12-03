//! AoC 2015 - Day 18: Like a GIF For Your Yard

const STEPS: usize = 100;

type Grid = Vec<Vec<bool>>;

fn parse(input: &str) -> Grid {
    input
        .split_whitespace()
        .map(|line| line.bytes().map(|b| b == b'#').collect())
        .collect()
}

// 8 qo'shnidan nechtasi yoniq; chegaradan tashqaridagilar "o'chiq" hisoblanadi
fn neighbours(g: &Grid, r: usize, c: usize) -> usize {
    let mut n = 0;
    for rr in r.saturating_sub(1)..=(r + 1).min(g.len() - 1) {
        for cc in c.saturating_sub(1)..=(c + 1).min(g[rr].len() - 1) {
            if (rr, cc) != (r, c) && g[rr][cc] {
                n += 1;
            }
        }
    }
    n
}

// Hamma chiroq bir vaqtda yangilanadi: eski to'rdan o'qib, yangi to'rga yozamiz
fn step(g: &Grid) -> Grid {
    (0..g.len())
        .map(|r| {
            (0..g[r].len())
                .map(|c| {
                    let n = neighbours(g, r, c);
                    n == 3 || (n == 2 && g[r][c])
                })
                .collect()
        })
        .collect()
}

// 2-qism: to'rt burchakdagi chiroq doim yoniq (boshida ham, har qadamdan keyin ham)
fn light_corners(g: &mut Grid) {
    let (last_r, last_c) = (g.len() - 1, g[0].len() - 1);
    for (r, c) in [(0, 0), (0, last_c), (last_r, 0), (last_r, last_c)] {
        g[r][c] = true;
    }
}

fn run(input: &str, steps: usize, stuck_corners: bool) -> usize {
    let mut g = parse(input);
    if stuck_corners {
        light_corners(&mut g);
    }
    for _ in 0..steps {
        g = step(&g);
        if stuck_corners {
            light_corners(&mut g);
        }
    }
    g.iter().flatten().filter(|&&b| b).count()
}

pub fn part1(input: &str) -> String {
    run(input, STEPS, false).to_string()
}

pub fn part2(input: &str) -> String {
    run(input, STEPS, true).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    const EXAMPLE: &str = ".#.#.#\n...##.\n#....#\n..#...\n#.#..#\n####..";

    #[test]
    fn example() {
        assert_eq!(run(EXAMPLE, 4, false), 4);
        assert_eq!(run(EXAMPLE, 5, true), 17);
    }
}
