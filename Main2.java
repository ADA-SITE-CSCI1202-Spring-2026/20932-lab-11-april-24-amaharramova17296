public class Main2 {
    static class SharedResource {
        private int value;
        private boolean bChanged = false;

        public synchronized int get() {
            while (!bChanged) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); 
                }
            }

            int temp = value;  
            bChanged = false;
            notifyAll();        

            return temp;
        }

        public synchronized void set(int value) {
            while (bChanged) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); 
                }
            }

            this.value = value;
            bChanged = true;
            notifyAll();        
        }
    }

    static class Producer implements Runnable {
        private SharedResource resource;

        public Producer(SharedResource resource) {
            this.resource = resource;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                resource.set(i);
                System.out.println("Produced: " + i);
            }
        }
    }

    static class Consumer implements Runnable {
        private SharedResource resource;

        public Consumer(SharedResource resource) {
            this.resource = resource;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                int value = resource.get();
                System.out.println("Consumed: " + value);
            }
        }
    }

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread producer = new Thread(new Producer(resource));
        Thread consumer = new Thread(new Consumer(resource));

        consumer.start(); 
        producer.start();
    }
}