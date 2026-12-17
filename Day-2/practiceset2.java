import java.util.Scanner;
public class practiceset2 {
    public static void main(String[] args) {
        // what will be the result of the following expression

       /*  float a = 7/4.0f * 9/2.0f ;
        System.out.println(a);*/

        // write a java program to encrypt a grade by adding 8 to it . decrypt it to show the correct grade

        /*char grade = 'B';
        grade = (char)(grade + 8);
        System.out.println(grade);
        // decrypting the grade
        grade = (char)(grade - 8);
        System.out.println(grade);*/

        // use comparison operators to find out wether a given number is greater than the user entered number or not

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a>9);
    }
}
