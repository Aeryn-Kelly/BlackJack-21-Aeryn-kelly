import java.util.Scanner;

public class Game {

    Deck deck;
    Hand playerHand;
    Hand dealerHand;
    Scanner scanner;


    Game() {
        deck = new Deck();
        playerHand = new Hand();
        dealerHand = new Hand();
        scanner = new Scanner(System.in);

    }

    public void startGame() {

        System.out.println("Blackjack");

        playerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());

        System.out.println("Your Hand " + playerHand + "(Value " + playerHand.calculateValue() + ")");
        System.out.println("Dealers visible card " + dealerHand.cards.get(0));

        //deals out both player and dealer deck

        playerTurn();

        if (playerHand.calculateValue() <= 21) {
            dealerTurn();

        }

        determineWinner();

    }

    public void playerTurn() {
        String choice;
        while (playerHand.calculateValue() < 21) {
            System.out.println("Hit or Stand?");
            choice = scanner.nextLine();

            System.out.println("You Played " + choice);

            //ask Joe about nextline

            if ("hit".equals(choice)) {
                playerHand.addCard(deck.dealCard());
                System.out.println("Your Hand " + playerHand + "(Value " + playerHand.calculateValue() + ")");
                if (playerHand.calculateValue() > 21) {
                    System.out.println("Busted");
                    break;
                }
            } else if ("stand".equals(choice)) {
                break;
            } else {
                System.out.println("Did not type Hit or Stand");
            }
        }
    }

    //player turn method

    public void dealerTurn() {
        System.out.println("Dealer's turn. Dealer Hand: " + dealerHand + "(Value: " + dealerHand.calculateValue() + ")");
        while (dealerHand.calculateValue() < 17) {
            dealerHand.addCard(deck.dealCard());
            System.out.println("Dealer hits " + dealerHand.cards.get(dealerHand.cards.size() - 1));
            System.out.println("Dealer's hand " + dealerHand + " (Value " + dealerHand.calculateValue() + ")");

        }
        if (dealerHand.calculateValue() > 21) {
            System.out.println("Dealer busted ");
        }
    }

    //dealer turn method

    public void determineWinner() {
        int playerValue = playerHand.calculateValue();
        int dealerValue = dealerHand.calculateValue();

        System.out.println("Game Over");
        System.out.println("Final Hand " + playerHand + "(Value " + playerValue + ")");
        System.out.println("Dealer Final Hand " + dealerHand + "(Value " + dealerValue + ")");

        if (playerValue > 21) {
            System.out.println("Busted! Dealer Wins :(");
        } else if (dealerValue > 21) {
            System.out.println("Dealer Busted! You Win! :)");
        } else if (playerValue > dealerValue) {
            System.out.println("Dealer Wins :(");
        } else {
            System.out.println("It's a push");
        }
    }
}
// loop is to determine winner and add win/lose text