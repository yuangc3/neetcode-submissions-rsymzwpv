class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int n:stones){
            heap.offer(-n);
        }
        while (heap.size() > 1) {
            int x = heap.poll();
            int y = heap.poll();
            if (x == y) {
                continue;
            } else {
                int diff = Math.abs(y - x);
                heap.offer(-diff);
            }
        }
        if (heap.size() == 1) {
            return -heap.peek();
        }
        return 0;
    }
}
