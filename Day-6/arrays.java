public class arrays {
    public static void main(String[] args) {
        //class of 500 students - you have to store marks of 500 students
        // you have 2 options 
        // 1. create 500 variables
        // 2. use arrays(recommended)

        // there are three ways to create an array in java
        //1. declaration and then allocation 
        int [] marks = new int [5];
        marks [0] = 100;
        marks [1]=22;
        marks [2]=79;
        marks [3]=89;
        marks [4]=90;
        System.out.println(marks[4]);

        // 2. declaration and alocation
        // int [] marks = new int[5];

        //3. declaration,memory allocation and initialization together
        //int [] marks = {98,45,66,34,56};
        
        }
    
}
