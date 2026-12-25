

public class LemonadeChange {
    public static void main(String[] args) {
        
        int bills[] = {5,5,5,10,20};
        System.out.println(lemonade(bills));
    }
    public static boolean lemonade(int arr[]){
        
        int five = 0, ten = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 5) five++;
            else if(arr[i] == 10){
                if(five != 0){
                    five--;
                    ten++;
                }
                else return false;
            }
            else{
                if(ten != 0 && five != 0){
                    ten--;
                    five--;
                }
                else if(five >= 3){
                    five = five - 3;
                }
                else return false;
            }
        }
        return true;
    }
}
