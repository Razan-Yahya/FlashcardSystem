import { Card } from "./Card";

// أي منظم لازم يطبق هذه الواجهة
export interface CardOrganizer {
  organize(cards: Card[]): Card[];
}
