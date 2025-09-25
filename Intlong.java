import java.util.Scanner;
public class Intlong {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter the age");
        int age=scanner.nextInt();

        System.out.print("Enter the number");
        long num=scanner.nextLong();

    

        System.out.println("age :"+ age);
        System.out.print("number  :"+num);
        scanner.close();

    }
    
}
