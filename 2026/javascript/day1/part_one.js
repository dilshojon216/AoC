// 1-kun: eng ko'p uchraydigan 3 ta ID ko'paytmasi
const { read } = require("../lib");

function countIds(lines) {
  const counts = new Map();
  for (const line of lines) {
    if (!line.trim()) continue;
    const id = Number(line);
    counts.set(id, (counts.get(id) ?? 0) + 1);
  }
  return counts;
}

// order(a, b) bo'yicha saralab, birinchi 3 ta ID ni ko'paytiradi
const product3 = (counts, order) =>
  [...counts].sort(order).slice(0, 3).reduce((result, [id]) => result * id, 1);

const partOne = (lines) => product3(countIds(lines), (a, b) => b[1] - a[1]);

module.exports = { partOne, countIds, product3 };
if (require.main === module) console.log("Part 1:", partOne(read("input1.txt")));
