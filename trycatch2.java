package oops;

public class trycatch2 {
    public static void main(String[] args){
        int[] numbers = {10, 20, 30};
        try{
            int result = 10/2;
            System.out.println(result);
            System.out.println(numbers[0]);
        }
        catch (ArithmeticException e){
            System.out.println("cannot divided by zero"); 
        }
        catch(ArrayIndexOutOfBoundsException w){
            System.out.println("invalid array index");

        }
        System.out.println("program completed");
    }
    
}
