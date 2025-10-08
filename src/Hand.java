import java.util.ArrayList;
import java.util.List;

public class Hand {
    public List<Cards> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(Cards card) {
        cards.add(card);

    }

    public int calculateValue() {
        int value = 0;
        int aceCount = 0;
        for(Cards card : cards) {
            value += card.getRank().value;
            if (card.rank == Cards.Rank.Ace) {
                aceCount++;
            }
        }

        //changes ace count to 1, I don't know if this is a part of blackjack, google says it was

        while(value > 21 && aceCount > 0) {
            value -= 10;
            aceCount--;
        }
        return value;
    }

    public void clear() {
        cards.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Cards card : cards) {
            sb.append(card).append(", ");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 2);
        }
        return sb.toString();
     }
}
