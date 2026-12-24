import java.util.*;
public class AssignCokies {
    public static void main(String[] args) {
        
        int greed[] = {1,5,3,3,4}, s[] = {4,2,1,2,1,3};
        System.out.println(asssignCokies(greed, s));
    }
    public static int asssignCokies(int[] greed, int[] s){
        
        int n = greed.length, m = s.length;
        Arrays.sort(greed);
        Arrays.sort(s);
        int l = 0, r = 0;
        while(l < m && r < n){
            if(greed[r] <= s[l]) r++;
            l++;
        }
        return r;
    }
}
