public class logical {
     public static void main(String[] args) {
        System.out.println("for logical AND...");
        boolean a = true;
        boolean b = true;
        boolean c= false;
        if (a && b && c){
            System.out.println("y");
        }
        else{
            System.out.println("n");
        }

        System.out.println("for logical OR...");

        if (a||b){
            System.out.println("y");
        }
        else{
            System.out.println("n");
        }

        System.out.println("for logical NOT...");

        System.out.println("not(a) is ");
        System.out.println(!a);
        System.out.println("note(b) is ");
        System.out.println(!b);
     }
    
}
