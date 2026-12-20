//min heap
// O(nlogn) time complexity
// O(n) space complexity


public class Solution {
     public int minMeetingRooms(int[][] intervals) {    
         intervals.sort((a, b) -> a[0] - b[0]);
        
        PriorityQueue<int[][]> minHeap = new PriorityQueue<>((a,b) -> a-b);

        for(int[] interval: intervals){
            if(!minHeap.isEmpty()){
                if(minHeap.peek() <= interval[0]){
                    minHeap.poll();
                }
                
            }
            minHeap.add(interval[1]);
        }
        return minHeap.size();
    }


}
