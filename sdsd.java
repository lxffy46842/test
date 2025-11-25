import java.util.Scanner;
public class sdsd
{
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
       float km;
       float time;
       String D;
       String N;
       int baserate = 50;
       float timerate;
       String b;
        System.out.println("Enter D for day OR N for night:");
        b=obj.nextLine();
        timerate = (b.equals("N"))
        ?1.5f:1.0f;
       System.out.println("Enter your distance in km :");
        km=obj.nextFloat();
        System.out.println("Enter your time in minutes :");
        time=obj.nextFloat();
        
        float price;
        price = ((km*150) +(time*5) + baserate)*timerate ;
        System.out.println("The Rickshae Fare is" + price);
    }
}