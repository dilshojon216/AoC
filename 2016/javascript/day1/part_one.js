// 2016, 1-kun, 1-qism: oxirgi nuqtagacha masofa
const fs = require("fs");
const path = require("path");

// 0=Shimol 1=Sharq 2=Janub 3=G'arb
const MOVES = [[0, 1], [1, 0], [0, -1], [-1, 0]];
const INPUT = path.join(__dirname, "../../java/src/inputs/input1.txt");

// Har bir buyruqni { dx, dy, length } ga aylantiradi
function parse(text) {
  let direction = 0;
  return text.trim().split(", ").map((step) => {
    // JS'da -1 % 4 = -1, shuning uchun chapga burilish +3
    direction = (direction + (step[0] === "R" ? 1 : 3)) % 4;
    const [dx, dy] = MOVES[direction];
    return { dx, dy, length: Number(step.slice(1)) };
  });
}

function partOne(text) {
  let x = 0;
  let y = 0;
  for (const { dx, dy, length } of parse(text)) {
    x += dx * length;
    y += dy * length;
  }
  return Math.abs(x) + Math.abs(y);
}

module.exports = { parse, partOne, INPUT };

if (require.main === module) {
  console.log("Part 1:", partOne(fs.readFileSync(INPUT, "utf8")));
}
