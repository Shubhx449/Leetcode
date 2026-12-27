
import java.util.*;

class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;

        Deque<Integer> max = new ArrayDeque<>();
        Deque<Integer> min = new ArrayDeque<>();

        int left = 0, maxLen = 1;
        for(int right = 0; right<n; right++){
            while(!max.isEmpty() && nums[max.peekLast()] <= nums[right]){
                max.removeLast();
            }
            max.addLast(right);

            while(!min.isEmpty() && nums[min.peekLast()] >= nums[right]){
                min.removeLast();
            }
            min.addLast(right);

            while(limit < nums[max.peekFirst()]-nums[min.peekFirst()]){
                if(max.peekFirst() > min.peekFirst()){
                    left = 1+min.removeFirst();
                }
                else{
                    left = 1+max.removeFirst();
                }
            }

            maxLen = Math.max(maxLen, right-left+1);
        }
        
        return maxLen;
    }
}