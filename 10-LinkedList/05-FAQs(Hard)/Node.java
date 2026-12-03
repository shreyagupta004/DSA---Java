public class Node {
    int data;
    Node next;
    Node child;
    Node random;
    Node(int data, Node next, Node child, Node random){
        this.data = data;
        this.next = next;
        this.child = child;
        this.random = random;
    }
    Node(int data, Node next,Node child){
        this.data = data;
        this.next = next;
        this.child = child;
        this.random = null;
    }
    Node(int data, Node next){
        this.data = data;
        this.next = next;
        this.child = null;
        this.random = null;
    }
    Node(int data){
        this.data = data;
        this.next = null;
        this.child = null;
        this.random = null;
    }
}
