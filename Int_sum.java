import java.util.Scanner;

public class Int_sum {
    public static void main(String[]args){
        Scanner scanner =new Scanner(System.in);

        System.out.print("Ente a number x:");
        int x=scanner.nextInt();

        System.out.print("Ente a number y:");
        int y=scanner.nextInt();

        int sum=x+y;

        System.out.print("The sum is:"+sum);
    

        
        System.out.print("sum="+sum);

        scanner.close();

    }
    
}
