// 5-kun: 3 marta bosishda hosil bo'ladigan sonlar yig'indisi
const { read } = require("../lib");

// Ekrandagi `value` ga bitta tugma bosilgandan keyingi son
function press(value, button) {
  const op = button.replace(/[[\]]/g, "");
  if (op === "oct") return Number(value.toString(8));
  if (op === "bksp") return Math.floor(value / 10);
  if (op.includes("->")) {
    const [from, to] = op.split("->");
    return Number(String(value).replaceAll(from, to));
  }
  if (op[0] === "*") return value * Number(op.slice(1));
  if (op[0] === "/") return Math.floor(value / Number(op.slice(1)));
  return Number(String(value) + op); // Number("09") === 9
}

// 0 dan boshlab hosil bo'ladigan sonlar; `limit` dan oshiradigan tugma ishlamaydi
function reachable(lines, presses = Infinity, limit = Infinity) {
  const buttons = lines.join(" ").split(/\s+/).filter(Boolean);
  const seen = new Set([0]);
  let frontier = [0];
  for (; frontier.length && presses > 0; presses--) {
    const next = [];
    for (const v of frontier) {
      for (const b of buttons) {
        const r = press(v, b);
        if (r <= limit && !seen.has(r)) {
          seen.add(r);
          next.push(r);
        }
      }
    }
    frontier = next;
  }
  return [...seen].reduce((sum, v) => sum + v, 0);
}

const partOne = (lines) => reachable(lines, 3);

module.exports = { partOne, reachable };
if (require.main === module) console.log("Part 1:", partOne(read("input5.txt")));
