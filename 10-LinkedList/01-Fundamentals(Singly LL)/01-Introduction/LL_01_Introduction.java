
public class LL_01_Introduction {
    public static void main(String[] args) {
        
        int arr[] = {1,5,2,6,7};
        Node n = new Node(arr[4 ],null);
        System.out.println(n.data);

        Node node = new Node(arr[1]);
        System.out.println(node.data);
       
         Node head = traversal(arr);
         Node temp = head;
         while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
         }
         System.out.println();

         System.out.println(search(head, 5));

         System.out.println(length(head));
    }

    //Traversal--
    public static Node traversal(int arr[]){
        
        Node head = new Node(arr[0]) ;
        Node mover = head;
        for(int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }
    //Search--
    public static boolean search(Node head, int key){
       Node temp = head;
       while(temp != null){
        if(temp.data == key) return true;
            temp = temp.next;
       }
       return false;
    }

    //Count Length--
    public static int length(Node head ){
        int count = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            count++;
        }
        return count;
    }
}
