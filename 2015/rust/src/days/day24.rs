//! AoC 2015 - Day 24: It Hangs in the Balance

// ishlatilmagan yuklarni target og'irlikdagi groups ta guruhga bo'lish mumkinmi
fn splits(weights: &[usize], used: u64, target: usize, groups: usize) -> bool {
    if groups == 1 {
        return true; // qolgan yig'indi aynan target
    }
    // birinchi bo'sh yuk qaysidir guruhda bo'lishi shart
    let first = used.trailing_ones() as usize;
    fill(weights, used | 1 << first, first + 1, weights[first], target, groups)
}

fn fill(weights: &[usize], mask: u64, start: usize, sum: usize, target: usize, groups: usize) -> bool {
    if sum == target {
        return splits(weights, mask, target, groups - 1);
    }
    (start..weights.len()).any(|i| {
        mask & (1 << i) == 0
            && sum + weights[i] <= target
            && fill(weights, mask | 1 << i, i + 1, sum + weights[i], target, groups)
    })
}

struct Search<'a> {
    weights: &'a [usize],
    target: usize,
    count: usize,
    best: u64,
}

impl Search<'_> {
    fn pick(&mut self, start: usize, left: usize, sum: usize, product: u64, used: u64) {
        if left == 0 {
            if sum == self.target && product < self.best && splits(self.weights, used, self.target, self.count - 1) {
                self.best = product;
            }
            return;
        }
        for i in start..self.weights.len() {
            if sum + self.weights[i] <= self.target {
                self.pick(i + 1, left - 1, sum + self.weights[i], product * self.weights[i] as u64, used | 1 << i);
            }
        }
    }
}

fn solve(input: &str, count: usize) -> String {
    let weights: Vec<usize> = input.split_whitespace().map(|x| x.parse().unwrap()).collect();
    let target = weights.iter().sum::<usize>() / count;
    // eng kam yukli guruhdan boshlaymiz
    for size in 1..weights.len() {
        let mut search = Search { weights: &weights, target, count, best: u64::MAX };
        search.pick(0, size, 0, 1, 0);
        if search.best != u64::MAX {
            return search.best.to_string();
        }
    }
    "-1".to_string()
}

pub fn part1(input: &str) -> String {
    solve(input, 3)
}

pub fn part2(input: &str) -> String {
    solve(input, 4)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn example() {
        let input = "1 2 3 4 5 7 8 9 10 11";
        assert_eq!(part1(input), "99");
        assert_eq!(part2(input), "44");
    }
}
