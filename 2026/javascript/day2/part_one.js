// 2-kun: berilgan tartibda yurilgan masofa
const { read } = require("../lib");

const WAYPOINTS = "roygbv";

// cur dan keyingi `color` gacha masofa: 1..6 (xuddi shu rang = to'liq sikl)
const distance = (cur, color) => (WAYPOINTS.indexOf(color) - cur + 6) % 6 || 6;
const colors = (lines) => [...lines.join("")].filter((c) => WAYPOINTS.includes(c));

function partOne(lines) {
  let total = 0;
  let cur = 0;
  for (const c of colors(lines)) {
    total += distance(cur, c);
    cur = WAYPOINTS.indexOf(c);
  }
  return total;
}

module.exports = { partOne, distance, colors, WAYPOINTS };
if (require.main === module) console.log("Part 1:", partOne(read("input2.txt")));
