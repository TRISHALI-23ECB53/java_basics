import java.util.Scanner;
public class Area {
    public static void main(String[]args){
    Scanner scanner=new Scanner(System.in);

    System.out.print("Enter the radius of the circle:");
    int radius=scanner.nextInt();

    double area=3.14159*radius*radius;
    
    System.out.print("Area of a circle is:"+area+" cm");
    scanner.close();

    
}
}
