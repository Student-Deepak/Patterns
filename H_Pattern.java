import java.util.Scanner;

public class H_Pattern {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of H pattern odd number only");
        int n=sc.nextInt();
        if(n%2!=0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){
                    if(j==1||j==n||i==(n+1)/2){
                        System.out.print(" * ");
                    }
                    else{
                        System.out.print("   ");
                    }
                }
                System.out.println();
            }
        }
        else{
            System.out.println("wrong input");
        }
    }
}
