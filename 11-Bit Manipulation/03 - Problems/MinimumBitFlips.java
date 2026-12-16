public class MinimumBitFlips {
    public static void main(String[] args) {
        int start = 10, goal = 7;
        System.out.println(bitFlip(start, goal));
    }
    public static int bitFlip(int start, int goal){
        int ans = start ^ goal;
        int count = 0;
        for(int i = 0; i <= 31; i++){
            if((ans & (1 << i)) != 0) count++;
        }
        return count;
    }
}
