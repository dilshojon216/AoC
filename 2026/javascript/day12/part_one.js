// 12-kun, 1-qism: rekursiv xonalar orqali chap ustundan o'ng ustungacha eng qisqa yo'l
const { read } = require("../lib");
const { fewestSteps } = require("./lib");

const partOne = (lines) => fewestSteps(lines);

module.exports = { partOne };
if (require.main === module) console.log("Part 1:", partOne(read("input12.txt")));
