class Solution {
    public String removeDuplicates(String s, int k) {
        Deque<String> st = new ArrayDeque<>();

        for(char ch : s.toCharArray()){
            if(!st.isEmpty() && st.peekLast().charAt(0) == ch){
                st.addLast(st.removeLast() + ch);
            }
            else{
                st.addLast(ch+"");
            }

            if(st.peekLast().length() == k){
                st.removeLast();
            }
        }

        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.removeFirst());
        }

        return ans.toString();
    }
}