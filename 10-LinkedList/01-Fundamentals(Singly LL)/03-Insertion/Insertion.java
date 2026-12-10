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

public class Insertion {
    public static void main(String[] args) {
        int arr[] = {1,4,6,2,8};
        Node head = convertArr2LL(arr);
        head = insertAtHead(head, 100);
        print(head);
    }
    //Inserrt At Head--
    public static Node insertAtHead(Node head, int val){
        Node temp = new Node(val, head);
        return temp;
    }
    
    //Insert At Any Position--
    public static Node insertAtAnyPosition(Node head, int val, int pos){
        if(head == null) {
            if(pos == 1) return new Node(val);
            else return head;
        }
        if(pos == 1){
            return new Node(val);
        }
        int counter = 0;
        Node temp = head;
        while(temp != null){
            counter++;
            if(counter == pos - 1){
                Node newNode = new Node(val);
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }

        return head;
    }

    //Insert At Tail--
    public static Node inserAtTail(Node head, int val){
        if(head == null) new Node(val);
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node newNode = new Node(val);
        temp.next = newNode;
        return head;
    }

    //insertion before value X--
    public static Node insertElementBeforeValueX(Node head, int val, int x){
        if(head == null) return null;
        if(head.data == x){
            return new Node(val, head);
        }
        Node temp = head;
        while(temp.next != null){
            if(temp.next.data == x){
                Node newnode = new Node(val);
                newnode.next = temp.next;
                temp.next = newnode;
                break;
            }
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
