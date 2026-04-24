import java.util.Scanner;

public class Prime{
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.print("enter the number: ");
        
        int num = inp.nextInt() ;
        int res = 1;
        for (int i =1 ; i<=num/2 ; i++){
            res=(num%2==0)?0:1;
        }
        System.out.println((res==1)?"yes it is prime":"no it is not a prime");

        
    }
}



