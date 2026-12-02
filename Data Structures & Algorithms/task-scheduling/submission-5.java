class Solution {
    public int leastInterval(char[] tasks, int n) {
        int time = 0;
        Map<Character, Integer> temp = new HashMap<>();
        for (char t : tasks){
            temp.put(t, temp.getOrDefault(t, 0)+1);
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int t:temp.values()){
            heap.offer(-t);
        }
        Deque<int[]> q = new ArrayDeque<>();

        while (!q.isEmpty() || !heap.isEmpty()) {
            time += 1;
            if (heap.size() != 0) {
                int cnt = 1+heap.poll();
                if (cnt != 0) {
                    q.offer(new int[]{cnt, time + n});
                }
            }
            if (!q.isEmpty()&&q.peek()[1] == time){
                int[] task = q.poll();
                int cnt = task[0];
                heap.offer(cnt);
                        }
        }
        return time;
    }
}
