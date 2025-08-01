import java.util.*;
class Perimeterofrectangle{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the length value:");
       int length=sc.nextInt();
       System.out.println("enter the breadth value:");
       int breadth =sc.nextInt();
       
       System.out.println("Perimeter of rectangle is:" + 2*(length+breadth));
}
}