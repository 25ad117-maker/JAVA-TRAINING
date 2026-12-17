import java.util.Scanner;
public class intigerchecking {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        System.out.println("enter the number :");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("positive number");

         
        }else {
            System.out.println("negative number");
        }
          sc.close();  
    }
        
      
    
}
