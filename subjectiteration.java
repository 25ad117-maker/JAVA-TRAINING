package collection;

import java.util.*;
public class subjectiteration {
    public static void main(String[] args){
        ArrayList<String> subject = new ArrayList<>();
        subject.add("maths");
        subject.add("eng");
        subject.add("sci");
        subject.add("fre");
        subject.add("cs");

        ListIterator<String> itr = subject.listIterator(subject.size());
        while (itr.hasPrevious()) {
            String name = itr.previous();
            if (name.equals("eng")) {
                itr.remove();
            } else {
                System.out.println(name);
            }
        }


    }
    
}
