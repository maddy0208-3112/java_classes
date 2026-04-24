import java.util.Scanner;

public class Str_Int{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter the String: ");
        String str = input.next();
        int n = 0;
        for (int i=0;i<str.length();i++){
            int val = str.charAt(i)-'0';
            n=n*10+val;
        }
        System.out.println(n);
        

    }
}



