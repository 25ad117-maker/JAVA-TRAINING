package collection;

import java.util.HashSet;

public class hashsetmain {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("java");
        course.add("html");
        course.add("ruby");
        course.add("python");

        System.out.println("is java available?"+course.contains("java"));
        course.remove("ruby");
        System.out.println("courses :"+course);
        System.out.println("total"+course.size());
        
        
    }
}
