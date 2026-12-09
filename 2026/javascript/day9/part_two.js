// 9-kun, 2-qism: barcha simlar bitta yopiq halqa bo'lgandagi bosib chiqarish vaqti
const { read } = require("../lib");
const { repair } = require("./lib");

const partTwo = (lines) => repair(lines);

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input9.txt")));
