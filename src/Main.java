import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number?");

        int number = scanner.nextInt();
        if (number > 0) {
            System.out.println("The number positive is " + number);

        } else if (number < 0 ) {
            System.out.println("The number negative is " + number);

        }else  {
            System.out.println("The number is zero");
        }
    }
}