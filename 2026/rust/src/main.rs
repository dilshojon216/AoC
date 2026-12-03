mod days {
    pub mod day1;
    pub mod day10;
    pub mod day11;
    pub mod day12;
    pub mod day2;
    pub mod day3;
    pub mod day4;
    pub mod day5;
    pub mod day6;
    pub mod day7;
    pub mod day8;
    pub mod day9;
}

use std::io::{self, BufRead};
use std::path::PathBuf;
use std::time::Instant;

type Solver = fn(&[&str]) -> i64;

fn solvers(day: u32) -> Option<(Solver, Solver)> {
    Some(match day {
        1 => (days::day1::solution1, days::day1::solution2),
        2 => (days::day2::solution1, days::day2::solution2),
        3 => (days::day3::solution1, days::day3::solution2),
        4 => (days::day4::solution1, days::day4::solution2),
        5 => (days::day5::solution1, days::day5::solution2),
        6 => (days::day6::solution1, days::day6::solution2),
        7 => (days::day7::solution1, days::day7::solution2),
        8 => (days::day8::solution1, days::day8::solution2),
        9 => (days::day9::solution1, days::day9::solution2),
        10 => (days::day10::solution1, days::day10::solution2),
        11 => (days::day11::solution1, days::day11::solution2),
        12 => (days::day12::solution1, days::day12::solution2),
        _ => return None,
    })
}

fn main() {
    println!("AOC 2026");
    println!("Select the desired day!");
    println!("(Just enter an integer between 1-12)");

    // Kun argument sifatida yoki terminaldan kiritiladi
    let raw = std::env::args().nth(1).unwrap_or_else(|| {
        let mut line = String::new();
        io::stdin().lock().read_line(&mut line).unwrap();
        line
    });
    let Ok(day) = raw.trim().parse::<u32>() else {
        println!("Just enter an integer between 1-12");
        return;
    };
    let Some((part1, part2)) = solvers(day) else {
        println!("AoC issues are only for 12 days");
        return;
    };

    // Java bilan bir xil input fayllar ishlatiladi
    let path = PathBuf::from(env!("CARGO_MANIFEST_DIR"))
        .join("../java/src/inputs")
        .join(format!("input{day}.txt"));
    let start = Instant::now();
    let content = std::fs::read_to_string(&path)
        .unwrap_or_else(|e| panic!("{} o'qilmadi: {e}", path.display()));
    let data: Vec<&str> = content.lines().collect();

    println!("PART-1:{}", part1(&data));
    println!("PART-2:{}", part2(&data));
    println!("Runtime: {} ms", start.elapsed().as_millis());
}
