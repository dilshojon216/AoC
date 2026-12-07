// Ishlatish: node main.js <kun>
const fs = require("fs");
const path = require("path");
const { read } = require("./lib");

const day = Number(process.argv[2]);
const dir = path.join(__dirname, `day${day}`);
if (!fs.existsSync(dir)) {
  console.log("Ishlatish: node main.js <kun>");
  process.exit(0);
}
const start = process.hrtime.bigint();
const lines = read(`input${day}.txt`);
console.log(`PART-1:${require(path.join(dir, "part_one")).partOne(lines)}`);
console.log(`PART-2:${require(path.join(dir, "part_two")).partTwo(lines)}`);
console.log(`Runtime: ${(process.hrtime.bigint() - start) / 1000000n} ms`);
