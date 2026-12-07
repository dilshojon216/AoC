// 3-kun: istalgan burilishdagi kvadratlar (vektorni 90° burish)
const { read } = require("../lib");
const { parse, trees } = require("./part_one");

function partTwo(lines) {
  const grid = parse(lines);
  const points = grid.flatMap((row, r) => trees(row).map((c) => [r, c]));
  const has = (r, c) => grid[r]?.[c] === "#";
  let found = 0;
  for (const [pr, pc] of points) {
    for (const [qr, qc] of points) {
      const dr = qr - pr;
      const dc = qc - pc;
      if ((dr || dc) && has(qr + dc, qc - dr) && has(pr + dc, pc - dr)) found++;
    }
  }
  return found / 4; // har kvadrat 4 tomoni orqali 4 marta sanaladi
}

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input3.txt")));
