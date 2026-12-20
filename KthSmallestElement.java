// priority queue in reverse order , poll once it reaches more than k , so in the end we can just peek the element
// O(k logk) time complexity for sorting the elements for all elements
// O(k) max elements is k inside pq

class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> { return  b-a; });
        int result = 0;
        for(int i = 0 ; i <matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                pq.add(matrix[i][j]);
                if(pq.size() > k){
                     pq.poll();
                }
                

            }
        }
        return pq.peek();
        
    }
}
