public class SingleNumberTwo {
    public static void main(String[] args) {
        int nums[] = {2,2,2,1,1,1,4};
        System.out.println(single(nums));
    }
public  static int single(int nums[]){
    int ones = 0;
        int twoes  = 0;
        for(int i = 0; i < nums.length; i++){
            ones = (ones ^ nums[i]) & ~(twoes);
            twoes = (twoes ^ nums[i]) & ~(ones);
        }
        return ones;
    }
}
