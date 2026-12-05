import java.util.Scanner;
public class Double {
    public static void main(String [] args){
        double price = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("The price is: ");
        price = scanner.nextDouble();
        System.out.println("My price is " + price );

    }
}
