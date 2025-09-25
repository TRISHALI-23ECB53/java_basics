import java.util.Scanner;
public class Intro {
    public static void main(String[]args){
        Scanner scanner =new Scanner(System.in);
        
    System.out.print("Enter your name:");
        String name=scanner.nextLine();

    System.out.print("Enter the age:");
        String age=scanner.nextLine();
        

        System.out.print("Hi im "+name+ " and im "+age+" years old");
        scanner.close();

    }
    
}
