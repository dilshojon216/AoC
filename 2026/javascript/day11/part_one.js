// 11-kun, 1-qism: 2026-buyum qaysi joyda saqlanadi
const { read } = require("../lib");
const { START, parse, run } = require("./lib");

const partOne = (lines) => run(parse(lines), START);

module.exports = { partOne };
if (require.main === module) console.log("Part 1:", partOne(read("input11.txt")));
