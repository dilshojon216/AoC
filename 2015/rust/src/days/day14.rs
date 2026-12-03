//! AoC 2015 - Day 14: Reindeer Olympics

const RACE_SECONDS: u32 = 2503;

struct Reindeer {
    speed: u32,
    fly: u32,
    rest: u32,
}

// "Comet can fly 14 km/s for 10 seconds, but then must rest for 127 seconds."
fn parse(input: &str) -> Vec<Reindeer> {
    input
        .lines()
        .filter_map(|line| {
            let w: Vec<&str> = line.split_whitespace().collect();
            Some(Reindeer {
                speed: w.get(3)?.parse().ok()?,
                fly: w.get(6)?.parse().ok()?,
                rest: w.get(13)?.parse().ok()?,
            })
        })
        .collect()
}

// t soniyada bosib o'tilgan masofa: to'liq sikllar + oxirgi chala sikldagi uchish
fn distance(r: &Reindeer, t: u32) -> u32 {
    let cycle = r.fly + r.rest;
    (t / cycle * r.fly + (t % cycle).min(r.fly)) * r.speed
}

fn best_distance(input: &str, t: u32) -> u32 {
    parse(input)
        .iter()
        .map(|r| distance(r, t))
        .max()
        .unwrap_or(0)
}

pub fn part1(input: &str) -> String {
    best_distance(input, RACE_SECONDS).to_string()
}

// Har soniya oxirida peshqadam(lar)ga 1 ochko beriladi
fn best_points(input: &str, t: u32) -> u32 {
    let herd = parse(input);
    let mut points = vec![0u32; herd.len()];
    for s in 1..=t {
        let dists: Vec<u32> = herd.iter().map(|r| distance(r, s)).collect();
        let lead = *dists.iter().max().unwrap_or(&0);
        for (p, &d) in points.iter_mut().zip(&dists) {
            if d == lead {
                *p += 1;
            }
        }
    }
    points.into_iter().max().unwrap_or(0)
}

pub fn part2(input: &str) -> String {
    best_points(input, RACE_SECONDS).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    const EXAMPLE: &str =
        "Comet can fly 14 km/s for 10 seconds, but then must rest for 127 seconds.
Dancer can fly 16 km/s for 11 seconds, but then must rest for 162 seconds.";

    #[test]
    fn example() {
        let herd = parse(EXAMPLE);
        assert_eq!(distance(&herd[0], 1000), 1120);
        assert_eq!(distance(&herd[1], 1000), 1056);
        assert_eq!(distance(&herd[1], 11), 176);
        assert_eq!(best_distance(EXAMPLE, 1000), 1120);
        assert_eq!(best_points(EXAMPLE, 1000), 689);
    }
}
