import java.util.Scanner;
public class Average {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter a double number x:");
        double x=scanner.nextDouble();

        System.out.print("Enter a double number x:");
        double y=scanner.nextDouble();

        System.out.print("Enter a double number x:");
        double z=scanner.nextDouble();


        double avg=(x+y+z)/3;
        System.out.print("Average="+avg);
        scanner.close();

    }
    
}
