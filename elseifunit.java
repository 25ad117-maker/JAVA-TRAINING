import java.util.Scanner;
public class elseifunit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter units :");
        int unit = sc.nextInt();
        double bill;
        if (unit <= 100) {
            bill = unit * 1.5;
            System.out.println("bill amount is :" + bill);
        } else if (unit <= 200) {
            bill = unit * 2.7;
            System.out.println("bill amount is :" + bill);
        } else if (unit <= 300) {
            bill = unit * 3.5;
            System.out.println("bill amount is :" + bill);
        } else {
            bill = unit * 4.00;
            System.out.println("bill amount is :" + bill);
        }   
        sc.close();
    }

    
}
