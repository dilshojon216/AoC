// Ishlatish: node main.js <kun>
const fs = require("fs");
const path = require("path");

const day = Number(process.argv[2]);
const dir = path.join(__dirname, `day${day}`);
if (!fs.existsSync(dir)) {
  console.log("Ishlatish: node main.js <kun>");
  process.exit(0);
}
// Barcha tillar bitta input papkasidan o'qiydi
const input = fs.readFileSync(path.join(__dirname, `../java/src/inputs/input${day}.txt`), "utf8").trim();
const start = process.hrtime.bigint();
console.log("Part 1:", require(path.join(dir, "part_one")).partOne(input));
console.log("Part 2:", require(path.join(dir, "part_two")).partTwo(input));
console.log(`Runtime: ${(process.hrtime.bigint() - start) / 1000000n} ms`);
