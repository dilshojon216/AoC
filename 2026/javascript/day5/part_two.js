// 5-kun: ekran 4 xonali, bosishlar soni cheklanmagan
const { read } = require("../lib");
const { reachable } = require("./part_one");

const partTwo = (lines) => reachable(lines, Infinity, 9999);

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input5.txt")));
