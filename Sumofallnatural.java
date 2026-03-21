//8. Write a program to find sum of all natural numbers between 1 to n
import java.util.Scanner;
class Sumofallnatural{
    public static void main(String[] a){
        int n=new Scanner(System.in).nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        sum+=i;
        System.out.println("sare natural no ka sum:"+sum);
    }
}   