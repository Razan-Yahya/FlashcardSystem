// يمثل كارد واحد
export class Card {
  question: string;
  private answeredIncorrectlyLastRound: boolean;

  constructor(question: string, answeredIncorrectlyLastRound: boolean) {
    this.question = question;
    this.answeredIncorrectlyLastRound = answeredIncorrectlyLastRound;
  }

  // ترجع true إذا الكارد كان غلط في آخر جولة
  wasAnsweredIncorrectlyLastRound(): boolean {
    return this.answeredIncorrectlyLastRound;
  }
}
