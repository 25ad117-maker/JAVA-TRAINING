import java.util.Scanner;
public class checkingageandcitizen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter your age :");
        int age = sc.nextInt();

        if (age >= 18){
            System.out.println("you are eligible for citizenship");
            if (age >= 60) {
                System.out.println("you are senior citizen");
            }

        }
        sc.close();
    }
    
}
