public class TriviaCountdown implements Runnable {

    public boolean timeUp = false;

    @Override
    public void run() {
        try {
            Thread.sleep(10_000);   // 10 seconds
            timeUp = true;
            System.out.println("You did not answer on time!");

        } catch (InterruptedException e) {
            // timer stopped early because user answered
        }
    }
}

/*public class TriviaCountdown implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {//to count to 10

            try {
                Thread.sleep(1000);//in milliseconds
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted");
            }

            if (i == 10) {
                System.out.println("Time's up!");//when time is up
                System.exit(0);
            }
        }
    }
}*/
