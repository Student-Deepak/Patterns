import java.util.Scanner;

public class C_pattern {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of c");
        int n=sc.nextInt();
        if(n>2){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){
                    if(i==1&&j>1){
                        
                            System.out.print(" * ");
                        
                    }
                    else if(j==1&&i>1&&i<n){
                        System.out.print(" * ");
                    }
                    else if(i==n&&j>1){
                        System.out.print(" * ");
                    }
                    else{
                        System.out.print("   ");
                    }

                }
                System.out.println();
            }
        }else{
            System.out.println("wrong input");
        }
    }
}
