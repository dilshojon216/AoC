// 12-kun: rekursiv xonalar — har bir xonaning 4 ta markaziy eshigi orasidagi masofalar
const START = "T";
const EXPANSIONS = 8;
const UP = 0, DOWN = 1, LEFT = 2, RIGHT = 3;
// eshikdan qo'shni xonaga: [dr, dc, qarshi eshik]
const STEP = [[-1, 0, DOWN], [1, 0, UP], [0, -1, RIGHT], [0, 1, LEFT]];

// xona nomi -> { names: nomlar jadvali, plan: devor/bo'sh jadvali }
function parse(lines) {
  const rooms = {};
  for (let i = 0; i < lines.length; ) {
    const line = lines[i].trim();
    if (!line.startsWith("Room")) { i++; continue; }
    const name = line.split('"')[1];
    i += 2;
    const names = [], plan = [];
    for (; i < lines.length && lines[i].trim() !== ""; i++) names.push(lines[i].trim());
    i++;
    for (; i < lines.length && lines[i].trim() !== ""; i++) plan.push(lines[i].trim());
    rooms[name] = { names, plan };
  }
  return rooms;
}

// har bir devordagi yagona ochiq katak: yuqori, pastki, chap, o'ng
function doorCells(plan) {
  const n = plan.length;
  let left = 0, right = 0;
  for (let r = 0; r < n; r++) {
    if (plan[r][0] === ".") left = r;
    if (plan[r][n - 1] === ".") right = r;
  }
  return [[0, plan[0].indexOf(".")], [n - 1, plan[n - 1].indexOf(".")], [left, 0], [right, n - 1]];
}

// oddiy xonada 4 ta eshik orasidagi eng qisqa yo'l (BFS)
function leafMatrix(plan) {
  const n = plan.length;
  const doors = doorCells(plan);
  return doors.map(([sr, sc]) => {
    const dist = new Array(n * n).fill(-1);
    dist[sr * n + sc] = 0;
    const queue = [sr * n + sc];
    for (let head = 0; head < queue.length; head++) {
      const cur = queue[head];
      const r = Math.floor(cur / n), c = cur % n;
      for (const [dr, dc] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) {
        const nr = r + dr, nc = c + dc;
        if (nr >= 0 && nr < n && nc >= 0 && nc < n && plan[nr][nc] === "." && dist[nr * n + nc] < 0) {
          dist[nr * n + nc] = dist[cur] + 1;
          queue.push(nr * n + nc);
        }
      }
    }
    return doors.map(([r, c]) => (dist[r * n + c] < 0 ? Infinity : dist[r * n + c]));
  });
}

// kichik ikkilik uyum (min-heap): [masofa, tugun] juftliklari
class Heap {
  constructor() { this.items = []; }
  push(item) {
    const a = this.items;
    a.push(item);
    for (let i = a.length - 1; i > 0; ) {
      const p = (i - 1) >> 1;
      if (a[p][0] <= a[i][0]) break;
      [a[p], a[i]] = [a[i], a[p]];
      i = p;
    }
  }
  pop() {
    const a = this.items, top = a[0], last = a.pop();
    if (a.length) {
      a[0] = last;
      for (let i = 0; ; ) {
        let m = i;
        for (const c of [2 * i + 1, 2 * i + 2]) if (c < a.length && a[c][0] < a[m][0]) m = c;
        if (m === i) break;
        [a[m], a[i]] = [a[i], a[m]];
        i = m;
      }
    }
    return top;
  }
  get size() { return this.items.length; }
}

// jadvaldagi har bir nom o'rniga uning matritsasi qo'yiladi: tugunlar (katak, eshik);
// katak ichida matritsa, qo'shni kataklar orasida 1 qadam. Natija: markaziy 4 eshik orasidagi masofalar
function compose(names, matrices) {
  const n = names.length, mid = Math.floor(n / 2);
  const ports = [mid, (n - 1) * n + mid, mid * n, mid * n + n - 1];
  return [0, 1, 2, 3].map((s) => {
    const dist = new Array(n * n * 4).fill(Infinity);
    const source = ports[s] * 4 + s;
    dist[source] = 0;
    const heap = new Heap();
    heap.push([0, source]);
    while (heap.size) {
      const [d, node] = heap.pop();
      if (d > dist[node]) continue;
      const cell = Math.floor(node / 4), door = node % 4;
      const i = Math.floor(cell / n), j = cell % n;
      const matrix = matrices[names[i][j]];
      for (let other = 0; other < 4; other++) {
        if (other !== door && d + matrix[door][other] < dist[cell * 4 + other]) {
          dist[cell * 4 + other] = d + matrix[door][other];
          heap.push([dist[cell * 4 + other], cell * 4 + other]);
        }
      }
      const ni = i + STEP[door][0], nj = j + STEP[door][1];
      if (ni >= 0 && ni < n && nj >= 0 && nj < n) {
        const next = (ni * n + nj) * 4 + STEP[door][2];
        if (d + 1 < dist[next]) {
          dist[next] = d + 1;
          heap.push([d + 1, next]);
        }
      }
    }
    return [0, 1, 2, 3].map((t) => dist[ports[t] * 4 + t]);
  });
}

function fewestSteps(lines) {
  const rooms = parse(lines);
  let matrices = {};
  for (const [name, room] of Object.entries(rooms)) matrices[name] = leafMatrix(room.plan);
  for (let level = 0; level <= EXPANSIONS; level++) {
    const next = {};
    for (const [name, room] of Object.entries(rooms)) next[name] = compose(room.names, matrices);
    matrices = next;
  }
  return matrices[START][LEFT][RIGHT];
}

module.exports = { fewestSteps };
