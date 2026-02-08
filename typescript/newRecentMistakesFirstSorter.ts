import { Card } from "./Card";
import { CardOrganizer } from "./CardOrganizer";

export class newRecentMistakesFirstSorter implements CardOrganizer {

  organize(cards: Card[]): Card[] {
    const wrong: Card[] = [];
    const correct: Card[] = [];

    // نقسم الكارد حسب الإجابة
    for (const card of cards) {
      if (card.wasAnsweredIncorrectlyLastRound()) {
        wrong.push(card);   
      } else {
        correct.push(card); 
      }
    }

    // ندمجهم مع الحفاظ على الترتيب داخل كل مجموعة
    return [...wrong, ...correct];
  }
}

