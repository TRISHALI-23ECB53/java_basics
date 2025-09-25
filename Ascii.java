import java.util.Scanner;

public class Ascii {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a single character: ");
        char ch = scanner.next().charAt(0);

        int ascii = (int) ch;  

        System.out.println("The ASCII value of '" + ch + "' is: " + ascii);

        scanner.close();
    }
}

