import java.util.*;
public class FindPairs {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,9};
        Node head = convertArr2LL(arr);
        int sum = 5;
        List<List<Integer>> pairs = findPairs(head, sum);
        System.out.println(pairs);
    }
    public static List<List<Integer>> findPairs(Node head, int sum){
        List<List<Integer>> list = new ArrayList<>();
        Node left = head;
        Node right = findTail(head);
        while(left != null && right != null
                && left != right && left.prev != right){
            if(left.data + right.data == sum){
                list.add(Arrays.asList(left.data , right.data));
                left = left.next;
                right = right.prev;
            }
            else if(left.data + right.data < sum){
                left = left.next;
            }
            else right = right.prev;
        }
        return list;

    }
    public static Node findTail(Node head){
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        return temp;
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
