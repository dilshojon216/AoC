//! AoC 2015 - Day 15: Science for Hungry People

const TEASPOONS: i64 = 100;
const TARGET_CALORIES: i64 = 500;

// Har bir qator: [capacity, durability, flavor, texture, calories]
fn parse(input: &str) -> Vec<[i64; 5]> {
    input
        .lines()
        .filter_map(|line| {
            let nums: Vec<i64> = line
                .split(|c: char| !(c.is_ascii_digit() || c == '-'))
                .filter_map(|w| w.parse().ok())
                .collect();
            (nums.len() >= 5).then(|| [nums[0], nums[1], nums[2], nums[3], nums[4]])
        })
        .collect()
}

// Kaloriyadan boshqa 4 xususiyat yig'indisi (manfiy -> 0) ko'paytmasi
fn score(ing: &[[i64; 5]], amounts: &[i64]) -> i64 {
    (0..4)
        .map(|p| {
            let total: i64 = amounts.iter().zip(ing).map(|(a, x)| a * x[p]).sum();
            total.max(0)
        })
        .product()
}

// i-ingredientdan boshlab qolgan qoshiqlarni barcha usullarda taqsimlash
// calories = None: cheklov yo'q; Some(500): faqat aynan 500 kaloriyali retseptlar
fn best(
    ing: &[[i64; 5]],
    amounts: &mut Vec<i64>,
    i: usize,
    left: i64,
    calories: Option<i64>,
) -> i64 {
    if i == ing.len() - 1 {
        amounts[i] = left; // oxirgisi qolganini oladi: yig'indi doim 100
        let cal: i64 = amounts.iter().zip(ing).map(|(a, x)| a * x[4]).sum();
        if calories.is_some_and(|c| c != cal) {
            return 0;
        }
        return score(ing, amounts);
    }
    let mut top = 0;
    for a in 0..=left {
        amounts[i] = a;
        top = top.max(best(ing, amounts, i + 1, left - a, calories));
    }
    top
}

pub fn part1(input: &str) -> String {
    let ing = parse(input);
    best(&ing, &mut vec![0; ing.len()], 0, TEASPOONS, None).to_string()
}

pub fn part2(input: &str) -> String {
    let ing = parse(input);
    best(
        &ing,
        &mut vec![0; ing.len()],
        0,
        TEASPOONS,
        Some(TARGET_CALORIES),
    )
    .to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    const EXAMPLE: &str =
        "Butterscotch: capacity -1, durability -2, flavor 6, texture 3, calories 8
Cinnamon: capacity 2, durability 3, flavor -2, texture -1, calories 3";

    #[test]
    fn example() {
        assert_eq!(score(&parse(EXAMPLE), &[44, 56]), 62842880);
        assert_eq!(part1(EXAMPLE), "62842880");
        assert_eq!(part2(EXAMPLE), "57600000");
    }
}
