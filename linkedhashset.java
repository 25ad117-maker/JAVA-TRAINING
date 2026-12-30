package collection;

import java.util.LinkedHashSet;

public class linkedhashset {
    public static void main(String[] args){
        LinkedHashSet<String> course = new LinkedHashSet<>();
        course.add("java");
        course.add("html");
        course.add("ruby");
        course.add("python");

        System.out.println("is java available? "+course.contains("java"));
        course.remove("ruby");
        System.out.println("courses :"+course);
        System.out.println("total :"+course.size());
        
        
    }
}
