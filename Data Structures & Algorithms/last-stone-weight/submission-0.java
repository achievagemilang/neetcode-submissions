class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());

        for(int n: stones){
            heap.add(n);
        }

        while(heap.size() > 1){
            int x = heap.poll();
            int y = heap.poll();

            if(x == y) {
                continue;
            } else if(x < y){
                y = y - x;
                heap.offer(y);
            } else {
                x = x - y;
                heap.offer(x);
            }
        }

        if (heap.size() == 1){
            return heap.peek();
        }
        return 0;
    }
}
