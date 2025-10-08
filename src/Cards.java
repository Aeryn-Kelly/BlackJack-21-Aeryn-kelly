import java.util.ArrayList;

public class Cards {

    public Cards(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    enum Suit {
        Hearts, Clubs, Diamonds, Spades;
        //states factors of a suit

    }

    enum Rank {
        Ace(11), Two(2), Three(3), Four(4), Five(5), Six(6), Seven(7), Eight(8), Nine(9), Ten(10), Jack(10), Queen(10), King(10);
        //states factors of a rank

        final int value;
        Rank(int value){
            this.value = value;
        }

    }

    final Suit suit;
    final Rank rank;


    public Rank getRank() {
        return rank;
    }
    //returns a suit and rank

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}

//this makes a card with the information given, and turns it into a string