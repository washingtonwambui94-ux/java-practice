import java.util.*;
public class IfStatement {
    public static void main(String []args){
        try (Scanner scanner = new Scanner(System.in)){
        int temp= scanner.nextInt();
        if (temp > 30){
            System.out.println("It's too hot, drink water!");
        }
        else if (temp > 20 && temp <= 30 ){
            System.out.println("Fine weather we have");
        }
        else {
            System.out.println("It is cold!");
        }
    }
    }
}
