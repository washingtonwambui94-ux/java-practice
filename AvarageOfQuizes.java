//import java.util.Arrays;
import java.util.*;
public class AvarageOfQuizes {
    public static void main(String[]args){
        int [] scores = new int [10];
        int score = 0;
        int count = 0;
        int total = 0;
        final int QUIT = 999;
        final int MAX = 7;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter quiz score: " + QUIT + "to quit >>");
        score = input.nextInt();
        while(score !=QUIT){
            scores [count] = score;
            total += scores[count];
            ++count;
            if(count == MAX)
                score = QUIT;
            else{
                System.out.print("Enter next quiz score or " + QUIT + "to quit  >>");
                score = input.nextInt();
            }
        }
        
        
        System.out.print("\n The scores entered were: ");
        for(int x = 0; x< count; ++x)
            System.out.print(scores[x] + " ");
        if(count != 0)
            System.out.println("\n The avarege is " + (total + 1.0   / count));
        else
            System.out.println("No scores were entered.");
    }
}
