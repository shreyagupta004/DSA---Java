public class XORofGivenNum {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(xor(n));
        int l = 4, r = 7;
        System.out.println(xorOfnum(l, r));
    }
    public static int xor(int n){
        if(n % 4 == 1) return 1;
        else if(n % 4 == 2) return n+1;
        else if(n % 4 == 4) return 0;
        else return n;
    }
    public static int xorOfnum(int l, int r){
        return xor(l - 1) ^ xor(r);
    }
}
