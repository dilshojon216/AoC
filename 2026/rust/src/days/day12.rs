// 2026, 12-kun: Unfathomable Workshop — rekursiv xonalar, eshiklar orasidagi masofalar
use std::cmp::Reverse;
use std::collections::{BinaryHeap, HashMap, VecDeque};

const START: u8 = b'T';
const EXPANSIONS: usize = 8;
const INF: i64 = i64::MAX / 4;
const LEFT: usize = 2;
const RIGHT: usize = 3;
// Eshik tartibi: yuqori, pastki, chap, o'ng. STEP — (dr, dc, qarshi eshik)
const STEP: [(i32, i32, usize); 4] = [(-1, 0, 1), (1, 0, 0), (0, -1, 3), (0, 1, 2)];

type Matrix = [[i64; 4]; 4];

struct Room {
    names: Vec<Vec<u8>>,
    plan: Vec<Vec<u8>>,
}

fn parse(data: &[&str]) -> HashMap<u8, Room> {
    let mut rooms = HashMap::new();
    let mut i = 0;
    while i < data.len() {
        let line = data[i].trim();
        if !line.starts_with("Room") {
            i += 1;
            continue;
        }
        let name = line.split('"').nth(1).unwrap().as_bytes()[0];
        i += 2;
        let mut block = |i: &mut usize| {
            let mut rows = Vec::new();
            while *i < data.len() && !data[*i].trim().is_empty() {
                rows.push(data[*i].trim().as_bytes().to_vec());
                *i += 1;
            }
            *i += 1;
            rows
        };
        let names = block(&mut i);
        let plan = block(&mut i);
        rooms.insert(name, Room { names, plan });
    }
    rooms
}

/// Har bir devordagi yagona ochiq katak: yuqori, pastki, chap, o'ng
fn door_cells(plan: &[Vec<u8>]) -> [(usize, usize); 4] {
    let n = plan.len();
    let top = plan[0].iter().position(|&c| c == b'.').unwrap();
    let bottom = plan[n - 1].iter().position(|&c| c == b'.').unwrap();
    let left = (0..n).find(|&r| plan[r][0] == b'.').unwrap();
    let right = (0..n).find(|&r| plan[r][n - 1] == b'.').unwrap();
    [(0, top), (n - 1, bottom), (left, 0), (right, n - 1)]
}

/// Oddiy xonada 4 ta eshik orasidagi eng qisqa yo'l (BFS)
fn leaf_matrix(plan: &[Vec<u8>]) -> Matrix {
    let n = plan.len();
    let doors = door_cells(plan);
    let mut matrix = [[INF; 4]; 4];
    for a in 0..4 {
        let mut dist = vec![-1i64; n * n];
        dist[doors[a].0 * n + doors[a].1] = 0;
        let mut queue = VecDeque::from([doors[a].0 * n + doors[a].1]);
        while let Some(cur) = queue.pop_front() {
            let (r, c) = ((cur / n) as i32, (cur % n) as i32);
            for (dr, dc) in [(1, 0), (-1, 0), (0, 1), (0, -1)] {
                let (nr, nc) = (r + dr, c + dc);
                if nr >= 0 && nr < n as i32 && nc >= 0 && nc < n as i32 {
                    let next = nr as usize * n + nc as usize;
                    if plan[nr as usize][nc as usize] == b'.' && dist[next] < 0 {
                        dist[next] = dist[cur] + 1;
                        queue.push_back(next);
                    }
                }
            }
        }
        for b in 0..4 {
            let d = dist[doors[b].0 * n + doors[b].1];
            matrix[a][b] = if d < 0 { INF } else { d };
        }
    }
    matrix
}

/// Jadvaldagi har bir nom o'rniga uning matritsasi qo'yiladi: tugunlar (katak, eshik);
/// katak ichida matritsa, qo'shni kataklar orasida 1 qadam. Natija: markaziy 4 eshik orasidagi masofalar
fn compose(names: &[Vec<u8>], matrices: &HashMap<u8, Matrix>) -> Matrix {
    let n = names.len();
    let mid = n / 2;
    let ports = [mid, (n - 1) * n + mid, mid * n, mid * n + n - 1];
    let mut result = [[INF; 4]; 4];
    for s in 0..4 {
        let mut dist = vec![INF; n * n * 4];
        let source = ports[s] * 4 + s;
        dist[source] = 0;
        let mut heap = BinaryHeap::from([Reverse((0i64, source))]);
        while let Some(Reverse((d, node))) = heap.pop() {
            if d > dist[node] {
                continue;
            }
            let (cell, door) = (node / 4, node % 4);
            let (i, j) = (cell / n, cell % n);
            let matrix = &matrices[&names[i][j]];
            for other in 0..4 {
                if other != door && matrix[door][other] < INF && d + matrix[door][other] < dist[cell * 4 + other] {
                    dist[cell * 4 + other] = d + matrix[door][other];
                    heap.push(Reverse((dist[cell * 4 + other], cell * 4 + other)));
                }
            }
            let (ni, nj) = (i as i32 + STEP[door].0, j as i32 + STEP[door].1);
            if ni >= 0 && ni < n as i32 && nj >= 0 && nj < n as i32 {
                let next = (ni as usize * n + nj as usize) * 4 + STEP[door].2;
                if d + 1 < dist[next] {
                    dist[next] = d + 1;
                    heap.push(Reverse((d + 1, next)));
                }
            }
        }
        for t in 0..4 {
            result[s][t] = dist[ports[t] * 4 + t];
        }
    }
    result
}

pub fn solution1(data: &[&str]) -> i64 {
    let rooms = parse(data);
    let mut matrices: HashMap<u8, Matrix> =
        rooms.iter().map(|(&name, room)| (name, leaf_matrix(&room.plan))).collect();
    for _ in 0..=EXPANSIONS {
        matrices = rooms
            .iter()
            .map(|(&name, room)| (name, compose(&room.names, &matrices)))
            .collect();
    }
    matrices[&START][LEFT][RIGHT]
}

pub fn solution2(_data: &[&str]) -> i64 {
    // 12-kunda 2-qism yo'q (yakuniy kun)
    0
}

#[cfg(test)]
mod tests {
    use super::*;

    // O'zim tuzgan kichik sxema: 2 xona, 5x5
    const EXAMPLE: &str = r#"
Room "T":

TTTAT
TTATA
TTATT
AATTT
TTAAA

##.##
##.##
.....
##.##
##.##

Room "A":

ATATT
TTAAA
TATAT
TTATT
TTTTA

##.##
#...#
..#..
#...#
##.##
"#;

    #[test]
    fn day12_part1() {
        let data: Vec<&str> = EXAMPLE.lines().collect();
        assert_eq!(solution1(&data), 10742186);
    }
}
