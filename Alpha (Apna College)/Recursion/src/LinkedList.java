class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class LinkedList{
    Node head;
    public void reverseIterative(){
        Node prev=null;
        Node current=head;
        Node next;
        while (current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
    }
}