import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Card card1 = new Card("Question 1", false); 
        Card card2 = new Card("Question 2", true);  
        Card card3 = new Card("Question 3", false); 
        Card card4 = new Card("Question 4", true);  

        // نحط الكارد في قائمة
        List<Card> cards = new ArrayList<>();
        cards.add(card1);
        cards.add(card2);
        cards.add(card3);
        cards.add(card4);

        // نطبع الترتيب قبل
        System.out.println("Before sorting:");
        for (Card c : cards) {
            System.out.println(c.getQuestion());
        }

        CardOrganizer organizer = new RecentMistakesFirstSorter();
        List<Card> sortedCards = organizer.organize(cards);

        System.out.println("\nAfter sorting (mistakes first):");
        for (Card c : sortedCards) {
            System.out.println(c.getQuestion());
        }
    }
}
