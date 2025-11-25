

public class WaterLevelMonitor
{
   public static void main(String args[]){
       int waterlevel = 1200;
       System.out.println("The current water level is" + waterlevel);
       String message = (waterlevel >1000)
       ?"Warning: Water level has reached 1000L or more!!!!!"
       :"Status: Normal";
       System.out.println(message);
   }
}