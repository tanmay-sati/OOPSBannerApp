import java.util.Scanner;

public class TempConversion {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double celsius;

        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5) + 32;

        System.out.println(celsius + " Celsius is "
                + fahrenheit + " Fahrenheit");

        input.close();
    }
}
