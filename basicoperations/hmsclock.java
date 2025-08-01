
import java.util.*;
class hmsclock{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int sec=sc.nextInt();
        int hrs=0;
        int min=0;
        if(sec>=3600){
            
            hrs=sec/3600;
            sec=sec%3600;
            System.out.println("hours: "+ hrs);
             
        }
        if(sec>=60){
            min=sec/60;
            System.out.println("minutes: "+ min);
            sec=sec%60;
            System.out.println("seconds :"+ sec);
        }
    }
}
