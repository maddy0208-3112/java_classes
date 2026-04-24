import java.util.Scanner;

public class Expo_Power{

    public static void main(String[] args){

        Scanner inp = new Scanner(System.in);

        System.out.print("enter the base : ");
        double base = inp.nextDouble();
        
        System.out.print("enter the power : ");
        int power = inp.nextInt();

        double result= 1;

        if (power<0){
            base=1/base;
            power=-(power);
        }
        while (power!=0){
            result=result*base;
            power--;
        }
        System.out.println(result);


    }
}

//Math.pow(b,p);







