// 2016, 2-kun, 1-qism: 3×3 paneldagi kod
const fs = require("fs");
const path = require("path");

const INPUT = path.join(__dirname, "../../java/src/inputs/input2.txt");
// harf -> [qator o'zgarishi, ustun o'zgarishi]
const STEP = { U: [-1, 0], D: [1, 0], L: [0, -1], R: [0, 1] };
// panellar rasm ko'rinishida: bo'sh joy (" ") — tugma yo'q
const SQUARE = ["123", "456", "789"];

// har bir qator oxirida turgan tugmani yig'adi
function press(text, pad) {
  // 5 tugmasidan boshlaymiz
  let row = pad.findIndex((line) => line.includes("5"));
  let col = pad[row].indexOf("5");
  let code = "";
  for (const line of text.trim().split(/\s+/)) {
    for (const letter of line) {
      const [dr, dc] = STEP[letter];
      const r = row + dr;
      const c = col + dc;
      // panel ichida va u yerda tugma bo'lsagina yuramiz (pad[-1] → undefined)
      const key = pad[r]?.[c];
      if (key !== undefined && key !== " ") [row, col] = [r, c];
    }
    // qator tugadi: shu tugmani yozamiz
    code += pad[row][col];
  }
  return code;
}

const partOne = (text) => press(text, SQUARE);

module.exports = { press, partOne, INPUT };

if (require.main === module) {
  console.log("Part 1:", partOne(fs.readFileSync(INPUT, "utf8")));
}
