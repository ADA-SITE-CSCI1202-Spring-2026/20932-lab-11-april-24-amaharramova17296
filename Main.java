public class Main {
    static class MathTask implements Runnable {
        private int taskId;

        public MathTask(int taskId) {
            this.taskId = taskId;
        }

        @Override
        public void run() {
            long result = 0;
            int j = taskId + 1;

            for (int i = 0; i < 10_000_000; i++) {
                result += (long) i * i * i + (long) i * j;
            }

            System.out.println("Thread " + taskId + " finished with result: " + result);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        int coreCount = Runtime.getRuntime().availableProcessors();
        System.out.println("Available cores: " + coreCount);

        long startSingle = System.currentTimeMillis();

        Thread singleThread = new Thread(new MathTask(0));
        singleThread.start();
        singleThread.join();

        long endSingle = System.currentTimeMillis();
        System.out.println("Time with 1 thread: " + (endSingle - startSingle) + " ms");
        Thread[] threads = new Thread[coreCount];

        long start = System.currentTimeMillis();

        for (int i = 0; i < coreCount; i++) {
            threads[i] = new Thread(new MathTask(i));
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long end = System.currentTimeMillis();
        System.out.println("Time with " + coreCount + " threads: " + (end - start) + " ms");
    }
}