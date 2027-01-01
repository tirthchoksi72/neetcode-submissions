class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int n : stones){
            maxHeap.offer(n);
        }
        
        while(maxHeap.size()>1){
            int x = maxHeap.poll();
            int y = maxHeap.poll();
            if (x-y != 0){
                maxHeap.offer(x-y);
            }
        }
        return (maxHeap.peek()== null) ? 0 : maxHeap.peek();
    }
}
