package basic;

public class methodoverloading {
    static int add(int a, int b){
        return a + b;
    }
    static int add(int a, int b, int c){
        return a + b + c;
    }
    static double add(double a, double b){
        return a + b;
    }
    public static void main(String[] args){
        System.out.println(add(10, 20));
        System.out.println(add(30, 40));
        System.out.println(add(50.5,60.3));
    }
    
}
