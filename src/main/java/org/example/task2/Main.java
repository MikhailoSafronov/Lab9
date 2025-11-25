package org.example.task2;

import java.util.Random;

public class Main {
    private static final int BUFFER_SIZE = 5;
    private static final int MESSAGES_TO_PROCESS = 100;

    public static void main(String[] args) {
        CircularBuffer buffer1 = new CircularBuffer(BUFFER_SIZE);
        CircularBuffer buffer2 = new CircularBuffer(BUFFER_SIZE);
        Random random = new Random();

        for (int i = 1; i <= 5; i++) {
            int threadId = i;
            Thread generator = new Thread(() -> {
                try {
                    while (true) {
                        String msg = "Потік №" + threadId + " згенерував повідомлення " + random.nextInt(1000);
                        buffer1.put(msg);
                        Thread.sleep(10);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            generator.setDaemon(true);
            generator.start();
        }

        for (int i = 1; i <= 2; i++) {
            int threadId = i;
            Thread translator = new Thread(() -> {
                try {
                    while (true) {
                        String msgFrom1 = buffer1.take();
                        String translatedMsg = "Потік №" + threadId + " переклав повідомлення: [" + msgFrom1 + "]";
                        buffer2.put(translatedMsg);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            translator.setDaemon(true);
            translator.start();
        }

        System.out.println("Головний потік починає вичитувати дані...");
        try {
            for (int i = 1; i <= MESSAGES_TO_PROCESS; i++) {
                String finalMsg = buffer2.take();
                System.out.println(i + ". " + finalMsg);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Головний потік завершив роботу. Програма зупиняється.");
    }
}