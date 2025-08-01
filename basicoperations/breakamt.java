
import java.util.*;
class breakamt {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int num=sc.nextInt();
        int count=0;
        if(num>=1000){
            
            count=num/1000;
            num=num%1000;
            System.out.println("1000s : "+count);
        }
        if(num>=500){
            count=num/500;
            num=num%500;
            System.out.println("500s: "+count);
        }
        if(num>=200){
            count=num/200;
            num=num%200;
            System.out.println("200s : "+count);
        }
    }
}