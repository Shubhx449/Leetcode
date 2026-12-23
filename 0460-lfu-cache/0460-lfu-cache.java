class LFUCache {
    private static class Node{
        int key, val, freq;
        Node next, prev;

        Node(int key, int val){
            this.key = key;
            this.val = val;
            this.freq = 1;
        }
    }

    private static class DoublyLinkedList{
        Node head, tail;

        int size;

        DoublyLinkedList(){
            head = tail = null;
            size = 0;
        }

        void add(Node node){
            node.prev = null;
            node.next = head;

            if(head == null){
                head = tail = node;
            }
            else{
                head.prev = node;
                head = node;
            }

            size++;
        }

        void remove(Node node){
            if(head == tail){
                head = tail = null;
            }
            else if(node == head){
                head = head.next;
                head.prev = null;
            }
            else if(node == tail){
                tail = tail.prev;
                tail.next = null;
            }
            else{
                node.prev.next = node.next;
                node.next.prev = node.prev;
            }

            size--;
        }
        
        Node removeLast(){
            Node node = tail;

            if(head == tail){
                head = tail = null;
                return node;
            }
            tail = tail.prev;
            tail.next = null;

            size--;

            return node;
        }



    }

    Map<Integer, Node> map;
    Map<Integer, DoublyLinkedList> freq;

    int capacity, minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = -1;

        this.map = new HashMap<>();
        this.freq = new HashMap<>();
    }

    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);

        if(minFreq == node.freq && freq.get(node.freq).size == 1){
            minFreq++;
        }

        freq.get(node.freq++).remove(node);
        freq.putIfAbsent(node.freq, new DoublyLinkedList());
        freq.get(node.freq).add(node);

        return node.val;
    }

    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);

            node.val = value;
            if(minFreq == node.freq && freq.get(node.freq).size == 1){
                minFreq++;
            }

            freq.get(node.freq++).remove(node);
            freq.putIfAbsent(node.freq, new DoublyLinkedList());
            freq.get(node.freq).add(node);

        }else{
            Node node = new Node(key, value);
            if(capacity > 0){
                capacity--;

                freq.putIfAbsent(1, new DoublyLinkedList());
                freq.get(1).add(node);
            }
            else{
                freq.putIfAbsent(1, new DoublyLinkedList());
                freq.get(1).add(node);

                map.remove(freq.get(minFreq).removeLast().key);
            }

            map.put(key, node);
            minFreq = 1;
        }
    }
}