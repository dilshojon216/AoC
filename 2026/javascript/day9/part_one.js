// 9-kun, 1-qism: aniq deduksiya qilish mumkin bo'lgan simlarning bosib chiqarish vaqti
const { read } = require("../lib");
const { deduce, printTime } = require("./lib");

const partOne = (lines) => printTime(deduce(lines));

module.exports = { partOne };
if (require.main === module) console.log("Part 1:", partOne(read("input9.txt")));
