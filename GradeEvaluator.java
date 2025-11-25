import java.util.Scanner;
public class GradeEvaluator
{
  public static void main(String args[]){
      Scanner obj = new Scanner(System.in);
      int grade;
      System.out.println("Enter your numeric grade:");
      grade=obj.nextInt();
      String message = (grade >=40)
      ?"PASS"
      :"FAIL";
      System.out.println(message);
    }
}