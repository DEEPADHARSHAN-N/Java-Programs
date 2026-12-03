import java.util.Scanner;

class array{
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number:");

        int a[] = new int[10];

        for(int i = 0 ; i < 5 ; i++){

            a[i] = sc.nextInt();
        }
        for(int i = 0; i<a.length ; i++){

            System.out.println(a[i]);
        }
    }
}