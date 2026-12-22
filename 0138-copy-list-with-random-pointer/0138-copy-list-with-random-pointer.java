class Solution {
    public Node copyRandomList(Node head) {
        Node t = new Node(-1);
        Node temp2 = t;
        Node temp1 = head;
        while(temp1 != null){
            Node newNode = new Node(temp1.val);
            temp2.next = newNode;
            temp2 = newNode;
            temp1 = temp1.next;
        }
        t = t.next;
        Node temp = new Node(-2);
        temp1 = head;
        temp2 = t;
        while(temp1 != null){
            temp.next = temp1;
            temp1 = temp1.next;
            temp = temp.next;
            temp.next = temp2;
            temp2 = temp2.next;
            temp = temp.next;
        }
        temp1 = head;
        temp2 = t;
        while(temp1 != null){
            if(temp1.random == null)
                temp2.random = null;
            else
                temp2.random = temp1.random.next;
            temp1 = temp2.next;
            if(temp1 != null) temp2 = temp1.next;
        }
        temp1 = head;
        temp2 = t;
        while(temp1!=null ){
            temp1.next = temp2.next;
            temp1 = temp1.next;
            if(temp1==null) break;
            temp2.next = temp1.next;
            if(temp2.next == null) break;
            temp2 = temp2.next;
        }
        return t;
    }
}

















