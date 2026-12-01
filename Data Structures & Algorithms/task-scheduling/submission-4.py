class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        heap = []
        temp = defaultdict(int)

        for t in tasks:
            temp[t] += 1
        

        time = 0 
        q = deque()
        for v in temp.values():
            heapq.heappush(heap, -v)
        while q or heap: 
            time += 1
            if heap:
                cnt = 1 + heapq.heappop(heap)
                if cnt:
                    q.append([cnt, n+time])
            if q and q[0][1] == time:
                cnt, idle_time = q.popleft()
                heapq.heappush(heap, cnt)
        return time

