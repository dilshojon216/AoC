// 11-kun: dasturni o'qish va ishga tushirish
const START = 2026;

// har qator -> { add, x, sign, y }; add bo'lsa acc = acc + x, aks holda acc = x - acc
const parse = (lines) =>
  lines
    .filter((line) => line.trim())
    .map((line) => {
      const w = line.trim().split(/\s+/);
      const add = w[2] === "acc";
      const at = w.indexOf("if");
      return {
        add,
        x: Number(add ? w[4] : w[2]),
        sign: at < 0 ? "" : w[at + 2],
        y: at < 0 ? 0 : Number(w[at + 3]),
      };
    });

const run = (program, acc) => {
  for (const { add, x, sign, y } of program) {
    if ((sign === "<" && !(acc < y)) || (sign === ">" && !(acc > y))) continue;
    acc = add ? acc + x : x - acc;
  }
  return acc;
};

// "cheksiz" o'rniga: kiritmadagi sonlardan katta, lekin Number aniqligi ichida (2^53)
const INF = 2 ** 50;

// kesishgan yoki yonma-yon oraliqlarni birlashtiradi
const merge = (spans) => {
  spans.sort((p, q) => p[0] - q[0]);
  const out = [];
  for (const [a, b] of spans) {
    const last = out[out.length - 1];
    if (last && a <= last[1] + 1) last[1] = Math.max(last[1], b);
    else out.push([a, b]);
  }
  return out;
};

const clip = (spans, lo, hi) =>
  spans.map(([a, b]) => [Math.max(a, lo), Math.min(b, hi)]).filter(([a, b]) => a <= b);

// oxiridan boshiga: qaysi boshlang'ich qiymatlar target'ga olib keladi
const preimage = (program, target) => {
  let spans = [[target, target]];
  for (let i = program.length - 1; i >= 0; i--) {
    const { add, x, sign, y } = program[i];
    const moved = spans.map(([a, b]) => (add ? [a - x, b - x] : [x - b, x - a]));
    if (sign === "") spans = merge(moved);
    else if (sign === "<") spans = merge([...clip(spans, y, INF), ...clip(moved, -INF, y - 1)]);
    else spans = merge([...clip(spans, -INF, y), ...clip(moved, y + 1, INF)]);
  }
  return spans;
};

module.exports = { START, parse, run, preimage };
