public class DeckOfCards {
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();
        Card[][] players = new Card[4][9];

        int cardIndex = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 9; j++) {
                players[i][j] = deck.getCard(cardIndex++);
            }
        }
        for (int i = 0; i < 4; i++) {
            System.out.println("\nPlayer " + (i + 1) + " Cards:");
            for (int j = 0; j < 9; j++) {
                System.out.println(players[i][j]);
            }
        }
    }
}
