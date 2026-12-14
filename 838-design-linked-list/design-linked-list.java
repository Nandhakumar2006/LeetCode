class MyLinkedList {
    
    class Node{
        int data;
        Node next;
        Node(int data,Node next){
            this.data=data;
            this.next=next;
        }
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node head;
    public MyLinkedList() {
        head = null ;
    }
    
    public int get(int index) {
        if(index<0) return -1;
        if(head == null) return -1;
        Node temp = head ;
        int count = 0 ;
        while(temp!=null){
            
            if(count==index){
                return temp.data;
            }
            temp = temp.next;
            count++;
        }
        return -1;
    }
    
    public void addAtHead(int val) {
        Node newnode = new Node(val);
        newnode.next = head ;
        head = newnode;
    }
    
    public void addAtTail(int val) {
        Node newnode = new Node(val);
        if(head==null){
            head = newnode;
            return;
        }
        Node temp = head ;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    
    public void addAtIndex(int index, int val) {
        if(index<0) index = 0 ;
        if(index == 0){
            addAtHead(val);
            return;
        }
        
        Node temp = head ;
        int count = 0 ;
        while(temp!=null){
        
            if(count == index - 1){
                Node newnode = new Node(val);
                newnode.next = temp.next;
                temp.next = newnode;
                return;
            }
            count++;
            temp=temp.next;
        }
    }
    
    public void deleteAtIndex(int index) {
         if(index < 0 || head == null ) return;

        if(index == 0){
            head = head.next;
            return;
        }
        Node pre = null;
        Node temp = head ;
        int count = 0 ;
        while(temp!=null){
            if(count==index){
                pre.next = pre.next.next;
                return ;
            }
            count++;
            pre = temp ;
            temp = temp.next;
        }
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