import java.util.Scanner;
public class scanner {
    public void main (String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("enter your name :");
        String name = sc.nextLine();

        System.out.println("enter your age :");
        int age = sc.nextInt();

        System.out.println("enter your marks :");
        double mark = sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);
        sc.close();



    }
    
}
