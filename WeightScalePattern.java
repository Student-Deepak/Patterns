
import java.util.*;

public class WeightScalePattern {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the positive and odd number");
        int row=sc.nextInt();
        if(row<=1||row%2==0){
            System.out.println("not a valid number");
        }
        else{
            int width=row*2+1;
            int stand=row/2+1;
            for(int i=1;i<=row;i++){
                for(int j=1;j<=width;j++){
                    if(j==1||j==width||i==row){
                        System.out.print(" * ");
                    }
                    else{
                        System.out.print("   ");
                    }
                }
                System.out.println();
            }
            for(int i=1;i<stand;i++){
                for(int j=1;j<=(width+1)/2-i;j++){
                    System.out.print("   ");
                }
                for(int j=1;j<=2*i-1;j++){
                    System.out.print(" @ ");
                }
                System.out.println();
            }
        }
    }
}
