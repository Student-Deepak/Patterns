
import java.util.Scanner;

public class I_Pattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of pattern only odd number");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("wrong input");
        }
        else {
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){
                    if(i==1||i==n||j==(n+1)/2){
                        System.out.print(" * ");
                    }
                    else{
                        System.out.print("   ");
                    }
                }
                System.out.println();
            }
        }
    }
}
