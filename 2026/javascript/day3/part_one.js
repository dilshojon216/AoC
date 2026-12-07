// 3-kun: tomonlari to'rga parallel kvadratlar
const { read } = require("../lib");

const parse = (lines) => lines.map((l) => l.trim()).filter(Boolean);
const trees = (row) => [...row].flatMap((ch, c) => (ch === "#" ? [c] : []));

function partOne(lines) {
  const grid = parse(lines);
  let count = 0;
  grid.forEach((row, r) => {
    const cols = trees(row);
    for (let i = 0; i < cols.length; i++) {
      for (let j = i + 1; j < cols.length; j++) {
        const [a, b] = [cols[i], cols[j]];
        const below = grid[r + b - a];
        if (below && below[a] === "#" && below[b] === "#") count++;
      }
    }
  });
  return count;
}

module.exports = { partOne, parse, trees };
if (require.main === module) console.log("Part 1:", partOne(read("input3.txt")));
