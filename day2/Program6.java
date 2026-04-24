// if - else if or switch on grade of a student 

import java.util.Scanner;

public class Program6{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your marks : ");
        double mark = input.nextDouble();

        if (mark>=90){ System.out.print(mark+" : A");}
        else if (mark>=80){ System.out.print(mark+" : B");}
        else if (mark>=70){ System.out.print(mark+" : C");}
        else if (mark>=60){ System.out.print(mark+" : D");}
        else{ System.out.print(mark+" : FAIL fahhhh ");}
    }
}


// public class Program6 {

//     public static void main(String[] args) {

//         Scanner input = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)
//         System.out.print("Enter the mark: ");
//         int mark  = input.nextInt();
//         switch(mark/10){
//             case 9:
//                 System.out.println(mark+" : A");
//                 break;
//             case 8:
//                 System.out.println(mark+" : B");
//                 break;
//             case 7:
//                 System.out.println(mark+" : C");
//                 break;
//             case 6:
//                 System.out.println(mark+" : D");
//                 break;
//             default:
//                 System.out.println("you failed beech");
//                 break;
//         }
//     }
// }