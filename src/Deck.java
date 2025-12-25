import java.util.Random;

public class Deck {

    private final Card[] deck = new Card[52];

    public Deck() {
        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8",
                "9", "10", "Jack", "Queen", "King", "Ace"};

        int index = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = new Card(suit, rank);
            }
        }
    }
    public void shuffle() {
        Random rand = new Random();

        for (int i = 0; i < deck.length; i++) {
            int randomIndex = rand.nextInt(deck.length);
            Card temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }

    public Card getCard(int index) {
        return deck[index];
    }
}
