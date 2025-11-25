
public class DataTypeInspector
{
 public static void main(String args[]){
     byte a = 127;
     short b = 32767;
     int c = 1919292;
     long d =9223372036854775807l;
     float e = 6.7f;
     double f = 4.20d;
     boolean g = false;
     char h = '\u00A9';
     System.out.println("Byte data type is an 8-bit signed integer " + a);
     System.out.println("Short data type is a 16-bit signed integer " + b);
     System.out.println("Int data type is a 32-bit signed integer " + c);
     System.out.println("Long data type is a 64-bit signed integer " + d);
     System.out.println("Float data type is a single-precision floating point " + e);
     System.out.println("double data type is a double-precision 64-bit floating point " + f);
     System.out.println("boolean data type represents one bit of information " + g);
     System.out.println("char data type is a single 16-bit Unicode character " + h);
    }
}