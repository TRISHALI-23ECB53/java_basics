import java.util.Scanner;
public class Multiplication {
    public static void main(String[]args){
        Scanner scanner=new
    Scanner(System.in);
        
        System.out.print("Enter an integer:");
        int x=scanner.nextInt();

        System.out.print("Enter an double:");
        double y=scanner.nextDouble();
        double result =x*y;
        System.out.println("The product is:"+result);
        scanner.close();


    }
    
}
