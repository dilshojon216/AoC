mod days {
    pub mod day1;
    pub mod day2;
}

use std::path::PathBuf;
use std::time::Instant;

type Solver = fn(&str) -> String;

fn solvers(day: u32) -> Option<(Solver, Solver)> {
    Some(match day {
        1 => (days::day1::part1, days::day1::part2),
        2 => (days::day2::part1, days::day2::part2),
        _ => return None,
    })
}

fn main() {
    let day: u32 = std::env::args().nth(1).and_then(|a| a.parse().ok()).unwrap_or(0);
    let Some((part1, part2)) = solvers(day) else {
        println!("Ishlatish: cargo run --release -- <kun>");
        return;
    };
    // Barcha tillar bitta input papkasidan o'qiydi
    let path = PathBuf::from(env!("CARGO_MANIFEST_DIR"))
        .join(format!("../java/src/inputs/input{day}.txt"));
    let input = std::fs::read_to_string(&path).expect("input o'qilmadi");
    let input = input.trim();
    let start = Instant::now();
    println!("Part 1: {}", part1(input));
    println!("Part 2: {}", part2(input));
    println!("Runtime: {} ms", start.elapsed().as_millis());
}
