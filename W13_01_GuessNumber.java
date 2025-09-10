
import java.util.Random;
import java.util.Scanner;

public class W13_01_GuessNumber {
    public static void main(String[] args) {
        Random rand = new Random();
        int answer = rand.nextInt(10)+1;
        Scanner kb = new Scanner(System.in);
        // System.out.println("Random number is generated = "+number);
        int i = 0;
        boolean win = false;
        while(i < 3) {
            System.out.print("Enter your guess number [1-10] = ");
            int guess = kb.nextInt();
            if (answer == guess) {
                System.out.println("Correct! You've guessed the number.");
                System.out.println("============You Win================");
                win = true;
                break;
            }else {
                System.out.println("Incorrect. Try again");
                System.out.println("============You Lose================");
            }
            i++;
        }
        if (false == win) {
        System.out.println("==========================================");
        System.out.println("It's Over, The Correct Is = "+answer);
        System.out.println("==========================================");
        }
        kb.close();
    }
}
