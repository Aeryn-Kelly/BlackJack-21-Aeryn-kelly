import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    public List<Cards> cards;


    public Deck() {
//        System.out.println("Making a deck");
        cards = new ArrayList<>();
        for (Cards.Suit suit : Cards.Suit.values()) {
//            System.out.println(suit);
            for (Cards.Rank rank : Cards.Rank.values()) {
                cards.add(new Cards(suit, rank));
//                System.out.println("Made a " + rank + " of " + suit);
            }
        }
    }

    public Cards dealCard() {

        if (cards.isEmpty()) {
            return (Cards) Collections.EMPTY_LIST;
        }
        return cards.remove(0);
    }
    //makes it so you cant get a card when deck is empty
}

//this takes the cards shuffles them and returns the card list array