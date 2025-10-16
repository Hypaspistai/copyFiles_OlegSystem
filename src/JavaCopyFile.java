import java.util.concurrent.atomic.AtomicInteger;

class Main {
    public static void main(String[] args) throws InterruptedException {
        new InterferenceExample().example();
    }
}

public class InterferenceThread extends Thread {
    private final InterferenceExample checker;
    private static int i;

    InterferenceThread(InterferenceExample checker) {
        this.checker = checker;
    }

    private void increment() {
        i++;
    }

    int getI() {
        return i;
    }

    public void run() {
        while (!checker.stop()) {
            increment();
        }
    }
}

class InterferenceExample {
    private static final int HUNDRED_MILLION = 1000000000;
    private final AtomicInteger counter = new AtomicInteger();

    boolean stop(){
        return counter.incrementAndGet() > HUNDRED_MILLION;
    }

    void example() throws InterruptedException {
        InterferenceThread thread1 = new InterferenceThread(this);
        InterferenceThread thread2 = new InterferenceThread(this);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("Expected: " + HUNDRED_MILLION);
        System.out.println("Result1: " + thread1.getI());
        System.out.println("Result2: " + thread2.getI());
    }
}