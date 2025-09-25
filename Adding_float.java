import java.util.Scanner;
public class Adding_float{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter a float number");
        float x=scanner.nextFloat();

        System.out.print("Enter a float number");
        float y=scanner.nextFloat();
        
        float sum=x+y;

        System.out.print("sum="+sum);
        scanner.close();
    }
}