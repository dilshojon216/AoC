// 4-kun: hamma qatorlar bitta uzun satr
const { read } = require("../lib");
const { shortestPeriod } = require("./part_one");

const partTwo = (lines) => shortestPeriod(lines.map((l) => l.trim()).join(""));

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input4.txt")));
