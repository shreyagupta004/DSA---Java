public class RemoveDuplicatesFromSortedLL {
    public static void main(String[] args) {
        int arr[] = {1,1,1,2,2,3,4,4,5};
        Node head = convertArr2LL(arr);
        head = removeDuplicates(head);
        print(head);
    }
    public static Node removeDuplicates(Node head){
        Node temp = head;
            while(temp != null && temp.next != null){
                Node nextNode = temp.next;
                while(nextNode != null && temp.data == nextNode.data){
                    nextNode = nextNode.next;
                }
                temp.next = nextNode;
                if(nextNode != null) nextNode.prev  = temp;
                temp = temp.next;
            }
        return head;
    }
    public static Node convertArr2LL(int arr[]){
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i]);
            temp.prev = mover;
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
