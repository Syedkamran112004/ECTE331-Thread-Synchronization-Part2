package syncproject;

public class ThreadB implements Runnable {

    private SharedData data;

    public ThreadB(SharedData data) {
        this.data = data;
    }

    public void run() {
        try {
            doB1();
            doB2();
            doB3();
        } catch (InterruptedException e) {
            System.out.println("Thread B interrupted");
        }
    }

    private void doB1() {
        data.B1 = MathUtil.sumTo(250);

        System.out.println("B1 finished = " + data.B1);
    }

    private void doB2() throws InterruptedException {
        data.waitForA1();

        int result = data.A1 + MathUtil.sumTo(200);
        data.setB2(result);

        System.out.println("B2 finished = " + result);
    }

    private void doB3() throws InterruptedException {
        data.waitForA2();

        int result = data.A2 + MathUtil.sumTo(400);
        data.setB3(result);

        System.out.println("B3 finished = " + result);
    }
}