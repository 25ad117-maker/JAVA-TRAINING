package collection;

import java.util.*;
public class namesort {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(95);
        marks.add(80);
        marks.add(85);
        marks.add(83);

        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);

        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("decending order");
        System.out.println(marks);

    }
    
}
