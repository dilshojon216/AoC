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

type Solver = fn(&[&str]) -> String;

// Ko'p kunlarning javobi son: matnga o'giramiz
macro_rules! numeric {
    ($day:ident) => {
        (
            |data| days::$day::solution1(data).to_string(),
            |data| days::$day::solution2(data).to_string(),
        )
    };
}

fn solvers(day: u32) -> Option<(Solver, Solver)> {
    Some(match day {
        1 => numeric!(day1),
        2 => numeric!(day2),
        3 => numeric!(day3),
        4 => numeric!(day4),
        5 => numeric!(day5),
        6 => numeric!(day6),
        7 => numeric!(day7),
        8 => (days::day8::solution1, days::day8::solution2),
        9 => numeric!(day9),
        10 => numeric!(day10),
        11 => numeric!(day11),
        12 => numeric!(day12),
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
