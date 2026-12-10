class Node {
    int data;
    Node next;
    Node prev;
    Node(int data, Node next, Node prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }
    Node(int data, Node next){
        this.data = data;
        this.next = next;
        this.prev = null;
    }
    Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
public class Deletion {
    public static void main(String[] args) {
        int arr[] = {2,1,4,6,7};
        Node head = convertArr2DLL(arr);
        head = deleteHead(head);
        head = deleteTail(head);
        print(head);
    }

    //Delete At Head--
    public static Node deleteHead(Node head){
        if(head == null) return null;
        if(head.next == null) return null;
        Node temp = head;
        head = head.next;
        head.prev = null;
        temp.next = null;
        return head;
    }

    //Delete At Tail--
    public static Node deleteTail(Node head){
        if(head == null) return null;
        if(head.next == null) return null;
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
            Node tail = temp.prev;
            temp.prev = null;
            tail.next = null;
            return head;
    }

    //Delete At Kth Element--
    public static Node deleteAtKthElement(Node head, int k){
        if(head == null) return null;
        Node temp = head;
        int counter = 0;
        while(temp != null){
            counter++;
            if(counter == k) break;
            else temp = temp.next;
        }
        Node back = temp.prev;
        Node front = temp.next;
        if(back == null && front == null) return null;
        
        else if(back == null){
            head = head.next;
            head.prev = null;
        }
        else if(front == null){
            head = back;
            back.prev = null;
            temp.next = null;
            
        }
        else{
            back.next = front;
            front.prev = back;
            temp.next = null;
            temp.prev = null;

        }
        return head;
    } 


    //Delete the Node--
    public static void deleteNode(Node temp){
        Node back = temp.prev;
        Node front = temp.next;
        if(front == null){
            back.next = null;
            temp.prev = null; 
        }
        
        back.next = front;
        front.prev = back;

        temp.prev = null;
        temp.next = null;
    }
    public static Node convertArr2DLL(int arr[]){
        Node head = new Node(arr[0]);
        Node prev = head;
        for(int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i], null, prev);
            prev.next = temp;
            prev = temp;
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
