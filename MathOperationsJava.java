import java.util.Scanner;

public class MathOperationsJava
{
    public static void main(String args[]){
    Scanner obj = new Scanner(System.in);
        int numb;
        int number;
        System.out.println("Enter your first number:");
        numb=obj.nextInt();
        System.out.println("Enter your second  number:");
        number=obj.nextInt();
        int sum= numb +number;
        System.out.println("The sum is:" + sum);
        int sub= numb -number;
        System.out.println("The subtraction is:" + sub);
        int mult=numb *number;
        System.out.println("The product is:" + mult);
        int div=numb/number;
        System.out.println("The divison is:" + div);
    }
}