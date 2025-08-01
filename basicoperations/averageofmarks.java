import java.util.*;
class AverageofMarks{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the maths value :");
       int maths=sc.nextInt();
       System.out.println("enter the physics value :");
       int physics =sc.nextInt();
       System.out.println("enter the chemistry value :");
       int Chemistry=sc.nextInt();
       
       
       System.out.println("Total marks:" + (maths+physics+Chemistry)/3f);
}
}