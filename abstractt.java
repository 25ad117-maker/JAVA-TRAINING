package oops;
abstract class animal{
    abstract void sound();

}
class dog extends animal{
    @Override
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends animal {
    @Override
    void sound(){
        System.out.println("cat meow");
    }
}

public class abstractt {
    public static void main(String[] args) {
        dog d = new dog();
        cat c = new cat();
        d.sound();
        c.sound();
    }
}
