// 9-kun: shikastlangan simlarni qo'shnilariga qarab tiklash
// yo'nalishlar: 0=yuqori, 1=past, 2=chap, 3=o'ng; qarama-qarshisi = i ^ 1
const DR = [-1, 1, 0, 0];
const DC = [0, 0, -1, 1];
const SHAPES = "|-F7LJ";
// har bir shaklning ulanish bitlari (U=1, D=2, L=4, R=8) va bosib chiqarish vaqti
const MASK = [3, 12, 10, 6, 9, 5];
const COST = [2, 3, 5, 7, 11, 13];

const mask = (ch) => {
  const k = SHAPES.indexOf(ch);
  return k < 0 ? 0 : MASK[k];
};

// Shakl qo'shnilar bilan ziddiyatga kirmaydimi?
function fits(grid, r, c, shape) {
  for (let d = 0; d < 4; d++) {
    const near = grid[r + DR[d]]?.[c + DC[d]] ?? "#"; // chetdan tashqari = to'siq
    const nearLinks = (mask(near) & (1 << (d ^ 1))) !== 0;
    if (shape & (1 << d)) {
      // chetga yoki to'siqqa ulanib bo'lmaydi; ma'lum qo'shni ham bizga ulanishi kerak
      if (near === "#" || (near !== "." && !nearLinks)) return false;
    } else if (nearLinks) {
      // qo'shni bizga ulanyapti, lekin biz unga ulanmaymiz
      return false;
    }
  }
  return true;
}

// Faqat bitta shaklga to'g'ri keladigan '.' katakchalarni to'ldiradi
function deduce(lines) {
  const grid = lines.filter((line) => line).map((line) => [...line]);
  const queue = [];
  const queued = grid.map((row) => row.map(() => false));
  grid.forEach((row, r) =>
    row.forEach((ch, c) => {
      if (ch === ".") {
        queue.push([r, c]);
        queued[r][c] = true;
      }
    }),
  );
  for (let head = 0; head < queue.length; head++) {
    const [r, c] = queue[head];
    queued[r][c] = false;
    if (grid[r][c] !== ".") continue;
    const options = MASK.map((m, k) => k).filter((k) => fits(grid, r, c, MASK[k]));
    if (options.length !== 1) continue;
    grid[r][c] = SHAPES[options[0]];
    // bu katak o'zgardi: noaniq qo'shnilar yangi ma'lumot oladi
    for (let d = 0; d < 4; d++) {
      const nr = r + DR[d];
      const nc = c + DC[d];
      if (grid[nr]?.[nc] === "." && !queued[nr][nc]) {
        queued[nr][nc] = true;
        queue.push([nr, nc]);
      }
    }
  }
  return grid;
}

function printTime(grid) {
  let total = 0;
  grid.forEach((row, r) =>
    row.forEach((ch, c) => {
      const k = SHAPES.indexOf(ch);
      // holat koeffitsiyenti: 1 + qator + 1000 * ustun
      if (k >= 0) total += COST[k] * (1 + r + 1000 * c);
    }),
  );
  return total;
}

// --- 2-qism: barcha simlar bitta yopiq halqa bo'lishi kerak ---
// Katak holati: ruxsat etilgan ulanishlar to'plami. Ulanish — 4 bitli son
// (1=yuqori, 2=past, 4=chap, 8=o'ng); to'plam esa 16 bitli son (m-bit = m ruxsat).
const WITH = [0xaaaa, 0xcccc, 0xf0f0, 0xff00]; // d tomonga ulanadiganlar
const WITHOUT = [0x5555, 0x3333, 0x0f0f, 0x00ff]; // d tomonga ulanmaydiganlar
const EVERY_SHAPE = MASK.reduce((set, m) => set | (1 << m), 0);

// Ikki uchi yonma-yon turgan yo'lni ulab bo'lmaydi: bu halqani barcha kataklar kirmay yopadi.
// Atrofdagi to'siq qatlami tufayli chekka alohida tekshirilmaydi.
function repair(lines) {
  const rows = lines.filter((line) => line);
  const stride = rows[0].length + 2;
  const off = [-stride, stride, -1, 1]; // yuqori, past, chap, o'ng; qarama-qarshisi = d ^ 1
  const dom = new Array((rows.length + 2) * stride).fill(1); // 1 = faqat "hech qayoqqa ulanmaydi" (to'siq)
  const cells = [];
  rows.forEach((row, r) =>
    [...row].forEach((ch, c) => {
      if (ch === "#") return;
      const i = (r + 1) * stride + c + 1;
      dom[i] = ch === "." ? EVERY_SHAPE : 1 << MASK[SHAPES.indexOf(ch)];
      cells.push(i);
    }),
  );
  const forced = (i, d) => (dom[i] & WITHOUT[d]) === 0;

  const queued = new Uint8Array(dom.length);
  let queue = [...cells];
  queue.forEach((i) => (queued[i] = 1));
  // Qo'shnilar bilan kelishmaydigan holatlarni olib tashlaydi (to'xtaguncha)
  const agree = () => {
    for (let head = 0; head < queue.length; head++) {
      const i = queue[head];
      queued[i] = 0;
      let next = dom[i];
      for (let d = 0; d < 4; d++) {
        const near = dom[i + off[d]];
        let ok = 0;
        if (near & WITH[d ^ 1]) ok |= WITH[d];
        if (near & WITHOUT[d ^ 1]) ok |= WITHOUT[d];
        next &= ok;
      }
      if (next === 0) throw new Error("ziddiyat: halqa yo'q");
      if (next !== dom[i]) {
        dom[i] = next;
        for (const o of off) {
          const j = i + o;
          if (dom[j] !== 1 && !queued[j]) {
            queued[j] = 1;
            queue.push(j);
          }
        }
      }
    }
    queue = [];
  };

  for (;;) {
    agree();
    // aniq ulanishlardan yo'llar (komponentalar) yig'iladi
    const parent = dom.map((_, i) => i);
    const size = new Array(dom.length).fill(1);
    const find = (x) => {
      while (parent[x] !== x) x = parent[x] = parent[parent[x]];
      return x;
    };
    for (const i of cells) {
      for (const d of [1, 3]) {
        // past va o'ng: har bir ulanish bir marta
        if (!forced(i, d)) continue;
        const a = find(i);
        const b = find(i + off[d]);
        if (a !== b) {
          parent[a] = b;
          size[b] += size[a];
        } else if (size[a] !== cells.length) {
          throw new Error("ziddiyat: barcha katakni qamramagan halqa");
        }
      }
    }
    const ends = new Map();
    for (const i of cells) {
      if ([0, 1, 2, 3].filter((d) => forced(i, d)).length !== 1) continue;
      const root = find(i);
      ends.set(root, [...(ends.get(root) ?? []), i]);
    }
    for (const [root, [first, second, ...more]] of ends) {
      if (second === undefined || more.length || size[root] >= cells.length) continue;
      for (let d = 0; d < 4; d++) {
        if (first + off[d] === second && !forced(first, d) && dom[first] & WITH[d]) {
          dom[first] &= WITHOUT[d]; // uchlarni ulamaymiz
          for (const o of off) {
            if (dom[first + o] !== 1 && !queued[first + o]) {
              queued[first + o] = 1;
              queue.push(first + o);
            }
          }
        }
      }
    }
    if (!queue.length) break;
  }

  let total = 0;
  for (const i of cells) {
    if (dom[i] & (dom[i] - 1)) throw new Error("yechim bir qiymatli emas");
    const k = MASK.indexOf(31 - Math.clz32(dom[i]));
    // holat koeffitsiyenti: 1 + qator + 1000 * ustun
    total += COST[k] * (1 + (Math.floor(i / stride) - 1) + 1000 * ((i % stride) - 1));
  }
  return total;
}

module.exports = { deduce, printTime, repair };
