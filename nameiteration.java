package collection;

import java.util.*;
public class nameiteration {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("akil");
        students.add("bob");
        students.add("charlie");
        students.add("chris");
        Iterator<String>itr = students.listIterator();
        while (itr.hasNext()); {
            String name =itr.next();
            if (name.equals("charlie")) {
                itr.remove();
            }

        }
        System.out.println("update student list");
        System.out.println(students);
    }
    
}
