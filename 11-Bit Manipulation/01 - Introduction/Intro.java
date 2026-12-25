public class Intro {
    public static void main(String[] args) {
        int n = 13;
        String ans = covert2Binary(n);
        
        System.out.println(ans);

        String s = "10011";
        int result = convert2decimal(s);
        System.out.println(result);
    }
    //convert decimal to binary--
    public static String covert2Binary(int n) {
        if (n == 0) return "0";

        StringBuilder res = new StringBuilder();

        while (n > 0) {
            res.append(n % 2);
            n /= 2;
        }
        return res.reverse().toString();
    }

    //convert binary to decimal--
    public static int convert2decimal(String n) {

        int num = 0;
        int p2 = 1;

        for (int i = n.length() - 1; i >= 0; i--) {
            if (n.charAt(i) == '1') {
                num += p2;
            }
            p2 *= 2;
        }

    return num;
    }
}
