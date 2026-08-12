package knowmaj;

public class Question {
    private int questionID;
    private int studentID; // 0 if public
    private int majorID;
    private String questionText;

    public Question(int questionID, int studentID, int majorID, String questionText) {
        this.questionID = questionID;
        this.studentID = studentID;
        this.majorID = majorID;
        this.questionText = questionText;
    }

    public int getQuestionID() { return questionID; }
    public int getStudentID() { return studentID; }
    public int getMajorID() { return majorID; }
    public String getQuestionText() { return questionText; }
}
