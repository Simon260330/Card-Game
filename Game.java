import java.util.ArrayList;
import java.util.Scanner;

public class Game {
	private boolean isPlaying;
	private Deck deck;
	private ArrayList<Card> drawnCards;

	public Game() {
		this.isPlaying = false;
		this.drawnCards = new ArrayList<>();
		this.deck = new Deck();
		this.deck.setStandardDeck();
	}

	public void play() {
		this.isPlaying = true;
		Scanner scanner = new Scanner(System.in);
		String userInput;
		int roundsWithoutShuffling = 0;

		System.out.println("Welcome to Lucky Card game by Simon Andersson!");
		this.deck.shuffle();

		while (isPlaying) {
			System.out.println("\n\n------- Playing a game round");
			drawCards(this.deck, 3, this.drawnCards);
			showCards(this.drawnCards);

			if (isWinningHand(this.drawnCards)) {
				System.out.println("\nYou win!");

			} else {
				System.out.println("\nYou lose!");
			}

			returnCardsToDeck(this.deck, this.drawnCards);
			
			roundsWithoutShuffling++;			
			if (roundsWithoutShuffling == 52) {
				deck.shuffle();
				roundsWithoutShuffling = 0;
			}
			
			System.out.print("\n=========> Press ENTER to play again or \"q\" to quit: ");
			userInput = scanner.nextLine();
			if (userInput.equalsIgnoreCase("q")) {
				break;
			}			
		}
		System.out.print("Thank you for playing and welcome back!");
	}

	private void drawCards(Deck deck, int amount, ArrayList<Card> cards) {
		for (int i = 1; i <= amount; i++) {
			cards.add(deck.get((deck.size() - i)));
		}

		for (int i = 1; i <= amount; i++) {
			deck.remove(deck.get((deck.size() - 1)));
		}
	}

	private void returnCardsToDeck(Deck deck, ArrayList<Card> cards) {
		for (Card i : cards) {
			deck.add(0, i);
		}

		cards.clear();
	}

	private void showCards(ArrayList<Card> cards) {
		int count = 1;
		for (int i = (cards.size() - 1); i >= 0; i--) {
			System.out.print("Card " + count + ": ");
			showCard(cards.get(i));
			count++;
		}
	}

	private void showCard(Card card) {
		System.out.println(card.getSuit() + " " + card.getRank() + " -> Value = " + calculateValue(card));

	}

	private boolean isWinningHand(ArrayList<Card> cards) {
		int firstCardValue = calculateValue(cards.get(2));
		int secondCardValue = calculateValue(cards.get(1));
		int thirdCardValue = calculateValue(cards.get(0));

		if ((thirdCardValue > firstCardValue && thirdCardValue < secondCardValue)
				|| (thirdCardValue > secondCardValue && thirdCardValue < firstCardValue)) {
			return true;
		} else {
			return false;
		}
	}

	private int calculateValue(Card card) {
		int value = 0;

		switch (card.getRank()) {
		case "Ace":
			value += 1;
			break;
		case "2":
			value += 2;
			break;
		case "3":
			value += 3;
			break;
		case "4":
			value += 4;
			break;
		case "5":
			value += 5;
			break;
		case "6":
			value += 6;
			break;
		case "7":
			value += 7;
			break;
		case "8":
			value += 8;
			break;
		case "9":
			value += 9;
			break;
		case "10":
			value += 10;
			break;
		case "Jack":
			value += 11;
			break;
		case "Queen":
			value += 12;
			break;
		case "King":
			value += 13;
			break;
		}

		switch (card.getSuit()) {
		case "Diamonds":
			value += 4;
			break;
		case "Clubs":
			value += 6;
			break;
		case "Hearts":
			value += 8;
			break;
		case "Spades":
			value += 10;
			break;
		}

		return value;
	}

}
