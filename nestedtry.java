package oops;

public class nestedtry{
    public static void main(String[] args){
        int totalamount = 5000;
        int quantity = 0;
        try{
            System.out.println("order process start");
            try{
                int priceperitem=totalamount / quantity;
                System.out.println("price per item"+priceperitem);
            }
            catch(ArithmeticException e){
                System.out.println("error quantity cannot be zero");
            }
            System.out.println("order detail checked");
            int[] orders = {101, 102, 103};
            System.out.println("Orderid: "+orders[5]);
        }
        catch (Exception e){
            System.out.println("error :unable to process the order");

        } 
        System.out.println("Application completed");
    }
}