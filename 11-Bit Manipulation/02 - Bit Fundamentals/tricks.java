public class tricks {
    public static void main(String[] args) {
        int a  = 5, b = 10;
        int arr[] = swap(a, b);
        for(int i = 0 ; i < arr.length; i++){
            System.out.print(arr[i] + ",");
        }
        System.out.println();

        int n = 13, i = 2;
        System.out.println(setOrNot(n, i));
        
        System.out.println(clearbit(n, i));

        System.out.println(checkpower(n));
    }

    //swap two numbers without using the third variable--
    public static int[] swap(int a, int b){
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        return new int[]{a, b};
    }

    //check if ith bit is set or not--
    public static boolean setOrNot(int n, int i){
        if((1 << i & n) != 0) return true;
        return false;
    }

    //Set the ith bit--
    public static int setbit(int n , int i){
         return ((1 << i) | n) ;
    }

    //clear the ith bit--
    public static int clearbit(int n, int i){
        return (n & (~ (1 << i)));
    }

    //toggle the ith bit--
    public static int toggle(int n, int i ){
        return 1 << i ^ n;
    }

    //remove the last Set bit (rightmost)--
    public static int removeLastBit(int n){
        return (n & (n - 1));
    }

    //check if no is power of 2 or not--
    public static boolean checkpower(int n){
        if((n & (n-1)) == 0) return true;
        return false;
    }

    //count no of set bits--
    public  static int countbit(int n){
        int count = 0;
        while(n > 1){
            if(n % 2 == 1) count++;
            n = n / 2;
        }
        if(n == 1) count++;
        return count;
    }
}
