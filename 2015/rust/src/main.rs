mod days {
    pub mod day1;
    pub mod day10;
    pub mod day11;
    pub mod day12;
    pub mod day13;
    pub mod day14;
    pub mod day15;
    pub mod day16;
    pub mod day17;
    pub mod day18;
    pub mod day19;
    pub mod day2;
    pub mod day20;
    pub mod day21;
    pub mod day22;
    pub mod day23;
    pub mod day24;
    pub mod day25;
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

type Solver = fn(&str) -> String;

fn solvers(day: u32) -> Option<(Solver, Solver)> {
    Some(match day {
        1 => (days::day1::part1, days::day1::part2),
        2 => (days::day2::part1, days::day2::part2),
        3 => (days::day3::part1, days::day3::part2),
        4 => (days::day4::part1, days::day4::part2),
        5 => (days::day5::part1, days::day5::part2),
        6 => (days::day6::part1, days::day6::part2),
        7 => (days::day7::part1, days::day7::part2),
        8 => (days::day8::part1, days::day8::part2),
        9 => (days::day9::part1, days::day9::part2),
        10 => (days::day10::part1, days::day10::part2),
        11 => (days::day11::part1, days::day11::part2),
        12 => (days::day12::part1, days::day12::part2),
        13 => (days::day13::part1, days::day13::part2),
        14 => (days::day14::part1, days::day14::part2),
        15 => (days::day15::part1, days::day15::part2),
        16 => (days::day16::part1, days::day16::part2),
        17 => (days::day17::part1, days::day17::part2),
        18 => (days::day18::part1, days::day18::part2),
        19 => (days::day19::part1, days::day19::part2),
        20 => (days::day20::part1, days::day20::part2),
        21 => (days::day21::part1, days::day21::part2),
        22 => (days::day22::part1, days::day22::part2),
        23 => (days::day23::part1, days::day23::part2),
        24 => (days::day24::part1, days::day24::part2),
        25 => (days::day25::part1, days::day25::part2),
        _ => return None,
    })
}

fn main() {
    println!("AOC 2015");
    println!("Select the desired day!");
    println!("(Just enter an integer between 1-25)");
    let raw = std::env::args().nth(1).unwrap_or_else(|| {
        let mut line = String::new();
        io::stdin().lock().read_line(&mut line).unwrap();
        line
    });
    let Ok(day) = raw.trim().parse::<u32>() else {
        println!("Just enter an integer between 1-25");
        return;
    };
    let Some((part1, part2)) = solvers(day) else {
        println!("Day {day} hali yechilmagan");
        return;
    };
    // Barcha tillar bitta input papkasidan o'qiydi
    let path = PathBuf::from(env!("CARGO_MANIFEST_DIR"))
        .join("../java/src/inputs")
        .join(format!("input{day}.txt"));
    let start = Instant::now();
    let content = std::fs::read_to_string(&path)
        .unwrap_or_else(|e| panic!("{} o'qilmadi: {e}", path.display()));
    let input = content.trim();
    println!("Part 1: {}", part1(input));
    println!("Part 2: {}", part2(input));
    println!("Runtime: {} ms", start.elapsed().as_millis());
}
