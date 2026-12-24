package oops;
public class calculator{
    int calculate(int a, int b){
        int total = a + b;
        return total;
    }
    double calculate(int a, int b, int c){
        double total = a + b + c/3.0;
        return total;
    }
    public static void main(String[] args){
        calculator c = new calculator();
        System.out.println(c.calculate(20,30));
        System.out.println(c.calculate(20,30,40));

    }

}
