// 7-kun: yangi nuqta chiqmay qolguncha ko'rsatmalarni takror qo'llash
const { read } = require("../lib");

const AT = /^(\w+) is at (-?\d+),(-?\d+)$/;
const OFFSET = /^(\w+) is ([+-]\d+),([+-]\d+) from (\w+)$/;
const BETWEEN = /^(\w+) is between (\w+) and (\w+)$/;

function partOne(lines) {
  const known = new Map();
  const pending = []; // bitta nom bir necha qatorda ta'riflanishi mumkin
  for (const line of lines.map((l) => l.trim())) {
    let m;
    if ((m = line.match(AT))) known.set(m[1], [Number(m[2]), Number(m[3])]);
    else if ((m = line.match(OFFSET))) pending.push([m[1], [m[4]], [Number(m[2]), Number(m[3])]]);
    else if ((m = line.match(BETWEEN))) pending.push([m[1], [m[2], m[3]], null]);
  }
  for (let changed = true; changed; ) {
    changed = false;
    for (const [name, needs, offset] of pending) {
      if (known.has(name) || !needs.every((n) => known.has(n))) continue;
      const [a, b] = needs.map((n) => known.get(n));
      known.set(name, offset ? [a[0] + offset[0], a[1] + offset[1]] : [(a[0] + b[0]) / 2, (a[1] + b[1]) / 2]);
      changed = true;
    }
  }
  return known.get("SHOVEL").join(",");
}

module.exports = { partOne, AT, OFFSET, BETWEEN };
if (require.main === module) console.log("Part 1:", partOne(read("input7.txt")));
