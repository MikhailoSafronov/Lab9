package org.example.task1;

public class Bank {

    public void transfer(Account from, Account to, int amount) {
        if (from.getId() == to.getId()) return;

        Account firstLock = from.getId() < to.getId() ? from : to;
        Account secondLock = from.getId() < to.getId() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                }
            }
        }
    }

    public long getTotalBalance(Account[] accounts) {
        long total = 0;
        for (Account account : accounts) {
            synchronized (account) {
                total += account.getBalance();
            }
        }
        return total;
    }
}