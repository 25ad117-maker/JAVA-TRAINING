package oops;

import java.util.Scanner;

public class exception1 {
    static void checkage(int age) throws Exception {
        if (age < 18) {
            throw new Exception("you are not eligible");
        }
        System.out.println("eligible for registration");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try {
            checkage(age);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
