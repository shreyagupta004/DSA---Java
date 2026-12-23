public class JumpGame {
    public static void main(String[] args) {
        int nums[] = {2,3,1,1,4};
        System.out.println(game(nums));
    }
    public static boolean game(int nums[]){
        
        int maxIdx = 0;
        for(int i = 0; i < nums.length; i++){
            if(i > maxIdx) return false;
            maxIdx = Math.max(maxIdx, i + nums[i]);
        }
        return true;
    }
}
