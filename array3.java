import java.util.Scanner;

public class array3 {
    
    public static void main(String[]args){

        int a[] = new int[5];

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Numbers: ");

        for(int i = 0 ; i < a.length ; i++){
            
            a[i] = sc.nextInt();
        }

        int max = a[0];
        int second = Integer.MIN_VALUE;

        System.out.print("2nd Largest No Is: ");

        for(int i = 1 ; i < a.length ; i++){

            if(a[i]>max){

                second = max;
                max = a[i];

            }
            else if(a[i] > second && a[i] != max){

                second = a[i];

            }
        }

        System.out.println(second);
    }
}