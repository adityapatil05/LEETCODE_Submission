class MyLinkedList {
    public static class Node{
        int val;
        Node next;
        public Node(int val){
            this.val=val;
            next=null;
        }

    }
        Node head;
        Node tail;
        int count=0;

    public MyLinkedList() {
        
    }
    
    public int get(int index) {

        if(index < 0 || index >= count)
            return -1;
        
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.val;
        
    }
    
    public void addAtHead(int val) {
        Node temp =head;
        Node newNode = new Node(val);
        count++;
        if(head==null){
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    
    public void addAtTail(int val) {
        Node newNode=new Node(val  );
        count++;
        if(head==null){
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next !=null){
            temp=temp.next;
        }
        temp.next=newNode;

    }
    
    public void addAtIndex(int index, int val) {
        if(index==0){
            addAtHead(val);
            return;
        }
        if(index< 0|| index>count){
            return;
        }
        if(index==count){
            addAtTail(val);
            return;
        }
        Node temp =head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        Node newNode=new Node(val);
        newNode.next=temp.next;
        temp.next=newNode;
        count++;

    }
    
    public void deleteAtIndex(int index) {
        Node temp=head;
        if(index==0){
            head=temp.next;
            count--;
            return;
        }

        if(index<0 || index >= count){
            return;
        }
        if(index==count){
            head=head.next;
            count--;
            return;
        }
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
            count--;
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
