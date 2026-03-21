//2. Write a program to print all natural numbers in reverse
import java.util.Scanner;
class Reversenatural{
    public static void main(String[] a){
        int n=new Scanner(System.in).nextInt();
        for(int i=n;i>=1;i--)
        System.out.print(i+" ");                
    }
}   