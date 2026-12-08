public class H_06_CopyLLWithRandomPointer {
    public static void main(String[] args) {
        Node head = converArr2LL(new int[]{7, 13, 11, 10, 1});

        // Random pointers
        head.next.random = head;                   
        head.next.next.random = head.next.next.next.next; 
        head.next.next.next.random = head.next.next;      
        head.next.next.next.next.random = head;     

    Node copied = copyLL(head);
    print(copied);
    }
    public static Node copyLL(Node head){
        Node temp = head;
        while(temp != null){
            Node copyNode = new Node(temp.data);
            copyNode.next = temp.next;
            temp.next = copyNode;
            temp = temp.next.next;
        }
        temp = head;
        while(temp != null){
            Node copyNode = temp.next;
            if(temp.random != null) copyNode.random = temp.random.next;
            temp = temp.next.next;
        }
        Node dummyNode = new Node(-1);
        Node res = dummyNode;
        temp = head;
        while(temp != null){
            res.next = temp.next;
            temp.next = temp.next.next;
            res = res.next;
            temp = temp.next;
        }
        return dummyNode.next;
    }
    public static Node converArr2LL(int arr[]){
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
