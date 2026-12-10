"""AoC 2026 - Day 10: Icy Expanse"""

from collections import deque


def regions(data: list[str]) -> list[list[str]]:
    """Bo'sh qatorlar bilan ajratilgan hududlar."""
    result, block = [], []
    for line in data + [""]:
        if line.strip():
            block.append(line)
        elif block:
            result.append(block)
            block = []
    return result


def distances(grid: list[str], start: tuple[int, int]) -> dict[tuple[int, int], int]:
    """BFS: robotdan har bir yo'lgacha qadamlar soni (# — kristall, o'tib bo'lmaydi)."""
    dist = {start: 0}
    queue = deque([start])
    while queue:
        r, c = queue.popleft()
        for nr, nc in ((r - 1, c), (r + 1, c), (r, c - 1), (r, c + 1)):
            if grid[nr][nc] != "#" and (nr, nc) not in dist:
                dist[(nr, nc)] = dist[(r, c)] + 1
                queue.append((nr, nc))
    return dist


def fewest_moves(grid: list[str]) -> int:
    """Har bir robotni alohida panohga: eng arzon juftlash (bitmask DP).

    Robotlar bir-birini to'sib qo'yishi mumkin, lekin topilgan yo'llarni navbat bilan
    bajarish har doim mumkin bo'ldi — demak juftlash narxi aniq javob.
    """
    cells = [(r, c, ch) for r, row in enumerate(grid) for c, ch in enumerate(row)]
    robots = [(r, c) for r, c, ch in cells if ch == "@"]
    shelters = [(r, c) for r, c, ch in cells if ch == "S"]
    far = 10**9
    cost = []
    for robot in robots:
        dist = distances(grid, robot)
        cost.append([dist.get(s, far) for s in shelters])

    # best[mask] — birinchi popcount(mask) ta robot mask'dagi panohlarni egallagandagi eng kam qadam
    best = [far] * (1 << len(shelters))
    best[0] = 0
    for mask in range(1 << len(shelters)):
        i = mask.bit_count()
        if best[mask] == far or i == len(robots):
            continue
        for j in range(len(shelters)):
            if not mask >> j & 1:
                best[mask | 1 << j] = min(best[mask | 1 << j], best[mask] + cost[i][j])
    # panoh robotlardan ko'p bo'lishi ham mumkin: barcha robotlar joylashgan holatlardan eng kichigi
    return min(best[m] for m in range(1 << len(shelters)) if m.bit_count() == len(robots))


def solution1(data: list[str]) -> int:
    result = 1
    for grid in regions(data):
        result *= fewest_moves(grid)
    return result


# ---------- 2-qism: umumiy buyruq (broadcast) ----------
# Har bir robot o'z bo'lmasida yuradi, bo'lmalar bir-biridan ajralgan.
# Bo'lma = kichik avtomat: katak -> 4 yo'nalishdagi keyingi katak (devor bo'lsa joyida qoladi).
STEPS = ((-1, 0), (1, 0), (0, -1), (0, 1))


def chamber(grid: list[str], robot: tuple[int, int]) -> tuple[list[list[int]], list[bool], int]:
    cells = sorted(distances(grid, robot))
    index = {cell: i for i, cell in enumerate(cells)}
    moves = [[index.get((r + dr, c + dc), i) for i, (r, c) in enumerate(cells)] for dr, dc in STEPS]
    shelter = [grid[r][c] == "S" for r, c in cells]
    return moves, shelter, index[robot]


def pair_distance(a, b) -> list[int]:
    """Ikki robot birga: (x, y) holatdan ikkalasi ham panohda bo'lguncha eng kam buyruq.
    Maqsaddan orqaga BFS — har bir yo'nalish uchun 'qayerdan kelish mumkin' ro'yxati."""
    (moves_a, shelter_a, _), (moves_b, shelter_b, _) = a, b
    na, nb = len(shelter_a), len(shelter_b)
    back = []
    for d in range(4):
        from_a = [[] for _ in range(na)]
        from_b = [[] for _ in range(nb)]
        for x in range(na):
            from_a[moves_a[d][x]].append(x)
        for y in range(nb):
            from_b[moves_b[d][y]].append(y)
        back.append((from_a, from_b))
    dist = [-1] * (na * nb)
    queue = deque()
    for x in range(na):
        for y in range(nb):
            if shelter_a[x] and shelter_b[y]:
                dist[x * nb + y] = 0
                queue.append(x * nb + y)
    while queue:
        state = queue.popleft()
        x, y = divmod(state, nb)
        for from_a, from_b in back:
            for px in from_a[x]:
                for py in from_b[y]:
                    prev = px * nb + py
                    if dist[prev] < 0:
                        dist[prev] = dist[state] + 1
                        queue.append(prev)
    return dist


def broadcast_moves(grid: list[str]) -> int:
    """A*: holat — barcha robotlar o'rni; baho — juftliklar masofasining eng kattasi
    (har bir juftlik alohida ham shuncha buyruqsiz panohga kira olmaydi)."""
    robots = [(r, c) for r, row in enumerate(grid) for c, ch in enumerate(row) if ch == "@"]
    rooms = [chamber(grid, robot) for robot in robots]
    k = len(rooms)
    pairs = [(i, j) for i in range(k) for j in range(i + 1, k)] or [(0, 0)]
    tables = [(i, j, len(rooms[j][1]), pair_distance(rooms[i], rooms[j])) for i, j in pairs]

    def estimate(state: tuple[int, ...]) -> int:
        return max(dist[state[i] * nb + state[j]] for i, j, nb, dist in tables)

    start = tuple(room[2] for room in rooms)
    cost = {start: 0}
    # baho izchil, shuning uchun f kamaymaydi: navbat o'rniga f bo'yicha "chelaklar"
    buckets = [[] for _ in range(estimate(start) + 1)]
    buckets[-1].append(start)
    f = estimate(start)
    while True:
        while not buckets[f]:
            f += 1
        state = buckets[f].pop()
        g = cost[state]
        h = f - g
        if g + estimate(state) != f:
            continue  # eskirgan yozuv
        if h == 0:
            return g  # barcha juftliklar panohda — demak hamma panohda
        for d in range(4):
            nxt = tuple(rooms[i][0][d][x] for i, x in enumerate(state))
            if g + 1 < cost.get(nxt, 1 << 30):
                cost[nxt] = g + 1
                nf = g + 1 + estimate(nxt)
                while len(buckets) <= nf:
                    buckets.append([])
                buckets[nf].append(nxt)


def solution2(data: list[str]) -> int:
    result = 1
    for grid in regions(data):
        result *= broadcast_moves(grid)
    return result


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
