public class Hollow{
    public static void main(String args[]){
        int n = 4;
        int m = 5;

        for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= 5; j++){

                if(i == n || j == m || i == 1 || j == 1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}