import java.util.Scanner;
import java.util.Random;
public class PracticeOfRPS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please Enter Your choice between 0 ( Rock ) 1 ( Paper ) And 2 ( Scissors ):");
        int MyChoice = sc.nextInt();
        if (MyChoice < 0 || MyChoice > 2) {
            System.out.println("Please Enter Valid choice 0 ( Rock ) 1 ( Paper ) 2 ( Scissors ):");
            return; 
        } else {
            switch (MyChoice) {

                case 0: {
                    System.out.println("My Choice is :  Rock");
                    break;
                }
                case 1: {
                    System.out.println("My Choice is : Paper");
                    break;
                }
                case 2: {
                    System.out.println("My choice is : Scissors");
                    break;
                }
            }
        }
        Random rand = new Random();
        int computerChoice = rand.nextInt(3);

        switch (computerChoice) {

            case 0: {
                System.out.println("Computer Choice is : Rock");
                break;
            }
            case 1: {
                System.out.println("Computer choice is Paper");
                break;
            }
            case 2: {
                System.out.println("Computer choice Scissors");
                break;
            }
        }
        if (MyChoice == computerChoice) {
            System.out.println(" Match Draw! Please try again");
        } else if (MyChoice == 0 && computerChoice == 2 || MyChoice == 1 && computerChoice == 0 || MyChoice == 2 && computerChoice == 1) {
            System.out.println("User Wins this match! Congo...");
        } else {
            System.out.println("Computer Wins!");
            System.out.println("You loose the match ! Don't be sad! Just try again..");
        }
        sc.close();
    }
}
