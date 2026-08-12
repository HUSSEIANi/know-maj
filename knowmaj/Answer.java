package knowmaj;

import java.sql.Timestamp;

public class Answer {
    private int answerID;
    private int questionID;
    private int expID; // 0 if public
    private String answerText;
    private Timestamp answeredAt;

    public Answer() {
    }

    public Answer(int answerID, int questionID, int expID, String answerText) {
        this.answerID = answerID;
        this.questionID = questionID;
        this.expID = expID;
        this.answerText = answerText;
    }

    public int getAnswerID() { return answerID; }
    public int getQuestionID() { return questionID; }
    public int getExpID() { return expID; }
    public String getAnswerText() { return answerText; }
    public Timestamp getAnsweredAt() { return answeredAt; }

    public void setAnswerID(int answerID) { this.answerID = answerID; }
    public void setQuestionID(int questionID) { this.questionID = questionID; }
    public void setExpID(int expID) { this.expID = expID; }
    public void setAnswerText(String answerText) { this.answerText = answerText; }
    public void setAnsweredAt(Timestamp answeredAt) { this.answeredAt = answeredAt; }
}
