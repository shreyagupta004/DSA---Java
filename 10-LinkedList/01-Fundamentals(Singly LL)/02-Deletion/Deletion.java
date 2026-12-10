class Node {
    int data;
    Node next;

    Node(int data, Node next){
        this.data = data;
        this.next = next;
    }
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class Deletion{
    public static void main(String[] args) {
        int arr[] = {2,5,1,7};
        Node head = convertArr2LL(arr);
        head = deleteHead(head);
        print(head);

    }
    //Delete At Head--
    public static Node deleteHead(Node head){
        if(head == null) return null;
        head = head.next;
        return head;
    }

    //Delete At Tail--
    public static Node deleteTail(Node head){
        if(head == null) return null;
        if(head.next == null) return null;
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

    //Delete At Any Position--
    public static Node deleteKthElement(Node head, int k){

        if(head == null) return null;
        if(k == 1){
            head = head.next;
            return head;
        }
        int counter = 0;
        Node temp = head;
        Node prev = null;
        while(temp != null){
            counter++;
            if(counter == k){
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
    //Delete Element With Value X--
    public static Node deleteElementWithValueX(Node head, int val){
        if(head == null) return null;
        if(head.data == val) {
            head = head.next;
           return head;
        }
        Node temp = head;
        Node prev = null;
        while(temp != null){
            if(temp.data == val){
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
    public static Node convertArr2LL(int arr[]){
        if (arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }
    public static void print(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
