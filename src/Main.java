import java.util.Scanner;
import java.util.Random;
class RockPaperScissors {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        0 → Rock
//        1 → Paper
//        2 → Scissors

        System.out.print("Enter 0 (Rock), 1 (Paper), or 2 (Scissors): ");
        int userChoice = sc.nextInt();
        if ( userChoice < 0 || userChoice > 2 )
        {

            System.out.println("Invalid ! please Enter 0 (Rock), 1 (Paper), or 2 (Scissors):");
            return;
        }

        else {
            System.out.print("You choose : "+ userChoice+" \n");
        }

        Random rand = new Random();
        int computerChoice = rand.nextInt(3);
        System.out.println("Computer choice is : "+ computerChoice);
//      for user wining :
        if (userChoice == computerChoice )
        {
            System.out.println("The Match is Draw, Both choose the same! try again..");

        }
        else if ( userChoice == 0 && computerChoice == 2 || userChoice == 1 && computerChoice == 0 || userChoice == 2 && computerChoice == 1 )
        {
            System.out.println("User Wins this match! Congo..");
        }
//       for computer wining :
        else
        {
            System.out.println("Computer wins this Match! Congo!");

        }

        sc.close();


    }
}