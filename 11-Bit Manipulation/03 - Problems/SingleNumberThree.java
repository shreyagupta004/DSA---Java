public class SingleNumberThree {
    public static void main(String[] args) {
        int nums[] = {1,1,2,2,3,3,4,14};
        int res[] = singleNumber3(nums);
        for(int i = 0; i < res.length; i++){
            System.out.println(res[i]);
        }
        
    }
    public  static int[] singleNumber3(int nums[]){
        long xor = 0;
        for(int  i = 0; i < nums.length; i++) xor = xor ^ nums[i];
        long rightMost = (xor & (xor - 1)) ^ xor; 
        long b1 = 0, b2 = 0;
        for(int  i = 0; i < nums.length; i++){
            if((nums[i] & rightMost) != 0) b1 = b1 ^ nums[i];
            else b2 = nums[i] ^ b2;
        }
        return new int[]{(int)b1,(int) b2};
    }
}
