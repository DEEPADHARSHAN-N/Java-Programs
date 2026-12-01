import java.util.Scanner;
class powerseries {
            
            powerseries(){

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the x: ");
            int x = sc.nextInt();

            System.out.print("Enter th3e n: ");
            int n = sc.nextInt();

            int power = 1;

            for(int i = 1; i <= n ; i++){

                power = power * x;

                System.out.println(power + "");
            }
        }
        public static void main(String[]args){

            powerseries obj = new powerseries();
    }
}