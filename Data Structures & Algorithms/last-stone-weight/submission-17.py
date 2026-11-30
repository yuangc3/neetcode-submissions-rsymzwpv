class Solution:
    def lastStoneWeight(self, stones: List[int]) -> int:
        heap = []
        for s in stones:
            heapq.heappush(heap, -s)
        while len(heap) >1:
            x, y = heapq.heappop(heap),heapq.heappop(heap)
            if x == y:
                continue
            else:
                new = abs(y - x)
                heapq.heappush(heap, -new)

        if len(heap) == 1:
            res = heapq.heappop(heap)
            return -res
        return 0 
        
        


