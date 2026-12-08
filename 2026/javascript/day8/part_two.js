// 8-kun, 2-qism: satrni qurmasdan, harf qayerdan ko'chirilganini orqaga kuzatish
const { read } = require("../lib");

const SHIFT = 100_000_000_000_000; // 2^53 dan kichik, Number aniq saqlaydi

// Cheksiz satrning p-harfi (sanoq 1 dan)
function letter(seed, p) {
  while (p > seed.length) {
    const m = p - seed.length;
    let n = Math.floor((Math.sqrt(8 * m + 1) - 1) / 2);
    while ((n * (n + 1)) / 2 < m) n++;
    while ((n * (n - 1)) / 2 >= m) n--;
    p = 2 * n - (m - (n * (n - 1)) / 2);
  }
  return seed[p - 1];
}

function partTwo(lines) {
  const [seed, start, length] = lines.slice(0, 3).map((line) => line.split(":")[1].trim());
  return Array.from({ length: Number(length) }, (_, i) => letter(seed, Number(start) + SHIFT + i)).join("");
}

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input8.txt")));
