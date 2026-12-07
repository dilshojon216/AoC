// 6-kun: setkani koordinatalarga joylab, uchta tayanch bo'yicha burish
const { read } = require("../lib");
const { parse, distances, corners } = require("./part_one");

// Yonma-yon ikki burchakdan masofa: dA = x + y, dB = (side - 1 - x) + y
function embed(graph) {
  const side = Math.round(Math.sqrt(graph.size));
  const all = corners(graph);
  const a = distances(graph, all[0]);
  const b = distances(graph, all.find((c) => a.get(c) === side - 1));
  return new Map([...graph.keys()].map((light) => [light, [
    (a.get(light) - b.get(light) + side - 1) / 2,
    (a.get(light) + b.get(light) - (side - 1)) / 2,
  ]]));
}

// Tayanchlar shart matnidan, shuning uchun git'ga kirmaydigan faylda:
// uch qator "chiroq x y", oxirgi qator qidirilayotgan chiroq
function partTwo(lines) {
  const rows = read("input6_anchors.txt").map((row) => row.trim().split(/\s+/).map(Number));
  const [target] = rows.pop();
  const pos = embed(parse(lines));
  const [[id0, ...t0], [id1, ...t1], [id2, ...t2]] = rows;
  const minus = (p, q) => [p[0] - q[0], p[1] - q[1]];
  const d1 = minus(pos.get(id1), pos.get(id0));
  const d2 = minus(pos.get(id2), pos.get(id0));
  const e1 = minus(t1, t0);
  const e2 = minus(t2, t0);
  const det = d1[0] * d2[1] - d1[1] * d2[0];
  const adj = [[d2[1], -d2[0]], [-d1[1], d1[0]]]; // det * (D teskarisi)
  const [rx, ry] = minus(pos.get(target), pos.get(id0));
  return t0.map((base, i) => {
    const row = [e1[i], e2[i]];
    const m = [0, 1].map((j) => row[0] * adj[0][j] + row[1] * adj[1][j]);
    const total = (m[0] * rx + m[1] * ry) / det;
    if (!Number.isInteger(total)) throw new Error("aylantirish butun koordinata bermadi");
    return base + total;
  }).join(",");
}

module.exports = { partTwo };
if (require.main === module) console.log("Part 2:", partTwo(read("input6.txt")));
