    package org.example.task1;

    import java.util.Random;
    import java.util.concurrent.ExecutorService;
    import java.util.concurrent.Executors;
    import java.util.concurrent.TimeUnit;

    public class Main {
        private static final int NUM_ACCOUNTS = 100;
        private static final int INITIAL_BALANCE = 1000;
        private static final int NUM_THREADS = 2000;

        public static void main(String[] args) throws InterruptedException {
            Bank bank = new Bank();
            Account[] accounts = new Account[NUM_ACCOUNTS];

            for (int i = 0; i < NUM_ACCOUNTS; i++) {
                accounts[i] = new Account(INITIAL_BALANCE);
            }

            long initialTotal = bank.getTotalBalance(accounts);
            System.out.println("Start Balance: " + initialTotal);

            ExecutorService executor = Executors.newCachedThreadPool();
            Random random = new Random();

            for (int i = 0; i < NUM_THREADS; i++) {
                executor.submit(() -> {
                    for (int j = 0; j < 100; j++) {
                        int fromIdx = random.nextInt(NUM_ACCOUNTS);
                        int toIdx = random.nextInt(NUM_ACCOUNTS);
                        int amount = random.nextInt(10);

                        if (fromIdx != toIdx) {
                            bank.transfer(accounts[fromIdx], accounts[toIdx], amount);
                        }
                    }
                });
            }

            executor.shutdown();
            executor.awaitTermination(1, TimeUnit.MINUTES);

            long finalTotal = bank.getTotalBalance(accounts);
            System.out.println("Final Balance: " + finalTotal);

            if (initialTotal == finalTotal) {
                System.out.println("SUCCESS: Balances match.");
            } else {
                System.err.println("FAILURE: Money lost or gained!");
            }
        }
    }