use std::collections::{BTreeSet, HashMap};

// Masofalar jadvali: dist[i][j] = i va j shaharlar orasidagi masofa
fn parse(input: &str) -> Vec<Vec<u32>> {
    let mut edges = Vec::new();
    let mut names = BTreeSet::new();
    for line in input.lines() {
        // "A to B = 34"
        let parts: Vec<&str> = line.split_whitespace().collect();
        let (a, b, d) = (parts[0], parts[2], parts[4].parse::<u32>().unwrap());
        names.insert(a);
        names.insert(b);
        edges.push((a, b, d));
    }
    let index: HashMap<&str, usize> = names.iter().enumerate().map(|(i, &n)| (n, i)).collect();
    let n = names.len();
    let mut dist = vec![vec![0; n]; n];
    for (a, b, d) in edges {
        let (i, j) = (index[a], index[b]);
        dist[i][j] = d;
        dist[j][i] = d;
    }
    dist
}

// Rekursiv permutatsiya: hali bormagan shaharlardan birini tanlab chuqurlashamiz
fn walk(
    dist: &[Vec<u32>],
    used: &mut [bool],
    prev: usize,
    depth: usize,
    total: u32,
    out: &mut (u32, u32),
) {
    if depth == dist.len() {
        out.0 = out.0.min(total);
        out.1 = out.1.max(total);
        return;
    }
    for next in 0..dist.len() {
        if used[next] {
            continue;
        }
        used[next] = true;
        let add = if depth == 0 { 0 } else { dist[prev][next] };
        walk(dist, used, next, depth + 1, total + add, out);
        used[next] = false;
    }
}

// (eng qisqa, eng uzun) marshrut
fn shortest_longest(input: &str) -> (u32, u32) {
    let dist = parse(input);
    let mut used = vec![false; dist.len()];
    let mut out = (u32::MAX, 0);
    walk(&dist, &mut used, 0, 0, 0, &mut out);
    out
}

pub fn part1(input: &str) -> String {
    shortest_longest(input).0.to_string()
}

pub fn part2(input: &str) -> String {
    shortest_longest(input).1.to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    const EXAMPLE: &str =
        "London to Dublin = 464\nLondon to Belfast = 518\nDublin to Belfast = 141";

    #[test]
    fn example() {
        assert_eq!(part1(EXAMPLE), "605");
        assert_eq!(part2(EXAMPLE), "982");
    }
}
