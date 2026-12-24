package oops;
class payment{
    void pay(String mode,double amount){
        System.out.println("Paying" +amount + "via" +mode);
    }
}
class upipayment extends payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("zero fee upi "+ amount + "mode");
        
    }
}
public class accountt{
    public static void main(String[] args){
        payment p = new upipayment();
        p.pay("g.pay",1200.50);
    } 
}