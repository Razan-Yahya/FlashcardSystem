import java.util.ArrayList;
import java.util.List;

/**
 * هذا الكلاس مسؤول عن ترتيب الكارد
 * الكارد اللي كانت غلط في آخر جولة تطلع أول
 * الكارد الصح تجي بعدها
 * بدون تغيير ترتيب الكارد داخل كل مجموعة
 */
public class RecentMistakesFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {

        // قائمة جديدة للكارد الغلط
        List<Card> incorrectCards = new ArrayList<>();

        // قائمة جديدة للكارد الصح
        List<Card> correctCards = new ArrayList<>();

        // نمشي على كل كارد في القائمة الأصلية
        for (Card card : cards) {

            // إذا الكارد كان غلط في آخر جولة
            if (card.wasAnsweredIncorrectlyLastRound()) {
                // نضيفه لقائمة الغلط
                incorrectCards.add(card);
            } else {
                // غير كذا نضيفه لقائمة الصح
                correctCards.add(card);
            }
        }

        // ندمج القائمتين في قائمة وحدة
        List<Card> result = new ArrayList<>();

        // 1 : نضيف الكارد الغلط
        result.addAll(incorrectCards);

        // 2 : نضيف الكارد الصح
        result.addAll(correctCards);

        // نرجع القائمة المرتبة
        return result;
    }
}
