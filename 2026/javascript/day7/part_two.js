// 7-kun: Gauss-Jordan (mod p). Ko'paytma 2^53 dan oshadi, shuning uchun BigInt
const { read } = require("../lib");
const { AT, OFFSET, BETWEEN } = require("./part_one");

const MOD = 1_000_000_007n;
const mod = (v) => ((v % MOD) + MOD) % MOD;

// Fermat: a^(p-2) = a^-1
function inverse(a) {
  let result = 1n;
  for (let e = MOD - 2n; e; e >>= 1n) {
    if (e & 1n) result = mod(result * a);
    a = mod(a * a);
  }
  return result;
}

// Har ko'rsatma bitta chiziqli tenglama: sum(coef * nuqta) = (x, y)
function* equations(lines) {
  for (const line of lines.map((l) => l.trim())) {
    let m;
    let terms;
    let value = [0, 0];
    if ((m = line.match(AT))) [terms, value] = [[[m[1], 1n]], [m[2], m[3]]];
    else if ((m = line.match(OFFSET))) [terms, value] = [[[m[1], 1n], [m[4], -1n]], [m[2], m[3]]];
    else if ((m = line.match(BETWEEN))) terms = [[m[1], 2n], [m[2], -1n], [m[3], -1n]];
    else continue;
    const row = new Map();
    for (const [name, coef] of terms) row.set(name, mod((row.get(name) ?? 0n) + coef));
    for (const [name, coef] of row) if (!coef) row.delete(name);
    yield [row, value.map((v) => mod(BigInt(Number(v))))];
  }
}

// row -= factor * other
function subtract(row, value, other, otherValue, factor) {
  for (const [name, coef] of other) {
    const next = mod((row.get(name) ?? 0n) - factor * coef);
    if (next) row.set(name, next);
    else row.delete(name);
  }
  for (let i = 0; i < 2; i++) value[i] = mod(value[i] - factor * otherValue[i]);
}

function partTwo(lines) {
  const pivots = new Map();
  for (const [row, value] of equations(lines)) {
    for (const name of [...row.keys()].filter((n) => pivots.has(n))) {
      subtract(row, value, ...pivots.get(name), row.get(name));
    }
    if (!row.size) {
      if (value[0] || value[1]) throw new Error("ko'rsatmalar bir-biriga zid");
      continue;
    }
    const [pivot, coef] = row.entries().next().value;
    const inv = inverse(coef);
    for (const [name, c] of row) row.set(name, mod(c * inv));
    const scaled = value.map((v) => mod(v * inv));
    for (const [other, otherValue] of pivots.values()) {
      if (other.has(pivot)) subtract(other, otherValue, row, scaled, other.get(pivot));
    }
    pivots.set(pivot, [row, scaled]);
  }
  const [row, value] = pivots.get("X");
  if (row.size !== 1) throw new Error("X yagona aniqlanmadi");
  return value.map((v) => (v > MOD / 2n ? v - MOD : v)).join(",");
}

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input7.txt")));
