import { Card } from "./Card";
import { newRecentMistakesFirstSorter } from "./newRecentMistakesFirstSorter";

let cards: Card[] = [
  new Card("Question 1", false), 
  new Card("Question 2", true),  
  new Card("Question 3", false), 
  new Card("Question 4", true)  
];

// عرض الترتيب قبل الفرز
console.log("Before sorting:");
cards.forEach(card => console.log(card.question));

// إنشاء المنظم
let sorter = new newRecentMistakesFirstSorter();

// (الغلط أول)
let sortedCards = sorter.organize(cards);

// عرض الترتيب بعد الفرز
console.log("\nAfter sorting (mistakes first):");
sortedCards.forEach(card => console.log(card.question));
