import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionService() {

        questions[0] = new Question(1,
                "What is the capital of France?",
                "Berlin", "London", "Paris", "Madrid", "3");

        questions[1] = new Question(2,
                "What is 2 + 2?",
                "4", "22", "3", "5", "1");

        questions[2] = new Question(3,
                "What is the largest planet in our solar system?",
                "Earth", "Jupiter", "Mars", "Saturn", "3");

        questions[3] = new Question(4,
                "Who wrote 'Romeo and Juliet'?",
                "Shakespeare", "Hemingway", "Tolkien", "Dickens", "1");

        questions[4] = new Question(5,
                "What is the boiling point of water?",
                "80°C", "90°C", "100°C", "70°C", "3");
    }

    public void playQuiz() {
        Scanner sc = new Scanner(System.in);
        int i = 0;

        for (Question q : questions) {
            System.out.println("\nQuestion " + q.getId() + ": " + q.getQuestion());
            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());

            System.out.print("Your answer: ");
            selection[i] = sc.nextLine();
            i++;
        }

        System.out.println("\nYour Answers:");
        for (String s : selection) {
            System.out.println(s);
        }
    }
    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question que = questions[i];
            String answer = que.getAnswer();
            String userAnswer = selection[i];
            if (answer.equals(userAnswer)) {
                score++;
            }
        }
        System.out.println("\nYour total score is: " + score + " out of " + questions.length);
    }
}
