public class DeleteAllOccuranceOfAKeyInLL {
    public static void main(String[] args) {
        int arr[] = {1,10,2,4,7,10,17,10,3,12,10};
        Node head = convertArr2LL(arr);
        head = deleteAllKey(head, 10);
        print(head);
    }

    public static Node deleteAllKey(Node head, int key){
        Node temp = head;
        while(temp != null){
            if(temp.data == key){
                if(temp == head) head = temp.next;
                Node nextNode = temp.next;
                Node prevNode = temp.prev;
                if(nextNode != null) nextNode.prev = prevNode;
                if((prevNode != null)) prevNode.next = nextNode;
                temp = nextNode;
            }
            else{
                temp = temp.next;
            }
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
