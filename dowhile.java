import java.util.Scanner;
public class dowhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("menu");
            System.out.println("1. egg roll");
            System.out.println("2. chicken roll");
            System.out.println("3. veg roll");
            System.out.println("0. exit");
            System.out.println("enter your choice");
            choice = sc.nextInt();

        } while (choice != 0);
        System.out.println("exiting...");
        sc.close();
    }
    
}
