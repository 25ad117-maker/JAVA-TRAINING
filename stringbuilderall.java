public class stringbuilderall {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder(" the world is big");
        sb.append( "but life is short");
        System.out.println(sb);{
            sb.insert(0, 'T');
            System.out.println(sb);
        }
        
            sb.delete(0,5);
            System.out.println(sb);
        
        
            sb.reverse();
            System.out.println(sb);
        
        
            sb.setCharAt(6,'u');
            System.out.println(sb);
        
        System.out.println(sb.charAt(0));
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        

    } 
    
}
