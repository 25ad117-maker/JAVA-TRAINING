package oops;

interface student {
    void study();
}
interface employee{
    void work();
}
class person implements student, employee{
    public void study(){
        System.out.println("2nd year");
    }
    public void work(){
        System.out.println("2 year experience");
    }

}
public class interfaceperson{
    public static void main(String[] args){
        person p = new person();
        p.study();
        p.work();
    }
}
