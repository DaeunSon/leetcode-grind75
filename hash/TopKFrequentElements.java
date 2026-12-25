import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //[1,1,1,1,2,2,2,2,3,3]
        Arrays.sort(nums);

        Map<Integer, Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> map.get(b)-map.get(a));

        for(int i=0;i<nums.length;i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        for(int key : map.keySet()) {
            pq.offer(key);
        }

        int[] answer = new int[k]; 
        for(int i=0;i<k;i++){
            answer[i] = pq.poll();
        }

        return answer;
    }
}
