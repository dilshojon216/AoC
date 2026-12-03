//! AoC 2026 - Day 3: Foggy Forest
use std::collections::HashSet;

// Yuqori tomonni tanlaymiz (bir qatordagi ikki daraxt, oralig'i d),
// keyin d qator pastda o'sha ikki ustunda ham daraxt borligini tekshiramiz.
fn count_squares(data: &[&str]) -> i64 {
    let grid: Vec<Vec<bool>> = data
        .iter()
        .map(|l| l.trim())
        .filter(|l| !l.is_empty())
        .map(|l| l.bytes().map(|b| b == b'#').collect())
        .collect();
    let mut count = 0;
    for (r, row) in grid.iter().enumerate() {
        let trees: Vec<usize> = (0..row.len()).filter(|&c| row[c]).collect();
        for (i, &a) in trees.iter().enumerate() {
            for &b in &trees[i + 1..] {
                match grid.get(r + (b - a)) {
                    Some(below) if below[a] && below[b] => count += 1,
                    Some(_) => {}
                    None => break, // b kattalashsa, yanada pastga chiqib ketadi
                }
            }
        }
    }
    count
}

pub fn solution1(data: &[&str]) -> i64 {
    count_squares(data)
}

// Har qanday burilishdagi kvadratlar: p -> q ni tomon deb olamiz,
// qolgan ikki burchak shu vektorni 90 gradusga burish bilan topiladi.
fn count_rotated_squares(data: &[&str]) -> i64 {
    let trees: HashSet<(i32, i32)> = data
        .iter()
        .map(|l| l.trim())
        .filter(|l| !l.is_empty())
        .enumerate()
        .flat_map(|(r, line)| {
            line.bytes()
                .enumerate()
                .filter(|&(_, b)| b == b'#')
                .map(move |(c, _)| (r as i32, c as i32))
        })
        .collect();
    let mut found = 0;
    for &(pr, pc) in &trees {
        for &(qr, qc) in &trees {
            let (dr, dc) = (qr - pr, qc - pc);
            if (dr, dc) != (0, 0)
                && trees.contains(&(qr + dc, qc - dr))
                && trees.contains(&(pr + dc, pc - dr))
            {
                found += 1;
            }
        }
    }
    // Har bir kvadrat 4 ta tomoni orqali 4 marta sanaladi
    found / 4
}

pub fn solution2(data: &[&str]) -> i64 {
    count_rotated_squares(data)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn examples() {
        let cases: [(&[&str], i64); 10] = [
            (&["#...#", ".....", ".....", ".....", "#...#"], 1),
            (&[".#..#", ".....", ".....", ".#..#", "....."], 1),
            (&[".....", ".....", ".##..", ".##..", "....."], 1),
            (&["#.###", ".##.#", "##.##", ".#.#.", ".##.#"], 1),
            (&["#..#", ".##.", ".##.", "#..#"], 2),
            (&["#...#", ".....", "..#.#", ".....", "#.#.#"], 2),
            (
                &[
                    "#...#..", ".......", "..#...#", ".......", "#...#..", ".......", "..#...#",
                ],
                2,
            ),
            (&[".##..", ".##.#", ".....", "#.##.", "..##."], 2),
            (&["#.#.#", ".....", "#.#.#", ".....", "#.#.#"], 5),
            (&["#####", "#####", "#####", "#####", "#####"], 30),
        ];
        for (map, expected) in cases {
            assert_eq!(solution1(map), expected, "{map:?}");
        }
    }

    #[test]
    fn rotated_examples() {
        let cases: [(&[&str], i64); 8] = [
            (&["#...#", ".....", ".....", ".....", "#...#"], 1),
            (&[".#...", "....#", ".....", "#....", "...#."], 1),
            (&["..#..", ".....", "#...#", ".....", "..#.."], 1),
            (
                &[
                    "....#..", ".......", "#......", ".......", "......#", ".......", "..#....",
                ],
                1,
            ),
            (
                &[
                    "#..#..#", ".......", ".......", "#..#..#", ".......", ".......", "#..#..#",
                ],
                6,
            ),
            (
                &[
                    "..#....", "....#..", ".#....#", "...#...", "#....#.", "..#....", "....#..",
                ],
                6,
            ),
            (&["#.###", ".##.#", "##.##", ".#.#.", ".##.#"], 5),
            (
                &[
                    "#######", "#######", "#######", "#######", "#######", "#######", "#######",
                ],
                196,
            ),
        ];
        for (map, expected) in cases {
            assert_eq!(solution2(map), expected, "{map:?}");
        }
    }
}
