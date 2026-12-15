public class DivideTwoIntValuesWithoutUsingDivisor {
    public static void main(String[] args) {
        int dividend = 24;
        int divisor = 5;
        System.out.println(divide(dividend, divisor));
    }
    public static int divide(int dividend , int divisor){
        if (divisor == 0) return Integer.MAX_VALUE;
        if(dividend == divisor) return 1;

        boolean sign = true;

        if ((dividend < 0 && divisor >= 0) ||
            (dividend >= 0 && divisor < 0)) {
            sign = false;
        }

        long n = Math.abs((long)dividend) , d = Math.abs((long)divisor);
        long ans = 0;

        while(n >= d){
            int count = 0;
            while(n >= (d <<(count + 1))){
                count++;
            }
            ans += 1L << count;
            n = n - (d << count);
        }

        if(sign && ans > Integer.MAX_VALUE) return Integer.MAX_VALUE; 
        if(!sign &&  ans > Integer.MAX_VALUE) return Integer.MIN_VALUE; 
        
        if(sign == true) return (int)ans;
        return (int)-ans;
    }
}
