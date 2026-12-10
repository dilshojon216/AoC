// 10-kun: hududlar, BFS masofalar va robot→panoh eng arzon juftlash
const FAR = 1e9;

// bo'sh qatorlar bilan ajratilgan hududlar
const regions = (lines) => {
  const result = [];
  let block = [];
  for (const line of [...lines, ""]) {
    if (line.trim()) block.push(line);
    else if (block.length) {
      result.push(block);
      block = [];
    }
  }
  return result;
};

// BFS: robotdan har bir katakkacha qadamlar (# — kristall)
const distances = (grid, width, start) => {
  const dist = new Array(grid.length * width).fill(FAR);
  dist[start] = 0;
  const queue = [start];
  for (let head = 0; head < queue.length; head++) {
    const cur = queue[head];
    for (const next of [cur - width, cur + width, cur - 1, cur + 1]) {
      if (grid[Math.floor(next / width)][next % width] !== "#" && dist[next] === FAR) {
        dist[next] = dist[cur] + 1;
        queue.push(next);
      }
    }
  }
  return dist;
};

const popcount = (x) => {
  let n = 0;
  for (; x; x &= x - 1) n++;
  return n;
};

// har bir robotni alohida panohga: eng arzon juftlash (bitmask DP)
const fewestMoves = (grid) => {
  const width = grid[0].length;
  const robots = [];
  const shelters = [];
  grid.forEach((row, r) =>
    [...row].forEach((ch, c) => {
      if (ch === "@") robots.push(r * width + c);
      if (ch === "S") shelters.push(r * width + c);
    }),
  );
  const n = shelters.length;
  const cost = robots.map((robot) => {
    const dist = distances(grid, width, robot);
    return shelters.map((s) => dist[s]);
  });
  const best = new Array(1 << n).fill(FAR);
  best[0] = 0;
  let answer = FAR;
  for (let mask = 0; mask < 1 << n; mask++) {
    if (best[mask] === FAR) continue;
    const i = popcount(mask);
    if (i === robots.length) {
      answer = Math.min(answer, best[mask]);
      continue;
    }
    for (let j = 0; j < n; j++) {
      if (!((mask >> j) & 1)) best[mask | (1 << j)] = Math.min(best[mask | (1 << j)], best[mask] + cost[i][j]);
    }
  }
  return answer;
};

// ---------- 2-qism: umumiy buyruq (broadcast) ----------

// bo'lma: katak -> 4 yo'nalishdagi keyingi katak (devor bo'lsa joyida qoladi)
const makeRoom = (grid, width, robot) => {
  const dist = distances(grid, width, robot);
  const index = new Map();
  const cells = [];
  dist.forEach((d, i) => {
    if (d < FAR) {
      index.set(i, cells.length);
      cells.push(i);
    }
  });
  const moves = [-width, width, -1, 1].map((step) =>
    cells.map((cell, i) => (dist[cell + step] < FAR ? index.get(cell + step) : i)),
  );
  const shelter = cells.map((cell) => grid[Math.floor(cell / width)][cell % width] === "S");
  return { moves, shelter, start: index.get(robot) };
};

// ikki robot birga: ikkalasi panohda bo'lguncha eng kam buyruq (maqsaddan orqaga BFS)
const pairDistance = (a, b) => {
  const na = a.shelter.length;
  const nb = b.shelter.length;
  const back = (room, n, d) => {
    const from = Array.from({ length: n }, () => []);
    for (let x = 0; x < n; x++) from[room.moves[d][x]].push(x);
    return from;
  };
  const fromA = [0, 1, 2, 3].map((d) => back(a, na, d));
  const fromB = [0, 1, 2, 3].map((d) => back(b, nb, d));
  const dist = new Int32Array(na * nb).fill(-1);
  const queue = [];
  for (let i = 0; i < na * nb; i++) {
    if (a.shelter[Math.floor(i / nb)] && b.shelter[i % nb]) {
      dist[i] = 0;
      queue.push(i);
    }
  }
  for (let head = 0; head < queue.length; head++) {
    const state = queue[head];
    const x = Math.floor(state / nb);
    const y = state % nb;
    for (let d = 0; d < 4; d++) {
      for (const px of fromA[d][x]) {
        for (const py of fromB[d][y]) {
          const prev = px * nb + py;
          if (dist[prev] < 0) {
            dist[prev] = dist[state] + 1;
            queue.push(prev);
          }
        }
      }
    }
  }
  return dist;
};

// A*: baho — juftliklar masofasining eng kattasi; navbat o'rniga f bo'yicha chelaklar
const broadcastMoves = (grid) => {
  const width = grid[0].length;
  const rooms = [];
  grid.forEach((row, r) =>
    [...row].forEach((ch, c) => {
      if (ch === "@") rooms.push(makeRoom(grid, width, r * width + c));
    }),
  );
  const k = rooms.length;
  const pairs = [];
  for (let i = 0; i < k; i++) for (let j = i + 1; j < k; j++) pairs.push([i, j]);
  if (!pairs.length) pairs.push([0, 0]);
  const tables = pairs.map(([i, j]) => pairDistance(rooms[i], rooms[j]));
  // holat kaliti — aralash asosli son (bu kirishda 2^53 dan kichik)
  const radix = [];
  let mul = 1;
  for (const room of rooms) {
    radix.push(mul);
    mul *= room.shelter.length;
  }
  const estimate = (st) =>
    pairs.reduce((best, [i, j], t) => Math.max(best, tables[t][st[i] * rooms[j].shelter.length + st[j]]), 0);
  const encode = (st) => st.reduce((key, s, i) => key + s * radix[i], 0);

  const state = rooms.map((room) => room.start);
  const cost = new Map([[encode(state), 0]]);
  let f = estimate(state);
  const buckets = Array.from({ length: f + 1 }, () => []);
  buckets[f].push(encode(state));
  for (;;) {
    while (!buckets[f].length) f++;
    const key = buckets[f].pop();
    rooms.forEach((room, i) => (state[i] = Math.floor(key / radix[i]) % room.shelter.length));
    const g = cost.get(key);
    const h = estimate(state);
    if (g + h !== f) continue; // eskirgan yozuv
    if (h === 0) return g;
    for (let d = 0; d < 4; d++) {
      const next = state.map((s, i) => rooms[i].moves[d][s]);
      const nextKey = encode(next);
      if (!(cost.get(nextKey) <= g + 1)) {
        cost.set(nextKey, g + 1);
        const nf = g + 1 + estimate(next);
        while (buckets.length <= nf) buckets.push([]);
        buckets[nf].push(nextKey);
      }
    }
  }
};

module.exports = { regions, fewestMoves, broadcastMoves };
