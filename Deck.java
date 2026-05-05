import java.util.ArrayList;
import java.util.Collections;

public class Deck extends ArrayList<Card> {

	public Deck() {

	}

	public void setStandardDeck() {
		if (!this.isEmpty()) {
			this.clear();
		}

		String[] ranks = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };
		String[] suits = { "Diamonds", "Clubs", "Hearts", "Spades" };

		for (int i = 0; i < ranks.length; i++) {
			for (int j = 0; j < suits.length; j++) {
				this.add(new Card(ranks[i], suits[j]));
			}
		}
	}

	public Card getBottomCard() {
		return this.get(0);
	}

	public Card getTopCard() {
		return this.get(this.size());
	}

	public void printDeck() {
		for (Card i : this) {
			System.out.println(i.getRank() + " of " + i.getSuit() + " at index " + this.indexOf(i));
		}
		System.out.println("");
	}

	public void shuffle() {
		Collections.shuffle(this);
	}

}
