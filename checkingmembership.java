import java.util.Scanner;
public class checkingmembership {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enetr your amount");
        int amount = sc.nextInt();

        if (amount >= 5000) {
            System.out.println("you are a premium member you will get 20% discount");

            if (amount < 5000) {
                System.out.println("you are a regular member you will get 10% discount");
            }
            if(amount >= 2000 && amount < 5000) {
                System.out.println("you will get 5% discount");
            }else {
                System.out.println("no discount");
            }

            
        }
        sc.close();
    }
    
    
}
