import java.util.Random;
import java.util.Scanner;

enum Move{
    ROCK ,
    PAPER,
    SCISSORS
}

public class EnumBasedRockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Please Enter Your Choice Between 0 ( rock ) 1 ( paper )  And 2 ( scissor ) ");
        int userChoice = sc.nextInt();
        if ( userChoice < 0 || userChoice > 2){
            System.out.println("invalid Input given by the user! Please Enter valid input.");
            sc.close();
            return;
        }
        else
        {
            Move userMove = null ;
            switch (userChoice){
                case 0:  userMove = Move.ROCK;
                break;
                case 1: userMove = Move.PAPER;
                break;
                case 2: userMove = Move.SCISSORS;
                break;
            }
            Move computerMove = Move.values()[rand.nextInt(3)];

            System.out.println("User choice : "+ userMove);
            System.out.println("Computer Choice : " + computerMove);

            if (userMove == computerMove )
            {
                System.out.println("Result : Match Draw!");

            }
            else if (
                    (userMove == Move.ROCK && computerMove == Move.SCISSORS) ||
                            (userMove==Move.PAPER && computerMove==Move.ROCK)||
                            (userMove==Move.SCISSORS && computerMove==Move.PAPER))
            {
                System.out.println("Result : User Wins!");

            }
            else {
                System.out.println("Result  : Computer Wins !");
                System.out.println("Don't Be Sad! Just try again...");

            }
            sc.close();


        }
    }
}
