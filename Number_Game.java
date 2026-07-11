import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Number_Game {
    public static void main (String[] args) {
        Random random=new Random();
        Scanner sc=new Scanner (System.in);
        int secretNum=random.nextInt(100)+1;
        int userGuess=0;
        System.out.print("Guess the number (1-100): ");
        while(userGuess!=secretNum) {
           System.out.println("Your guess: ");
           try{
           userGuess = sc.nextInt();
         if (userGuess == secretNum) {
            System.out.println("CORRECT! You win!");
        } else if (userGuess < secretNum) {
            System.out.println("Too LOW! Guess higher.");
        } else {
            System.out.println("Too HIGH! Guess lower.");
        }
    }
          catch(InputMismatchException e) {
            System.out.println("Invalid input!,Please enter a number between 1 to 100.");
            sc.next();
          }
    }
        System.out.println("Secret number was: " + secretNum);
        sc.close();
    }
}
