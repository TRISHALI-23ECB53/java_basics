
import java.util.Scanner;
public class Boolean {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter a boolean value:");
        int x=scanner.nextInt();

        if(x==1){
        System.out.print("True");
        }
        else{
            System.out.print("False");

            scanner.close();
            
        }

    }


    
}
