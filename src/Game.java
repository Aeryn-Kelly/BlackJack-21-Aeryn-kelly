import java.util.Scanner;

public class Game {

    Deck deck;
    Hand playerHand;
    Hand dealerHand;
    Scanner scanner;


    Game() {

        HardDealer hardDealer;
        Dealer dealer;
        Player player;

        hardDealer = new HardDealer(100);
        dealer = new Dealer(50);
        player = new Player(50);


        deck = new Deck();
        playerHand = new Hand();
        dealerHand = new Hand();
        scanner = new Scanner(System.in);

        Deck.shuffle();

        //makes a deck and shuffles it before starting

    }

    public void startGame() {

        System.out.println("Blackjack");

        playerHand.addCard(Deck.dealCard());
        dealerHand.addCard(Deck.dealCard());
        playerHand.addCard(Deck.dealCard());
        dealerHand.addCard(Deck.dealCard());

        System.out.println("Your Hand " + playerHand + " (Value " + playerHand.calculateValue() + ")");
        System.out.println("Dealers visible card " + dealerHand.cards.get(0));

        //deals out both player and dealer deck

        playerTurn();

        if (playerHand.calculateValue() <= 21) {
            dealerTurn();

        }

        determineWinner(); //determines winner

    }

    public void playerTurn() {
        String choice;
        while (playerHand.calculateValue() < 21) {
            System.out.println("hit or stand?");
            choice = scanner.nextLine();

            System.out.println("You Played " + choice);

            //reads user input

            if ("hit".equals(choice)) {
                playerHand.addCard(Deck.dealCard());
                System.out.println("Your Hand " + playerHand + " (Value " + playerHand.calculateValue() + ")");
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
        System.out.println("Dealer's turn. Dealer Hand: " + dealerHand + " (Value " + dealerHand.calculateValue() + ")");
        while (dealerHand.calculateValue() < 17) {
            dealerHand.addCard(Deck.dealCard());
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
            Player.TakeDamage(5);
            Dealer.Heal(5);
            HardDealer.Heal(5);

        } else if (dealerValue > 21) {
            System.out.println("Dealer Busted! You Win! :)");
            Player.Heal(5);
            Dealer.TakeDamage(5);
            HardDealer.TakeDamage(5);

        } else if (playerValue > dealerValue) {
            System.out.println("Dealer Wins :(");
            Player.TakeDamage(10);
            Dealer.Heal(5);
            HardDealer.Heal(5);

        } else {
            System.out.println("It's a push");

        }
    }
}
// loop is to determine winner and add win/lose text

//Ngl I have no idea how blackjack works I had to look it up, and I still really don't understand it

//Made each win/lose prompt affect health in some way (lead up for final card game)