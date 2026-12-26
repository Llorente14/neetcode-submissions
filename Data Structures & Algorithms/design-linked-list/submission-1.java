class MyLinkedList {
    private ListNode dummy;
    private int size;

        private class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public MyLinkedList() {
        dummy = new ListNode(0);
        size = 0;
    }
    
    public int get(int index) {
        if (index < 0 || index >= size) return -1;

        ListNode curr = dummy.next;
        for(int i = 0; i< index;i++){
            curr = curr.next;
        }
        return curr.val;
    }
    
    public void addAtHead(int val) {
        ListNode curr = dummy;
        ListNode node = new ListNode(val);
        node.next = dummy.next;
        dummy.next = node;
        size++;
    }
    
    public void addAtTail(int val) {
        ListNode curr = dummy;
        ListNode node = new ListNode(val);
        while(curr.next != null){
            
            curr = curr.next;
        }
        node.next = curr.next;   
        curr.next = node; 
        size++;
    }
    
    public void addAtIndex(int index, int val) {
    if (index > size) return;

    ListNode curr = dummy;
    for (int i = 0; i < index; i++) {
        curr = curr.next;
    }

    ListNode node = new ListNode(val);
    node.next = curr.next;   
    curr.next = node;   
    size++;              
}
    
    public void deleteAtIndex(int index) {
          if (index >= size) return;

    ListNode curr = dummy;
    for (int i = 0; i < index; i++) {
        curr = curr.next;
    }
    curr.next = curr.next.next;
       
    size--;  
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */