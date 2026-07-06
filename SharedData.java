package syncproject;

public class SharedData {

    public int A1, A2, A3;
    public int B1, B2, B3;

    private boolean a1Done = false;
    private boolean b2Done = false;
    private boolean a2Done = false;
    private boolean b3Done = false;

    public synchronized void setA1(int value) {
        A1 = value;
        a1Done = true;
        notifyAll();
    }

    public synchronized void waitForA1() throws InterruptedException {
        while (!a1Done) {
            wait();
        }
    }

    public synchronized void setB2(int value) {
        B2 = value;
        b2Done = true;
        notifyAll();
    }

    public synchronized void waitForB2() throws InterruptedException {
        while (!b2Done) {
            wait();
        }
    }

    public synchronized void setA2(int value) {
        A2 = value;
        a2Done = true;
        notifyAll();
    }

    public synchronized void waitForA2() throws InterruptedException {
        while (!a2Done) {
            wait();
        }
    }

    public synchronized void setB3(int value) {
        B3 = value;
        b3Done = true;
        notifyAll();
    }

    public synchronized void waitForB3() throws InterruptedException {
        while (!b3Done) {
            wait();
        }
    }
}