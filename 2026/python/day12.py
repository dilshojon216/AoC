"""AoC 2026 - Day 12: Unfathomable Workshop — rekursiv xonalar, eshiklar orasidagi masofalar"""
import heapq

START = "T"
EXPANSIONS = 8
INF = 10**18
UP, DOWN, LEFT, RIGHT = 0, 1, 2, 3
# eshikdan qo'shni xonaning qarama-qarshi eshigiga: (dr, dc, qarshi eshik)
STEP = {UP: (-1, 0, DOWN), DOWN: (1, 0, UP), LEFT: (0, -1, RIGHT), RIGHT: (0, 1, LEFT)}


def parse(data: list[str]) -> dict[str, tuple[list[str], list[str]]]:
    """Xona nomi -> (nomlar jadvali, devor/bo'sh jadvali)"""
    rooms = {}
    i = 0
    while i < len(data):
        line = data[i].strip()
        if not line.startswith("Room"):
            i += 1
            continue
        name = line.split('"')[1]
        i += 2
        names = []
        while i < len(data) and data[i].strip():
            names.append(data[i].strip())
            i += 1
        i += 1
        plan = []
        while i < len(data) and data[i].strip():
            plan.append(data[i].strip())
            i += 1
        rooms[name] = (names, plan)
    return rooms


def door_cells(plan: list[str]) -> list[tuple[int, int]]:
    """Har bir devordagi yagona ochiq katak: yuqori, pastki, chap, o'ng"""
    n = len(plan)
    top = plan[0].index(".")
    bottom = plan[-1].index(".")
    left = next(r for r in range(n) if plan[r][0] == ".")
    right = next(r for r in range(n) if plan[r][-1] == ".")
    return [(0, top), (n - 1, bottom), (left, 0), (right, n - 1)]


def leaf_matrix(plan: list[str]) -> list[list[int]]:
    """Oddiy (mundane) xonada 4 ta eshik orasidagi eng qisqa yo'l (BFS)"""
    n = len(plan)
    doors = door_cells(plan)
    matrix = [[INF] * 4 for _ in range(4)]
    for a, start in enumerate(doors):
        dist = {start: 0}
        queue = [start]
        for r, c in queue:
            for dr, dc in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                nr, nc = r + dr, c + dc
                if 0 <= nr < n and 0 <= nc < n and plan[nr][nc] == "." and (nr, nc) not in dist:
                    dist[(nr, nc)] = dist[(r, c)] + 1
                    queue.append((nr, nc))
        for b, cell in enumerate(doors):
            matrix[a][b] = dist.get(cell, INF)
    return matrix


def compose(names: list[str], matrices: dict[str, list[list[int]]]) -> list[list[int]]:
    """Xona jadvalidagi har bir nom o'rniga uning matritsasi qo'yiladi:
    tugunlar (katak, eshik); katak ichida matritsa, qo'shni kataklar orasida 1 qadam.
    Natija: yangi xonaning markaziy 4 eshigi orasidagi masofalar"""
    n = len(names)
    mid = n // 2

    def edges(node):
        cell, door = divmod(node, 4)
        i, j = divmod(cell, n)
        matrix = matrices[names[i][j]]
        for other in range(4):
            if other != door and matrix[door][other] < INF:
                yield cell * 4 + other, matrix[door][other]
        dr, dc, opposite = STEP[door]
        if 0 <= i + dr < n and 0 <= j + dc < n:
            yield ((i + dr) * n + j + dc) * 4 + opposite, 1

    ports = [(0, mid, UP), (n - 1, mid, DOWN), (mid, 0, LEFT), (mid, n - 1, RIGHT)]
    ports = [(i * n + j) * 4 + door for i, j, door in ports]
    result = []
    for source in ports:
        dist = {source: 0}
        heap = [(0, source)]
        while heap:
            d, node = heapq.heappop(heap)
            if d > dist[node]:
                continue
            for nxt, w in edges(node):
                if d + w < dist.get(nxt, INF):
                    dist[nxt] = d + w
                    heapq.heappush(heap, (d + w, nxt))
        result.append([dist.get(p, INF) for p in ports])
    return result


def solution1(data: list[str]) -> int:
    rooms = parse(data)
    matrices = {name: leaf_matrix(plan) for name, (_, plan) in rooms.items()}
    for _ in range(EXPANSIONS + 1):
        matrices = {name: compose(names, matrices) for name, (names, _) in rooms.items()}
    return matrices[START][LEFT][RIGHT]


def solution2(data: list[str]) -> int:
    result = 0
    # 12-kunda 2-qism yo'q (yakuniy kun)
    return result


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
