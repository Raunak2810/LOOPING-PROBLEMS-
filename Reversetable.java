//4. Write a program to print reverse tables
import java.util.Scanner;
class Reversetable{
    public static void main(String[] a){
        int n=new Scanner(System.in).nextInt();
        for(int i=10;i>=1;i--)
        System.out.println(n+" x "+i+" = "+(n*i));
    }
}