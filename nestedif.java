import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter your marks :");
        int marks = sc.nextInt();

        if (marks >= 35) {
            System.out.println("pass");

            if (marks >= 75) {
                System.out.println("distinction");

            }else{
                System.out.println("fail");
            }

        }
        sc.close();
    }
    
}
