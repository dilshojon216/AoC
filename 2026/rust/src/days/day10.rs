//! AoC 2026 - Day 10: Icy Expanse

use std::collections::{HashMap, VecDeque};

const FAR: u32 = 1_000_000_000;

/// Bo'sh qatorlar bilan ajratilgan hududlar
fn regions<'a>(data: &[&'a str]) -> Vec<Vec<&'a [u8]>> {
    let mut result = Vec::new();
    let mut block: Vec<&[u8]> = Vec::new();
    for line in data.iter().chain(std::iter::once(&"")) {
        if !line.trim().is_empty() {
            block.push(line.as_bytes());
        } else if !block.is_empty() {
            result.push(std::mem::take(&mut block));
        }
    }
    result
}

/// BFS: robotdan har bir katakkacha qadamlar (# — kristall)
fn distances(grid: &[&[u8]], width: usize, start: usize) -> Vec<u32> {
    let mut dist = vec![FAR; grid.len() * width];
    dist[start] = 0;
    let mut queue = VecDeque::from([start]);
    while let Some(cur) = queue.pop_front() {
        for next in [cur - width, cur + width, cur - 1, cur + 1] {
            if grid[next / width][next % width] != b'#' && dist[next] == FAR {
                dist[next] = dist[cur] + 1;
                queue.push_back(next);
            }
        }
    }
    dist
}

/// Har bir robotni alohida panohga: eng arzon juftlash (bitmask DP)
fn fewest_moves(grid: &[&[u8]]) -> u32 {
    let width = grid[0].len();
    let (mut robots, mut shelters) = (Vec::new(), Vec::new());
    for (r, row) in grid.iter().enumerate() {
        for (c, &ch) in row.iter().enumerate() {
            match ch {
                b'@' => robots.push(r * width + c),
                b'S' => shelters.push(r * width + c),
                _ => {}
            }
        }
    }
    let n = shelters.len();
    let cost: Vec<Vec<u32>> = robots
        .iter()
        .map(|&robot| {
            let dist = distances(grid, width, robot);
            shelters.iter().map(|&s| dist[s]).collect()
        })
        .collect();
    let mut best = vec![FAR; 1 << n];
    best[0] = 0;
    let mut answer = FAR;
    for mask in 0..1usize << n {
        if best[mask] == FAR {
            continue;
        }
        let i = mask.count_ones() as usize;
        if i == robots.len() {
            answer = answer.min(best[mask]);
            continue;
        }
        for j in 0..n {
            if mask >> j & 1 == 0 {
                best[mask | 1 << j] = best[mask | 1 << j].min(best[mask] + cost[i][j]);
            }
        }
    }
    answer
}

pub fn solution1(data: &[&str]) -> i64 {
    regions(data).iter().map(|grid| fewest_moves(grid) as i64).product()
}

// ---------- 2-qism: umumiy buyruq (broadcast) ----------

/// Bo'lma: katak -> 4 yo'nalishdagi keyingi katak (devor bo'lsa joyida qoladi)
struct Room {
    moves: [Vec<usize>; 4],
    shelter: Vec<bool>,
    start: usize,
}

fn room(grid: &[&[u8]], width: usize, robot: usize) -> Room {
    let dist = distances(grid, width, robot);
    let mut index = vec![0; dist.len()];
    let mut cells = Vec::new();
    for (i, &d) in dist.iter().enumerate() {
        if d < FAR {
            index[i] = cells.len();
            cells.push(i);
        }
    }
    let steps = [cell_step(-(width as isize)), cell_step(width as isize), cell_step(-1), cell_step(1)];
    let moves = steps.map(|step| {
        cells
            .iter()
            .enumerate()
            .map(|(i, &cell)| {
                let next = step(cell);
                if dist[next] < FAR { index[next] } else { i }
            })
            .collect()
    });
    let shelter = cells.iter().map(|&cell| grid[cell / width][cell % width] == b'S').collect();
    Room { moves, shelter, start: index[robot] }
}

fn cell_step(delta: isize) -> impl Fn(usize) -> usize {
    move |cell| cell.wrapping_add_signed(delta)
}

/// Ikki robot birga: ikkalasi panohda bo'lguncha eng kam buyruq (maqsaddan orqaga BFS)
fn pair_distance(a: &Room, b: &Room) -> Vec<i32> {
    let (na, nb) = (a.shelter.len(), b.shelter.len());
    let back = |room: &Room, n: usize, d: usize| {
        let mut from = vec![Vec::new(); n];
        for x in 0..n {
            from[room.moves[d][x]].push(x);
        }
        from
    };
    let from_a: Vec<Vec<Vec<usize>>> = (0..4).map(|d| back(a, na, d)).collect();
    let from_b: Vec<Vec<Vec<usize>>> = (0..4).map(|d| back(b, nb, d)).collect();
    let mut dist = vec![-1; na * nb];
    let mut queue = VecDeque::new();
    for (i, slot) in dist.iter_mut().enumerate() {
        if a.shelter[i / nb] && b.shelter[i % nb] {
            *slot = 0;
            queue.push_back(i);
        }
    }
    while let Some(state) = queue.pop_front() {
        let (x, y) = (state / nb, state % nb);
        for d in 0..4 {
            for &px in &from_a[d][x] {
                for &py in &from_b[d][y] {
                    let prev = px * nb + py;
                    if dist[prev] < 0 {
                        dist[prev] = dist[state] + 1;
                        queue.push_back(prev);
                    }
                }
            }
        }
    }
    dist
}

/// A*: baho — juftliklar masofasining eng kattasi; navbat o'rniga f bo'yicha chelaklar
fn broadcast_moves(grid: &[&[u8]]) -> i64 {
    let width = grid[0].len();
    let mut rooms = Vec::new();
    for (r, row) in grid.iter().enumerate() {
        for (c, &ch) in row.iter().enumerate() {
            if ch == b'@' {
                rooms.push(room(grid, width, r * width + c));
            }
        }
    }
    let k = rooms.len();
    let mut pairs: Vec<(usize, usize)> = (0..k).flat_map(|i| (i + 1..k).map(move |j| (i, j))).collect();
    if pairs.is_empty() {
        pairs.push((0, 0));
    }
    let tables: Vec<Vec<i32>> = pairs.iter().map(|&(i, j)| pair_distance(&rooms[i], &rooms[j])).collect();
    let mut radix = vec![0u64; k];
    let mut mul = 1u64;
    for (i, room) in rooms.iter().enumerate() {
        radix[i] = mul;
        mul *= room.shelter.len() as u64;
    }
    let estimate = |st: &[usize]| -> usize {
        pairs
            .iter()
            .zip(&tables)
            .map(|(&(i, j), table)| table[st[i] * rooms[j].shelter.len() + st[j]] as usize)
            .max()
            .unwrap()
    };
    let mut state: Vec<usize> = rooms.iter().map(|room| room.start).collect();
    let mut next = vec![0; k];
    let start_key: u64 = state.iter().zip(&radix).map(|(&s, &m)| s as u64 * m).sum();
    let mut cost: HashMap<u64, usize> = HashMap::from([(start_key, 0)]);
    let mut f = estimate(&state);
    let mut buckets: Vec<Vec<u64>> = vec![Vec::new(); f + 1];
    buckets[f].push(start_key);
    loop {
        while buckets[f].is_empty() {
            f += 1;
        }
        let key = buckets[f].pop().unwrap();
        for (i, room) in rooms.iter().enumerate() {
            state[i] = (key / radix[i] % room.shelter.len() as u64) as usize;
        }
        let (g, h) = (cost[&key], estimate(&state));
        if g + h != f {
            continue; // eskirgan yozuv
        }
        if h == 0 {
            return g as i64;
        }
        for d in 0..4 {
            let mut next_key = 0;
            for (i, room) in rooms.iter().enumerate() {
                next[i] = room.moves[d][state[i]];
                next_key += next[i] as u64 * radix[i];
            }
            if cost.get(&next_key).map_or(true, |&old| g + 1 < old) {
                cost.insert(next_key, g + 1);
                let nf = g + 1 + estimate(&next);
                if buckets.len() <= nf {
                    buckets.resize(nf + 1, Vec::new());
                }
                buckets[nf].push(next_key);
            }
        }
    }
}

pub fn solution2(data: &[&str]) -> i64 {
    regions(data).iter().map(|grid| broadcast_moves(grid)).product()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn small_regions() {
        // o'zimiz tuzgan misol: ikki robot bir yo'lakda
        let data = ["#######", "#@.@SS#", "#######", "", "#####", "#@.S#", "#####"];
        assert_eq!(solution1(&data), 5 * 2);
        // umumiy buyruq: RRR (o'ngdagi robot devorga tiralib kutadi) va RR
        assert_eq!(solution2(&data), 3 * 2);
    }
}
