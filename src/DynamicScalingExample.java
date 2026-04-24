class MathTask implements Runnable {
    private int id;

    public MathTask(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        long sum = 0;
        int j = id + 1;

        for (int i = 0; i < 10_000_000; i++) {
            sum += (long) i * i * i + i * j;
        }

        System.out.println("Thread " + id + " finished");
    }
}

public class DynamicScalingExample {
    public static void main(String[] args) throws InterruptedException {

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Available cores: " + cores);




        long start1 = System.currentTimeMillis();

        Thread t = new Thread(new MathTask(0));
        t.start();
        t.join();

        long end1 = System.currentTimeMillis();
        System.out.println("Time (1 thread): " + (end1 - start1) + " ms");






        Thread[] threads = new Thread[cores];

        long start2 = System.currentTimeMillis();

        for (int i = 0; i < cores; i++) {
            threads[i] = new Thread(new MathTask(i));
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        long end2 = System.currentTimeMillis();
        System.out.println("Time (" + cores + " threads): " + (end2 - start2) + " ms");
    }
}