
abstract class Question {

    String questionText;
    final int maxMarks;

    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract int evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String text, int marks, String correctAnswer) {
        super(text, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    int evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            return maxMarks;
        }
        return 0;
    }
}

class DescriptiveQuestion extends Question {

    String expectedKeyword;

    DescriptiveQuestion(String text, int marks, String keyword) {
        super(text, marks);
        this.expectedKeyword = keyword;
    }

    @Override
    int evaluateAnswer(String answer) {
        if (answer.toLowerCase().contains(
                expectedKeyword.toLowerCase())) {
            return maxMarks;
        }
        return 0;
    }
}

public class OnlineExamination {
    public static void main(String[] args) {

        Question q1 = new MCQQuestion(
            "Which language is used for OOP?",
            5, "Java");

        Question q2 = new DescriptiveQuestion(
            "Explain inheritance in Java",
            10, "parent");

        q1.displayQuestion();
        System.out.println("Marks: " +
            q1.evaluateAnswer("Java"));

        System.out.println();

        q2.displayQuestion();
        System.out.println("Marks: " +
            q2.evaluateAnswer("Inheritance uses a parent class"));
    }
}
