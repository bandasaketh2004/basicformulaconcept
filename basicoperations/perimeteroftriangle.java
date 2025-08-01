import java.util.*;
class Perimeteroftriangle{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the side1 value:");
       int s1=sc.nextInt();
       System.out.println("enter the side2 value:");
       int s2 =sc.nextInt();
       System.out.println("enter the side3 value:");
       int s3=sc.nextInt();
       
       
       System.out.println("Perimeter of triangle is:" + (s1+s2+s3));
}
}