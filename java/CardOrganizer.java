import java.util.List;

/**
 * أي كلاس مسؤول عن ترتيب الكارد
 * لازم يطبّق هذه الواجهة
 */
public interface CardOrganizer {

    /**
     * هذه الدالة مسؤولة عن ترتيب الكارد
     * تدخل لها قائمة  (cards)
     * وترجع نفس الكارد لكن بترتيب جديد
     */
    List<Card> organize(List<Card> cards);
}
