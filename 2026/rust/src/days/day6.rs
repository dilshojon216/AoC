use std::collections::{HashMap, HashSet, VecDeque};

type Graph = HashMap<i64, HashSet<i64>>;

fn parse(data: &[&str]) -> Graph {
    let mut graph = Graph::new();
    for line in data.iter().filter(|line| !line.trim().is_empty()) {
        let (light, others) = line.trim().split_once('-').expect("`a-b,c` ko'rinishi kutilgan edi");
        let light: i64 = light.parse().unwrap();
        for other in others.split(',') {
            let other: i64 = other.parse().unwrap();
            graph.entry(light).or_default().insert(other);
            graph.entry(other).or_default().insert(light);
        }
    }
    graph
}

fn distances(graph: &Graph, start: i64) -> HashMap<i64, usize> {
    let mut dist = HashMap::from([(start, 0)]);
    let mut queue = VecDeque::from([start]);
    while let Some(light) = queue.pop_front() {
        for &neighbour in &graph[&light] {
            if !dist.contains_key(&neighbour) {
                dist.insert(neighbour, dist[&light] + 1);
                queue.push_back(neighbour);
            }
        }
    }
    dist
}

pub fn solution1(data: &[&str]) -> i64 {
    let graph = parse(data);
    let side = (graph.len() as f64).sqrt().round() as usize;
    let from_corner: Vec<_> = graph
        .iter()
        .filter(|(_, links)| links.len() == 2)
        .map(|(&corner, _)| distances(&graph, corner))
        .collect();
    // Markaz to'rt burchakdan ham bir xil (side - 1) qadam narida turadi.
    let middle: Vec<i64> = graph
        .keys()
        .copied()
        .filter(|light| from_corner.iter().all(|d| d[light] == side - 1))
        .collect();
    assert_eq!(middle.len(), 1);
    middle[0]
}

type Point = (i64, i64);

/// 2-qism ma'lumoti shart matnidan olinadi, shuning uchun git'ga kirmaydi.
/// Format: uch qator "chiroq x y", oxirgi qator qidirilayotgan chiroq raqami.
const ANCHORS_FILE: &str = concat!(env!("CARGO_MANIFEST_DIR"), "/../java/src/inputs/input6_anchors.txt");

fn load_anchors() -> ([(i64, Point); 3], i64) {
    let text = std::fs::read_to_string(ANCHORS_FILE).expect("input6_anchors.txt topilmadi");
    let rows: Vec<Vec<i64>> = text
        .lines()
        .map(|line| line.split_whitespace().map(|n| n.parse().unwrap()).collect())
        .collect();
    let anchor = |i: usize| (rows[i][0], (rows[i][1], rows[i][2]));
    ([anchor(0), anchor(1), anchor(2)], rows[3][0])
}

/// Setkani ixtiyoriy yo'nalishda koordinatalarga joylaydi: dA = x + y, dB = (side-1-x) + y.
fn embed(graph: &Graph) -> HashMap<i64, Point> {
    let side = (graph.len() as f64).sqrt().round() as i64;
    let mut corners: Vec<i64> =
        graph.iter().filter(|(_, links)| links.len() == 2).map(|(&c, _)| c).collect();
    corners.sort();
    let dist_a = distances(graph, corners[0]);
    let corner_b = *corners.iter().find(|c| dist_a[c] as i64 == side - 1).unwrap();
    let dist_b = distances(graph, corner_b);
    graph
        .keys()
        .map(|&light| {
            let (a, b) = (dist_a[&light] as i64, dist_b[&light] as i64);
            (light, ((a - b + side - 1) / 2, (a + b - (side - 1)) / 2))
        })
        .collect()
}

/// Uchta chiroq berilgan joyga tushadigan qilib setkani burib/aylantiradi.
fn orient(data: &[&str], anchors: [(i64, Point); 3], light: i64) -> Point {
    let pos = embed(&parse(data));
    let [(id0, t0), (id1, t1), (id2, t2)] = anchors;
    let p0 = pos[&id0];
    let d1 = (pos[&id1].0 - p0.0, pos[&id1].1 - p0.1);
    let d2 = (pos[&id2].0 - p0.0, pos[&id2].1 - p0.1);
    let det = d1.0 * d2.1 - d1.1 * d2.0;
    let adj = [[d2.1, -d2.0], [-d1.1, d1.0]]; // det * (D teskarisi)
    let (rx, ry) = (pos[&light].0 - p0.0, pos[&light].1 - p0.1);
    let axis = |base: i64, e: [i64; 2]| {
        let m0 = e[0] * adj[0][0] + e[1] * adj[1][0];
        let m1 = e[0] * adj[0][1] + e[1] * adj[1][1];
        let numerator = m0 * rx + m1 * ry;
        assert_eq!(numerator % det, 0, "aylantirish butun koordinata bermadi");
        base + numerator / det
    };
    (
        axis(t0.0, [t1.0 - t0.0, t2.0 - t0.0]),
        axis(t0.1, [t1.1 - t0.1, t2.1 - t0.1]),
    )
}

/// Javob "x,y" ko'rinishida; `solution2` i64 qaytargani uchun `x * 1000 + y` ga o'ralgan
/// (masalan 12,34 -> 12034). Koordinatalar 1000 dan kichik.
pub fn solution2(data: &[&str]) -> i64 {
    let (anchors, target) = load_anchors();
    let (x, y) = orient(data, anchors, target);
    x * 1000 + y
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn small_grid() {
        // 3x3 setka: 21 22 23 / 24 25 26 / 27 28 29, ro'yxat tartibi aralash
        let manual = ["29-28,26", "21-24,22", "25-22,24,28,26", "27-24,28", "23-22,26"];
        assert_eq!(solution1(&manual), 25);
    }

    #[test]
    fn orient_small_grid() {
        // 21 22 23 / 24 25 26 / 27 28 29 setkasi burilib, (qator + 10, ustun + 20) ga tushadi
        let manual = ["29-28,26", "21-24,22", "25-22,24,28,26", "27-24,28", "23-22,26"];
        let anchors = [(21, (10, 20)), (22, (10, 21)), (24, (11, 20))];
        assert_eq!(orient(&manual, anchors, 29), (12, 22));
        assert_eq!(orient(&manual, anchors, 23), (10, 22));
    }
}
