import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            playGame();

            Game start = new Game();
            start.startGame();

            System.out.println("Play Another Round? yes or no");
            String userResponse = scanner.next();

            if (userResponse.equalsIgnoreCase("no")) {
                playAgain = false;
            }
        }
        System.out.println("Done with the game");
        System.out.println("Your Health " + Player.CurrentHealth);
        System.out.println("Dealer Health " + Dealer.CurrentHealth);
        System.out.println("Hard Dealer Health " + HardDealer.CurrentHealth);
        scanner.close();
    }

    public static void playGame() {
        System.out.println("Starting another round");
        System.out.println("Your Health " + Player.CurrentHealth);
        System.out.println("Dealer Health " + Dealer.CurrentHealth);
        System.out.println("Hard Dealer Health " + HardDealer.CurrentHealth);
    }

}
//this just runs the game

//health is just to implement inheritance

