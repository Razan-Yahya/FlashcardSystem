public class Card {
    //متغير يخزن نص السؤال الموجود في الكارد
    private String question; 

    // المتغير يخزن اخر جواب لطالب
    // true  = الطالب جاوب غلط 
    // false = الطالب جاوب صح
    private boolean answeredIncorrectlyLastRound;
/**
     *  يسوي كارد جديد
     * question : السؤال المكتوب في الكرت
     * answeredIncorrectlyLastRound : هل الكرت كان غلط؟
     */
    public Card(String question, boolean answeredIncorrectlyLastRound) {
        this.question = question;
        this.answeredIncorrectlyLastRound = answeredIncorrectlyLastRound;
    }

    /**
     * هذه الدالة ترجع لنا:
     * true  إذا الكرت كان غلط في آخر جولة
     * false إذا كان صح
     */
    public boolean wasAnsweredIncorrectlyLastRound() {
        return answeredIncorrectlyLastRound;
    }

    /**
     * هذه الدالة ترجع نص السؤال الموجود في الكارد
     */
    public String getQuestion() {
        return question;
    }  
}
