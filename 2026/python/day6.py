"""AoC 2026 - Day 6: Obscured Airfield"""

from collections import defaultdict, deque
from pathlib import Path


def parse(data: list[str]) -> dict[int, set[int]]:
    """Ulanishlar ikki tomonlama: `a-b,c` -> a<->b va a<->c."""
    graph: dict[int, set[int]] = defaultdict(set)
    for line in data:
        if not line.strip():
            continue
        light, others = line.strip().split("-")
        for other in others.split(","):
            graph[int(light)].add(int(other))
            graph[int(other)].add(int(light))
    return graph


def distances(graph: dict[int, set[int]], start: int) -> dict[int, int]:
    dist = {start: 0}
    queue = deque([start])
    while queue:
        light = queue.popleft()
        for neighbour in graph[light]:
            if neighbour not in dist:
                dist[neighbour] = dist[light] + 1
                queue.append(neighbour)
    return dist


def solution1(data: list[str]) -> int:
    graph = parse(data)
    side = round(len(graph) ** 0.5)
    corners = [light for light, links in graph.items() if len(links) == 2]
    from_corner = [distances(graph, corner) for corner in corners]
    # Markaz to'rt burchakdan ham bir xil (side - 1) qadam narida turadi.
    middle = [
        light for light in graph if all(d[light] == side - 1 for d in from_corner)
    ]
    assert len(middle) == 1
    return middle[0]


Point = tuple[int, int]

# 2-qism ma'lumoti shart matnidan olinadi, shuning uchun git'ga kirmaydi.
# Format: uch qator "chiroq x y", oxirgi qator qidirilayotgan chiroq raqami.
ANCHORS_FILE = Path(__file__).resolve().parent.parent / "java" / "src" / "inputs" / "input6_anchors.txt"


def load_anchors(path: Path = ANCHORS_FILE) -> tuple[list[tuple[int, Point]], int]:
    *rows, target = path.read_text().strip().splitlines()
    anchors = []
    for row in rows:
        light, x, y = map(int, row.split())
        anchors.append((light, (x, y)))
    return anchors, int(target)


def embed(graph: dict[int, set[int]]) -> dict[int, Point]:
    """Setkani ixtiyoriy yo'nalishda koordinatalarga joylaydi.

    A burchakdan va unga yonma-yon B burchakdan masofa: dA = x + y,
    dB = (side - 1 - x) + y  =>  x, y ni topish mumkin.
    """
    side = round(len(graph) ** 0.5)
    corners = [light for light, links in graph.items() if len(links) == 2]
    dist_a = distances(graph, corners[0])
    corner_b = next(c for c in corners if dist_a[c] == side - 1)
    dist_b = distances(graph, corner_b)
    return {
        light: ((dist_a[light] - dist_b[light] + side - 1) // 2,
                (dist_a[light] + dist_b[light] - (side - 1)) // 2)
        for light in graph
    }


def orient(data: list[str], anchors: list[tuple[int, Point]], light: int) -> Point:
    """Uchta chiroq berilgan joyga tushadigan qilib setkani burib/aylantiradi."""
    pos = embed(parse(data))
    (id0, t0), (id1, t1), (id2, t2) = anchors
    p0 = pos[id0]
    d1 = (pos[id1][0] - p0[0], pos[id1][1] - p0[1])
    d2 = (pos[id2][0] - p0[0], pos[id2][1] - p0[1])
    e1 = (t1[0] - t0[0], t1[1] - t0[1])
    e2 = (t2[0] - t0[0], t2[1] - t0[1])
    det = d1[0] * d2[1] - d1[1] * d2[0]
    adj = ((d2[1], -d2[0]), (-d1[1], d1[0]))  # det * (D teskarisi)
    rx, ry = pos[light][0] - p0[0], pos[light][1] - p0[1]
    out = []
    for i, base in enumerate(t0):
        row = (e1[i], e2[i])
        m = [sum(row[k] * adj[k][j] for k in range(2)) for j in range(2)]
        total, rest = divmod(m[0] * rx + m[1] * ry, det)
        assert rest == 0, "aylantirish butun koordinata bermadi"
        out.append(base + total)
    return out[0], out[1]


def solution2(data: list[str]) -> str:
    anchors, target = load_anchors()
    x, y = orient(data, anchors, target)
    return f"{x},{y}"


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
