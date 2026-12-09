//! AoC 2026 - Day 9: Peaceful Parlor

use std::collections::{HashMap, VecDeque};

// yo'nalishlar: 0=yuqori, 1=past, 2=chap, 3=o'ng; qarama-qarshisi = i ^ 1
const DR: [isize; 4] = [-1, 1, 0, 0];
const DC: [isize; 4] = [0, 0, -1, 1];
const SHAPES: &[u8; 6] = b"|-F7LJ";
// har bir shaklning ulanish bitlari (U=1, D=2, L=4, R=8) va bosib chiqarish vaqti
const MASK: [u8; 6] = [3, 12, 10, 6, 9, 5];
const COST: [i64; 6] = [2, 3, 5, 7, 11, 13];

fn link_mask(ch: u8) -> u8 {
    SHAPES.iter().position(|&s| s == ch).map_or(0, |k| MASK[k])
}

fn at(grid: &[Vec<u8>], r: usize, c: usize, d: usize) -> Option<(usize, usize)> {
    let nr = r.checked_add_signed(DR[d])?;
    let nc = c.checked_add_signed(DC[d])?;
    (nr < grid.len() && nc < grid[0].len()).then_some((nr, nc))
}

// Shakl qo'shnilar bilan ziddiyatga kirmaydimi?
fn fits(grid: &[Vec<u8>], r: usize, c: usize, mask: u8) -> bool {
    for d in 0..4 {
        // chetdan tashqari = to'siq
        let near = at(grid, r, c, d).map_or(b'#', |(nr, nc)| grid[nr][nc]);
        let near_links = link_mask(near) & (1 << (d ^ 1)) != 0;
        if mask & (1 << d) != 0 {
            // chetga yoki to'siqqa ulanib bo'lmaydi; ma'lum qo'shni ham bizga ulanishi kerak
            if near == b'#' || (near != b'.' && !near_links) {
                return false;
            }
        } else if near_links {
            // qo'shni bizga ulanyapti, lekin biz unga ulanmaymiz
            return false;
        }
    }
    true
}

// Faqat bitta shaklga to'g'ri keladigan '.' katakchalarni to'ldiradi
fn deduce(data: &[&str]) -> Vec<Vec<u8>> {
    let mut grid: Vec<Vec<u8>> = data
        .iter()
        .filter(|line| !line.is_empty())
        .map(|line| line.as_bytes().to_vec())
        .collect();
    let mut queued: Vec<Vec<bool>> = grid.iter().map(|row| vec![false; row.len()]).collect();
    let mut queue = VecDeque::new();
    for (r, row) in grid.iter().enumerate() {
        for (c, &ch) in row.iter().enumerate() {
            if ch == b'.' {
                queue.push_back((r, c));
                queued[r][c] = true;
            }
        }
    }
    while let Some((r, c)) = queue.pop_front() {
        queued[r][c] = false;
        if grid[r][c] != b'.' {
            continue;
        }
        let options: Vec<usize> = (0..6).filter(|&k| fits(&grid, r, c, MASK[k])).collect();
        let [k] = options[..] else { continue };
        grid[r][c] = SHAPES[k];
        // bu katak o'zgardi: noaniq qo'shnilar yangi ma'lumot oladi
        for d in 0..4 {
            if let Some((nr, nc)) = at(&grid, r, c, d) {
                if grid[nr][nc] == b'.' && !queued[nr][nc] {
                    queued[nr][nc] = true;
                    queue.push_back((nr, nc));
                }
            }
        }
    }
    grid
}

fn print_time(grid: &[Vec<u8>]) -> i64 {
    let mut total = 0;
    for (r, row) in grid.iter().enumerate() {
        for (c, &ch) in row.iter().enumerate() {
            if let Some(k) = SHAPES.iter().position(|&s| s == ch) {
                // holat koeffitsiyenti: 1 + qator + 1000 * ustun
                total += COST[k] * (1 + r as i64 + 1000 * c as i64);
            }
        }
    }
    total
}

pub fn solution1(data: &[&str]) -> i64 {
    print_time(&deduce(data))
}

// --- 2-qism: barcha simlar bitta yopiq halqa bo'lishi kerak ---
// Katak holati: ruxsat etilgan ulanishlar to'plami. Ulanish — 4 bitli son
// (1=yuqori, 2=past, 4=chap, 8=o'ng); to'plam esa 16 bitli son (m-bit = m ruxsat).
const WITH: [u32; 4] = [0xAAAA, 0xCCCC, 0xF0F0, 0xFF00]; // d tomonga ulanadiganlar
const WITHOUT: [u32; 4] = [0x5555, 0x3333, 0x0F0F, 0x00FF]; // d tomonga ulanmaydiganlar
const EVERY_SHAPE: u32 = 1 << 3 | 1 << 12 | 1 << 10 | 1 << 6 | 1 << 9 | 1 << 5;

fn find(parent: &mut [usize], mut x: usize) -> usize {
    while parent[x] != x {
        parent[x] = parent[parent[x]];
        x = parent[x];
    }
    x
}

// Ikki uchi yonma-yon turgan yo'lni ulab bo'lmaydi: bu halqani barcha kataklar kirmay yopadi.
// Atrofdagi to'siq qatlami tufayli chekka alohida tekshirilmaydi.
fn repaired_time(data: &[&str]) -> i64 {
    let rows: Vec<&[u8]> = data.iter().filter(|l| !l.is_empty()).map(|l| l.as_bytes()).collect();
    let stride = rows[0].len() + 2;
    // yuqori, past, chap, o'ng; qarama-qarshisi = d ^ 1
    let off: [isize; 4] = [-(stride as isize), stride as isize, -1, 1];
    let step = |i: usize, d: usize| (i as isize + off[d]) as usize;
    let mut dom = vec![1u32; (rows.len() + 2) * stride]; // 1 = faqat "hech qayoqqa ulanmaydi" (to'siq)
    let mut cells = Vec::new();
    for (r, row) in rows.iter().enumerate() {
        for (c, &ch) in row.iter().enumerate() {
            if ch == b'#' {
                continue;
            }
            let i = (r + 1) * stride + c + 1;
            dom[i] = if ch == b'.' {
                EVERY_SHAPE
            } else {
                1 << MASK[SHAPES.iter().position(|&s| s == ch).expect("noma'lum belgi")]
            };
            cells.push(i);
        }
    }

    let mut queued = vec![false; dom.len()];
    let mut queue: VecDeque<usize> = cells.iter().copied().collect();
    for &i in &cells {
        queued[i] = true;
    }
    let mut parent = vec![0usize; dom.len()];
    let mut size = vec![0usize; dom.len()];
    loop {
        // qo'shnilar bilan kelishmaydigan holatlarni olib tashlaymiz (to'xtaguncha)
        while let Some(i) = queue.pop_front() {
            queued[i] = false;
            let mut next = dom[i];
            for d in 0..4 {
                let near = dom[step(i, d)];
                let mut ok = 0;
                if near & WITH[d ^ 1] != 0 {
                    ok |= WITH[d];
                }
                if near & WITHOUT[d ^ 1] != 0 {
                    ok |= WITHOUT[d];
                }
                next &= ok;
            }
            assert!(next != 0, "ziddiyat: halqa yo'q");
            if next != dom[i] {
                dom[i] = next;
                for d in 0..4 {
                    let j = step(i, d);
                    if dom[j] != 1 && !queued[j] {
                        queued[j] = true;
                        queue.push_back(j);
                    }
                }
            }
        }
        // aniq ulanishlardan yo'llar (komponentalar) yig'iladi
        let forced = |dom: &[u32], i: usize, d: usize| dom[i] & WITHOUT[d] == 0;
        for i in 0..parent.len() {
            parent[i] = i;
            size[i] = 1;
        }
        for &i in &cells {
            for d in [1, 3] {
                // past va o'ng: har bir ulanish bir marta
                if !forced(&dom, i, d) {
                    continue;
                }
                let (a, b) = (find(&mut parent, i), find(&mut parent, step(i, d)));
                if a != b {
                    parent[a] = b;
                    size[b] += size[a];
                } else {
                    assert!(size[a] == cells.len(), "ziddiyat: barcha katakni qamramagan halqa");
                }
            }
        }
        let mut ends: HashMap<usize, Vec<usize>> = HashMap::new();
        for &i in &cells {
            if (0..4).filter(|&d| forced(&dom, i, d)).count() == 1 {
                let root = find(&mut parent, i);
                ends.entry(root).or_default().push(i);
            }
        }
        for (root, e) in &ends {
            if e.len() != 2 || size[*root] >= cells.len() {
                continue;
            }
            let first = e[0];
            for d in 0..4 {
                if step(first, d) == e[1] && !forced(&dom, first, d) && dom[first] & WITH[d] != 0 {
                    dom[first] &= WITHOUT[d]; // uchlarni ulamaymiz
                    for o in 0..4 {
                        let j = step(first, o);
                        if dom[j] != 1 && !queued[j] {
                            queued[j] = true;
                            queue.push_back(j);
                        }
                    }
                }
            }
        }
        if queue.is_empty() {
            break;
        }
    }

    cells
        .iter()
        .map(|&i| {
            assert!(dom[i].count_ones() == 1, "yechim bir qiymatli emas");
            let k = MASK.iter().position(|&m| u32::from(m) == dom[i].trailing_zeros()).unwrap();
            // holat koeffitsiyenti: 1 + qator + 1000 * ustun
            COST[k] * (1 + (i / stride - 1) as i64 + 1000 * (i % stride - 1) as i64)
        })
        .sum()
}

pub fn solution2(data: &[&str]) -> i64 {
    repaired_time(data)
}

#[cfg(test)]
mod tests {
    use super::*;

    // o'zimiz tuzgan taxta: yagona halqadan bir qismi o'chirilgan
    const BOARD: [&str; 5] = ["..-.F.", "..7||.", "...J||", "..--.|", ".----J"];

    #[test]
    fn deduces_known_traces() {
        assert_eq!(solution1(&BOARD), 374_404);
    }

    #[test]
    fn repairs_single_loop() {
        assert_eq!(solution2(&BOARD), 392_482);
    }
}
