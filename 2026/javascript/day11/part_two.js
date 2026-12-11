// 11-kun, 2-qism: qancha joy raqami 2026-buyumni beradi
const { read } = require("../lib");
const { START, parse, preimage } = require("./lib");

const partTwo = (lines) => preimage(parse(lines), START).reduce((sum, [a, b]) => sum + b - a + 1, 0);

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input11.txt")));
