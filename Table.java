//3. Write a program to print tables
import java.util.Scanner;
class Table{
    public static void main(String[] a){
        int n=new Scanner(System.in).nextInt();
        System.out.println("Table of "+n);
        for(int i=1;i<=10;i++)
        System.out.println(n+" x "+i+" = "+(n*i));
    }
}