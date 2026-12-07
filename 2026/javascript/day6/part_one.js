// 6-kun: setka markazini burchaklardan BFS bilan topish
const { read } = require("../lib");

// Ulanishlar ikki tomonlama: `a-b,c` -> a<->b va a<->c
function parse(lines) {
  const graph = new Map();
  const link = (a, b) => (graph.get(a) ?? graph.set(a, new Set()).get(a)).add(b);
  for (const line of lines) {
    if (!line.trim()) continue;
    const [light, others] = line.trim().split("-");
    for (const other of others.split(",")) {
      link(Number(light), Number(other));
      link(Number(other), Number(light));
    }
  }
  return graph;
}

function distances(graph, start) {
  const dist = new Map([[start, 0]]);
  const queue = [start];
  for (let head = 0; head < queue.length; head++) {
    for (const next of graph.get(queue[head])) {
      if (!dist.has(next)) {
        dist.set(next, dist.get(queue[head]) + 1);
        queue.push(next);
      }
    }
  }
  return dist;
}

const corners = (graph) => [...graph].filter(([, links]) => links.size === 2).map(([light]) => light);

function partOne(lines) {
  const graph = parse(lines);
  const side = Math.round(Math.sqrt(graph.size));
  const fromCorner = corners(graph).map((c) => distances(graph, c));
  // Markaz to'rt burchakdan ham side - 1 qadam narida
  return [...graph.keys()].find((light) => fromCorner.every((d) => d.get(light) === side - 1));
}

module.exports = { partOne, parse, distances, corners };
if (require.main === module) console.log("Part 1:", partOne(read("input6.txt")));
