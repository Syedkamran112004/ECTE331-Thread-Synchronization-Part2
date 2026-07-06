package syncproject;

public class ThreadA implements Runnable {

    private SharedData data;

    public ThreadA(SharedData data) {
        this.data = data;
    }

    public void run() {
        try {
            doA1();
            doA2();
            doA3();
        } catch (InterruptedException e) {
            System.out.println("Thread A interrupted");
        }
    }

    private void doA1() {
        int result = MathUtil.sumTo(500);
        data.setA1(result);

        System.out.println("A1 finished = " + result);
    }

    private void doA2() throws InterruptedException {
        data.waitForB2();

        int result = data.B2 + MathUtil.sumTo(300);
        data.setA2(result);

        System.out.println("A2 finished = " + result);
    }

    private void doA3() throws InterruptedException {
        data.waitForB3();

        int result = data.B3 + MathUtil.sumTo(400);
        data.A3 = result;

        System.out.println("A3 finished = " + result);
    }
}