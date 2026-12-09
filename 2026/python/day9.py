"""AoC 2026 - Day 9: Peaceful Parlor"""

from collections import deque

# har bir belgi qaysi yo'nalishlarga ulanadi: U=yuqori, D=past, L=chap, R=o'ng
SHAPES = {
    "|": "UD",
    "-": "LR",
    "F": "DR",
    "7": "DL",
    "L": "UR",
    "J": "UL",
}
STEP = {"U": (-1, 0), "D": (1, 0), "L": (0, -1), "R": (0, 1)}
OPPOSITE = {"U": "D", "D": "U", "L": "R", "R": "L"}
# bosib chiqarish vaqti
COST = {"|": 2, "-": 3, "F": 5, "7": 7, "L": 11, "J": 13}


def fits(grid: list[list[str]], r: int, c: int, shape: str) -> bool:
    """Shakl qo'shnilar bilan ziddiyatga kirmaydimi?"""
    for d, (dr, dc) in STEP.items():
        nr, nc = r + dr, c + dc
        inside = 0 <= nr < len(grid) and 0 <= nc < len(grid[0])
        near = grid[nr][nc] if inside else "#"
        wants = d in SHAPES[shape]
        if wants:
            # chetga yoki to'siqqa ulanib bo'lmaydi; ma'lum qo'shni ham bizga ulanishi kerak
            if near == "#":
                return False
            if near != "." and OPPOSITE[d] not in SHAPES[near]:
                return False
        elif near in SHAPES and OPPOSITE[d] in SHAPES[near]:
            # qo'shni bizga ulanyapti, lekin biz unga ulanmaymiz
            return False
    return True


def deduce(data: list[str]) -> list[list[str]]:
    """Faqat bitta shaklga to'g'ri keladigan '.' katakchalarni to'ldiradi."""
    grid = [list(row) for row in data if row]
    queue = deque(
        (r, c) for r, row in enumerate(grid) for c, ch in enumerate(row) if ch == "."
    )
    queued = set(queue)
    while queue:
        r, c = queue.popleft()
        queued.discard((r, c))
        if grid[r][c] != ".":
            continue
        options = [s for s in SHAPES if fits(grid, r, c, s)]
        if len(options) != 1:
            continue
        grid[r][c] = options[0]
        # bu katak o'zgardi: noaniq qo'shnilar yangi ma'lumot oladi
        for dr, dc in STEP.values():
            nr, nc = r + dr, c + dc
            if 0 <= nr < len(grid) and 0 <= nc < len(grid[0]):
                if grid[nr][nc] == "." and (nr, nc) not in queued:
                    queued.add((nr, nc))
                    queue.append((nr, nc))
    return grid


def print_time(grid: list[list[str]]) -> int:
    total = 0
    for r, row in enumerate(grid):
        for c, ch in enumerate(row):
            if ch in COST:
                # holat koeffitsiyenti: 1 + qator + 1000 * ustun
                total += COST[ch] * (1 + r + 1000 * c)
    return total


def solution1(data: list[str]) -> int:
    return print_time(deduce(data))


# --- 2-qism: barcha simlar bitta yopiq halqa bo'lishi kerak ---
# Katakning ulanishi 4 bitli son: 1=yuqori, 2=past, 4=chap, 8=o'ng.
# Katak holati — shu sonlar to'plami (16 bitli son: m-bit yoqilgan bo'lsa, m ruxsat etiladi).
LINKS = {"|": 3, "-": 12, "F": 10, "7": 6, "L": 9, "J": 5}
COST_BY_LINK = {LINKS[ch]: COST[ch] for ch in LINKS}
FULL = 0xFFFF
WITH = [sum(1 << m for m in range(16) if m >> d & 1) for d in range(4)]  # d tomonga ulanadiganlar
WITHOUT = [FULL & ~w for w in WITH]
EVERY_SHAPE = sum(1 << m for m in COST_BY_LINK)


def repair(data: list[str]) -> list[int]:
    """Barcha '.' katakchalarni bitta halqa hosil qiladigan qilib to'ldiradi.

    Qoidalar: (1) qo'shni ikki katak bir-biriga bir xil ulanadi; (2) ikki uchi yonma-yon
    turgan yo'lni ulab bo'lmaydi, chunki bu halqani barcha kataklar kirmay yopadi.
    Qatorlar/ustunlar atrofida to'siq qatlami bor, shuning uchun chekka alohida tekshirilmaydi.
    """
    rows = [row for row in data if row]
    height, width = len(rows), len(rows[0])
    stride = width + 2
    off = (-stride, stride, -1, 1)  # yuqori, past, chap, o'ng; qarama-qarshisi = d ^ 1
    dom = [1] * ((height + 2) * stride)  # 1 = faqat "hech qayoqqa ulanmaydi" (to'siq)
    cells = []
    for r, row in enumerate(rows):
        for c, ch in enumerate(row):
            i = (r + 1) * stride + c + 1
            if ch != "#":
                dom[i] = EVERY_SHAPE if ch == "." else 1 << LINKS[ch]
                cells.append(i)

    def forced(i: int, d: int) -> bool:
        return dom[i] & WITHOUT[d] == 0

    def agree(queue: deque) -> None:
        """Qo'shnilar bilan kelishmaydigan holatlarni olib tashlaydi (to'xtaguncha)."""
        queued = set(queue)
        while queue:
            i = queue.popleft()
            queued.discard(i)
            new = dom[i]
            for d in range(4):
                near = dom[i + off[d]]
                ok = 0
                if near & WITH[d ^ 1]:
                    ok |= WITH[d]
                if near & WITHOUT[d ^ 1]:
                    ok |= WITHOUT[d]
                new &= ok
            if new == 0:
                raise ValueError("ziddiyat: halqa yo'q")
            if new != dom[i]:
                dom[i] = new
                for d in range(4):
                    j = i + off[d]
                    if dom[j] != 1 and j not in queued:
                        queued.add(j)
                        queue.append(j)

    queue = deque(cells)
    while True:
        agree(queue)
        # aniq ulanishlardan yo'llar (komponentalar) yig'iladi
        parent = list(range(len(dom)))
        size = [1] * len(dom)

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for i in cells:
            for d in (1, 3):  # past va o'ng: har bir ulanish bir marta
                if forced(i, d):
                    a, b = find(i), find(i + off[d])
                    if a != b:
                        parent[a] = b
                        size[b] += size[a]
                    elif size[a] != len(cells):
                        raise ValueError("ziddiyat: barcha katakni qamramagan halqa")
        ends: dict[int, list[int]] = {}
        for i in cells:
            if sum(forced(i, d) for d in range(4)) == 1:
                ends.setdefault(find(i), []).append(i)
        queue = deque()
        for comp, (first, *rest) in ends.items():
            if len(rest) == 1 and size[comp] < len(cells):
                for d in range(4):
                    if first + off[d] == rest[0]:
                        if not forced(first, d) and dom[first] & WITH[d]:
                            dom[first] &= WITHOUT[d]  # uchlarni ulamaymiz
                            queue.extend(first + o for o in off)  # qo'shnilar yangi ma'lumot oladi
        queue = deque(i for i in queue if dom[i] != 1)
        if not queue:
            break

    if any(dom[i] & (dom[i] - 1) for i in cells):
        raise ValueError("yechim bir qiymatli emas")
    return [dom[i].bit_length() - 1 for i in cells], cells, stride


def solution2(data: list[str]) -> int:
    links, cells, stride = repair(data)
    # holat koeffitsiyenti: 1 + qator + 1000 * ustun (to'siq qatlami tufayli 1 ga siljigan)
    return sum(
        COST_BY_LINK[link] * (1 + (i // stride - 1) + 1000 * (i % stride - 1))
        for link, i in zip(links, cells)
    )


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
