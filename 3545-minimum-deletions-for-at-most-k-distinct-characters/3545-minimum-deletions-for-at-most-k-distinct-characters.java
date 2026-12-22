class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        PriorityQueue<Integer> q = new PriorityQueue<>();

        for(int ele : freq){
            if(ele != 0){
                q.add(ele);
            }
        }

        int remove = 0;
        while(q.size() > k){
            remove += q.remove();
        }
        
        return remove;
    }
}