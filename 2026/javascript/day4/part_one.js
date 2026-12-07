// 4-kun: '?' belgili satrlarning eng qisqa davrlari yig'indisi
const { read } = require("../lib");

// p mos, agar har bir i % p guruhida ko'pi bilan bitta xil ma'lum rang bo'lsa
function fits(code, p) {
  const seen = new Array(p);
  for (let i = 0; i < code.length; i++) {
    if (code[i] === "?") continue;
    if (seen[i % p] && seen[i % p] !== code[i]) return false;
    seen[i % p] = code[i];
  }
  return true;
}

function shortestPeriod(code) {
  for (let p = 1; p < code.length; p++) if (fits(code, p)) return p;
  return code.length;
}

const partOne = (lines) =>
  lines.map((l) => l.trim()).filter(Boolean).reduce((sum, l) => sum + shortestPeriod(l), 0);

module.exports = { partOne, shortestPeriod };
if (require.main === module) console.log("Part 1:", partOne(read("input4.txt")));
