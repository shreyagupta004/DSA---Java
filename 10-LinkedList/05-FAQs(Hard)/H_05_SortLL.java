public class H_05_SortLL {
    public static void main(String[] args) {

        int arr1[] = {2,5,1,9};
        int arr2[] = {4,3,0,7};
        Node head1 = converArr2LL(arr1);
        Node head2 = converArr2LL(arr2);
        Node head = merge2LL(head1, head2);
        Node res = sortLL(head);
        print(res);
    }
    public static Node sortLL(Node head){
        if(head == null || head.next == null) return head;
        Node middle = findMiddle(head);
        Node left = head, right = middle.next;
        middle.next = null;
        left = sortLL(left);
        right = sortLL(right);
        return merge2LL(left, right);
        
    }
    public static Node merge2LL(Node list1, Node list2){
        Node t1 = list1, t2 = list2;
        Node dummyNode = new Node(-1);
        Node temp = dummyNode;
        while(t1 != null && t2 != null){
            if(t1.data < t2.data){
                temp.next = t1; 
                temp = t1;
                t1 = t1.next;
            }else{
                temp.next = t2;
                temp = t2;
                t2 = t2.next;
            }
        }
        if(t1 != null) temp.next = t1;
        else temp.next = t2;
        return dummyNode.next;
    }
    public static Node findMiddle(Node head){
        if(head == null || head.next == null) return head;
        Node fast = head.next, slow = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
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
