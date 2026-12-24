package oops;

    class animal{
        void sound(){
            System.out.println("animal makes a sound");
        }
    }
    class dog extends animal{
        @Override
        void sound(){
            System.out.println("dog barks");
        }
    }
    class cat extends animal{
        @Override
        void sound(){
            System.out.println("cat meow");
        }
    }
    public class overriding{
        public static void main(String[] args){
            animal a = new animal();
            a.sound();
            dog d = new dog();
            cat c = new cat();
            d.sound();
            c.sound();
        }
    }
    

