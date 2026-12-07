// 2016, 1-kun, 2-qism: ikki marta bosilgan birinchi nuqta
const fs = require("fs");
const { parse, INPUT } = require("./part_one");

function partTwo(text) {
  let x = 0;
  let y = 0;
  // Set massivlarni qiymati bo'yicha solishtirmaydi, shuning uchun kalit satr
  const visited = new Set(["0,0"]);
  for (const { dx, dy, length } of parse(text)) {
    for (let i = 0; i < length; i++) {
      x += dx;
      y += dy;
      const key = `${x},${y}`;
      if (visited.has(key)) return Math.abs(x) + Math.abs(y);
      visited.add(key);
    }
  }
  return -1;
}

module.exports = { partTwo };

if (require.main === module) {
  console.log("Part 2:", partTwo(fs.readFileSync(INPUT, "utf8")));
}
