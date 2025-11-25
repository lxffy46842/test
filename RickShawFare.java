
import java.util.Scanner;
public class RickShawFare
{
    public static void main(String args[]){
       Scanner obj = new Scanner(System.in);
       float km;
       float time;
       String D;
       String N;
       int baserate = 50;
       float timerate;
       float localrate;
       String b;
       String c;
        System.out.println("Enter D for day OR N for night:");
        b=obj.nextLine();
        timerate = (b.equals("N"))
        ?1.5f:1.0f;
        System.out.println("Enter Y for Local OR N for Not Local:");
        c=obj.nextLine();
        localrate = (c.equals("N"))
        ?0.8f:1.0f;
       System.out.println("Enter your distance in km :");
        km=obj.nextFloat();
        System.out.println("Enter your time in minutes :");
        time=obj.nextFloat();
        float price;
        price = ((km*150) +(time*5) + baserate)*timerate * localrate;
        System.out.println("The Rickshae Fare is Rs." + price);
    }
}