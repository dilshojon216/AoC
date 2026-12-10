// 10-kun, 1-qism: har bir hudud uchun eng kam buyruqlar ko'paytmasi
const { read } = require("../lib");
const { regions, fewestMoves } = require("./lib");

const partOne = (lines) => regions(lines).reduce((product, grid) => product * fewestMoves(grid), 1);

module.exports = { partOne };
if (require.main === module) console.log("Part 1:", partOne(read("input10.txt")));
