package syncproject;

public class MainApp {

    public static void main(String[] args) {

        int numberOfTests = 1000;
        int errorCount = 0;

        for (int i = 1; i <= numberOfTests; i++) {

            SharedData data = new SharedData();

            Thread threadA = new Thread(new ThreadA(data));
            Thread threadB = new Thread(new ThreadB(data));

            threadA.start();
            threadB.start();

            try {
                threadA.join();
                threadB.join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }

            if (data.A1 != 125250 || data.B1 != 31375 ||
                data.B2 != 145350 || data.A2 != 190500 ||
                data.B3 != 270700 || data.A3 != 350900) {

                errorCount++;
            }
        }

        System.out.println();
        System.out.println("========== TEST RESULTS ==========");
        System.out.println("Total iterations : " + numberOfTests);
        System.out.println("Errors detected  : " + errorCount);

        if (errorCount == 0) {
            System.out.println("Synchronization Status : PASS");
        } else {
            System.out.println("Synchronization Status : FAIL");
        }
    }
}