import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Number_Game {
    public static void main (String[] args) {
        Random random=new Random();
        int rounds=0;
        int wins=0;
        int attempts=0;
        boolean playAgain=true;
        System.out.println("===========================================================");
        System.out.println("WELCOME TO THE NUMBER GAME");
        System.out.println("===========================================================");
        System.out.println("Rules:");
        Scanner sc=new Scanner (System.in);
        System.out.println("Guess the number (1-100)");
        System.out.println("You have 7 attempts");
        System.out.println("===========================================================");
        

        while(playAgain) {
        rounds++;
        int secretNum=random.nextInt(100)+1;
        int maxAttempts=7;
        int used=0;
        boolean won=false;
        System.out.println("\n ROUND " + rounds + " STARTED");
        System.out.println("Guess the number(1-100)");
        System.out.println("You have" +maxAttempts+" attempts");
        while(used<maxAttempts&&!won) {
        System.out.print("Attempt "+(used+1)+": ");
           try{
           int userGuess = sc.nextInt();
           used++;
           attempts++;
         if (userGuess == secretNum) {
            System.out.println("CORRECT! You win!");
            won=true;
            wins++;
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
    if(!won) {
        System.out.println("Out of attempts!");
        System.out.println("The number was: "+secretNum);
    }
    System.out.println("Round " + rounds + " complete!");
    boolean valid=false;
    while(!valid) {
        System.out.println("\n Play again?(yes/no):");
        String response=sc.next().toLowerCase();
        if(response.equals("yes")||response.equals("y")) {
            playAgain=true;
            valid=true;
        } 
            else if(response.equals("no")||response.equals("n")){
                 playAgain=false;
                 valid=true;   
        }
                 else {
                    System.out.println("type 'yes' or 'no' "); 
                    }
      }
  }
      System.out.println("\n===========================================================");
      System.out.println("FINAL SCOREBOARD");
      System.out.println("===========================================================");
      System.out.println("Rounds Played :"+rounds);
      System.out.println("Rounds Won :"+wins);
      System.out.println("Total Attempts :"+attempts);
      System.out.println("Win Rate :"+(rounds>0?(wins*100/rounds):0)+"%");
      System.out.println("===========================================================");
      System.out.println("\nThanks for playing!");
      sc.close();
    }
}
