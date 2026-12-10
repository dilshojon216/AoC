// 2016, 2-kun, 2-qism: romb shaklidagi paneldagi kod
const fs = require("fs");
const { press, INPUT } = require("./part_one");

const DIAMOND = ["  1  ", " 234 ", "56789", " ABC ", "  D  "];

const partTwo = (text) => press(text, DIAMOND);

module.exports = { partTwo };

if (require.main === module) {
  console.log("Part 2:", partTwo(fs.readFileSync(INPUT, "utf8")));
}
