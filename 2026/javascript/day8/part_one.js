// 8-kun: kengaytirilgan satrdan parolni o'qish
const { read } = require("../lib");

const value = (lines, row) => lines[row].split(":")[1].trim();

// N-qadamda N-harfdan boshlab N ta harf teskari tartibda oxiriga qo'shiladi
function extend(seed, size) {
  const text = [...seed];
  for (let n = 1; text.length < size; n++) {
    for (let i = 2 * n - 2; i >= n - 1; i--) text.push(text[i]);
  }
  return text.join("");
}

function partOne(lines) {
  const start = Number(value(lines, 1)) - 1; // shartda sanoq 1 dan
  const end = start + Number(value(lines, 2));
  return extend(value(lines, 0), end).slice(start, end);
}

module.exports = { partOne };
if (require.main === module) console.log("Part 1:", partOne(read("input8.txt")));
