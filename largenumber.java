import java.util.Scanner;
public class largenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number :");
        int a = sc.nextInt();

        System.out.println("enter number: ");
        int b = sc.nextInt();

        if(a > b) {
            System.out.println("the larger number is :" +a);
        } else {
            System.out.println("the larger number is :" +b);
        }
     sc.close();

    }

    
}
