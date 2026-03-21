//5. Write a program to print alphabets
import java.util.Scanner;
class Alphabet{
    public static void main(String[] a){
        char ch=new Scanner(System.in).next().charAt(0);
        for(char i='A';i<='Z';i++)
        System.out.print(i+" ");
    }
}