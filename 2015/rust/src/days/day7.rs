use std::collections::HashMap;

// sim nomi => ifoda bo'laklari, masalan "x AND y -> d" => ["x", "AND", "y"]
fn parse(input: &str) -> HashMap<&str, Vec<&str>> {
    input
        .lines()
        .map(|line| {
            let (expr, dest) = line.split_once(" -> ").unwrap();
            (dest, expr.split_whitespace().collect())
        })
        .collect()
}

// rekursiv hisoblash + memo kesh. u16 turi 16 bitli maskani o'zi beradi.
fn eval<'a>(
    name: &'a str,
    circuit: &HashMap<&'a str, Vec<&'a str>>,
    cache: &mut HashMap<&'a str, u16>,
) -> u16 {
    if let Ok(n) = name.parse::<u16>() {
        return n;
    }
    if let Some(&v) = cache.get(name) {
        return v;
    }
    let p = &circuit[name];
    let result = match p.len() {
        1 => eval(p[0], circuit, cache),  // oddiy uzatish
        2 => !eval(p[1], circuit, cache), // NOT x
        _ => {
            let a = eval(p[0], circuit, cache);
            let b = eval(p[2], circuit, cache);
            match p[1] {
                "AND" => a & b,
                "OR" => a | b,
                // u16 << 16 panic beradi, shuning uchun checked/wrapping usullari
                "LSHIFT" => a.checked_shl(b as u32).unwrap_or(0),
                "RSHIFT" => a.checked_shr(b as u32).unwrap_or(0),
                op => panic!("noma'lum buyruq: {op}"),
            }
        }
    };
    cache.insert(name, result);
    result
}

fn solve(input: &str, override_b: Option<u16>) -> u16 {
    let mut circuit = parse(input);
    let b_value;
    if let Some(b) = override_b {
        b_value = b.to_string();
        circuit.insert("b", vec![b_value.as_str()]);
    }
    eval("a", &circuit, &mut HashMap::new())
}

pub fn part1(input: &str) -> String {
    solve(input, None).to_string()
}

pub fn part2(input: &str) -> String {
    // b ga 1-qism javobini beramiz va yangi kesh bilan qayta hisoblaymiz
    let a = solve(input, None);
    solve(input, Some(a)).to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    const EXAMPLE: &str = "123 -> x
456 -> y
x AND y -> d
x OR y -> e
x LSHIFT 2 -> f
y RSHIFT 2 -> g
NOT x -> h
NOT y -> i";

    #[test]
    fn example() {
        let c = parse(EXAMPLE);
        let mut cache = HashMap::new();
        let got: Vec<u16> = ["d", "e", "f", "g", "h", "i", "x", "y"]
            .iter()
            .map(|w| eval(w, &c, &mut cache))
            .collect();
        assert_eq!(got, vec![72, 507, 492, 114, 65412, 65079, 123, 456]);
    }
}
