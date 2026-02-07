package Basicsofjava;
import java.util.*;

public class TotalCost {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float pencil=sc.nextFloat();
        float pen=sc.nextFloat();
        float eraser=sc.nextFloat();
        //Total cost along with GST of 18%
        float total=(pencil+pen+eraser)+(pencil+pen+eraser)*0.18f;
        System.out.println("Total Cost Including GST is : "+total);
        //Assignment question 5
        int $=10;
        System.out.println($);
        //Assignment Question 4
        byte b=10;
        char ch='a';
        short sh=512;
        int i=1200;
        
        float f=12.23f;
        double d=12.1212;
        double res=(f*b)+(i%ch)-(d*sh);
        System.out.println(res);


        sc.close();
}    
}
