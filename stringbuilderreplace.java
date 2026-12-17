public class stringbuilderreplace {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("hello java");
        sb.replace(0, 10, "world");
        System.out.println(sb);
    }
    
}
