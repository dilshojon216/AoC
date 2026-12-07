// 1-kun: eng kam uchraydigan 3 ta ID ko'paytmasi
const { read } = require("../lib");
const { countIds, product3 } = require("./part_one");

const partTwo = (lines) => product3(countIds(lines), (a, b) => a[1] - b[1]);

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input1.txt")));
