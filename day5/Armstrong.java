import java.util.Scanner;

public class Armstrong{
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.print("enter the number: ");
        
        int num = inp.nextInt() ;//153//0
        int sum = 0;
        int ref=num;//153
        int count=0 ;//3
        
        while (num!=0){
            num=num/10;
            count++;
        }
        //System.out.println(count);
        int times = count;
        while (count>=0){
            sum = sum+(int) Math.pow(ref%10,times);//27
            ref/=10;
            count--;
        }
        System.out.println(sum);
    }
}