public class logical {
    public static void main(String[] args) {
        int attendance = 80;
        boolean feePaid = true;
        System.out.println("Eligible for exam: " + (attendance >= 75 && feePaid));

        boolean hasID = true;
        boolean haspass = false;

        System.out.println("Can enter the exam hall: " + (hasID || haspass));
        boolean isabsent = false;
        System.out.println("Can enter the exam hall: " + (!isabsent));
    }  



    
}
