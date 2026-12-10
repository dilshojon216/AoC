// 10-kun, 2-qism: umumiy buyruq bilan har bir hudud uchun eng kam buyruqlar ko'paytmasi
const { read } = require("../lib");
const { regions, broadcastMoves } = require("./lib");

const partTwo = (lines) => regions(lines).reduce((product, grid) => product * broadcastMoves(grid), 1);

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input10.txt")));
