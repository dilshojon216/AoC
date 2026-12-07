// 2-kun: greedy — har qadamda eng uzoq rang
const { read } = require("../lib");
const { distance, colors, WAYPOINTS } = require("./part_one");

function partTwo(lines) {
  const left = new Map();
  for (const c of colors(lines)) left.set(c, (left.get(c) ?? 0) + 1);
  let total = 0;
  let cur = 0;
  while (left.size) {
    const color = [...left.keys()].reduce((a, b) => (distance(cur, b) > distance(cur, a) ? b : a));
    total += distance(cur, color);
    cur = WAYPOINTS.indexOf(color);
    left.set(color, left.get(color) - 1);
    if (left.get(color) === 0) left.delete(color);
  }
  return total;
}

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input2.txt")));
