import java.util.Scanner;

public class TriviaClass {

    public static void main(String[] args) {

        //questions
        String[] questions = {
                "What is the largest ocean on earth?",
                "How many dwarves were in Snow white?",
                "What is the official animal of Scotland",
                "Who is known as the father of computers?",
                "What is the currency of Kenya?"
        };

        //options
        String[][] options = {
                {"1. Indian Ocean", "2. The Atlantic Ocean", "3. Pacific Ocean"},
                {"1. Seven", "2. Four", "3. Thirty"},
                {"1. Horse", "2. Unicorn", "3. Zebra"},
                {"1. Steve Jobs", "2. Bill Gates", "3. Charles Babbage"},
                {"1. Yen", "2. Shilling", "3. Dirham"}
        };

        int[] answers = {3, 1, 2, 3, 2};//the right answers

        Scanner scanner = new Scanner(System.in);
        int score = 0;

        System.out.println("Welcome to the Java Trivia Game!");

        for (int i = 0; i < questions.length; i++) {//for loop to display all questions in array

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {//to display the options
                System.out.println(option);
            }

            System.out.println("(Please answer within 10 seconds)");

            //timer
            TriviaCountdown timer = new TriviaCountdown();
            Thread timerThread = new Thread(timer);
            timerThread.start();

            int guess = -1; //holds the answer temporarily
            long start = System.currentTimeMillis();//time the question starts

            // Wait for user input OR timeout
            while (!timer.timeUp && guess == -1) {
                if (scanner.hasNextInt()) {
                    guess = scanner.nextInt();
                    timerThread.interrupt();  // stop timer
                }
            }

            // is the answer correct/wrong
            if (guess == answers[i]) {
                System.out.println("CORRECT!");
                score++;
            } else {
                System.out.println("WRONG!");
            }

            if (scanner.hasNextLine()) scanner.nextLine(); // clean buffer
        }

        System.out.println("\nYour final score: " + score + " out of " + questions.length);
        scanner.close();
    }
}
