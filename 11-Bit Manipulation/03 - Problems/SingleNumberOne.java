public class SingleNumberOne {
    public static void main(String[] args) {
        int nums[] = {1,1,2,2,3,4,4};
        System.out.println(sibleNum(nums));
    }
    public static int sibleNum(int nums[]){
        int xor = 0;
        for(int i = 0; i < nums.length; i++){
            xor = xor ^ nums[i];
        }
        return xor;
    }
}
