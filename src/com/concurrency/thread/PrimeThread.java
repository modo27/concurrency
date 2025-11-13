package com.concurrency.thread;

import com.concurrency.constants.Constants;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

public class PrimeThread extends Thread {
    private final AtomicInteger currentNum;
    private final AtomicInteger totalPrimeNumbers;

    public boolean checkPrime(int num) {
        boolean isPrime = true;
        int sqrt = (int) Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            if (num % i == 0)
                return false;
        }
        return isPrime;
    }

    public PrimeThread(AtomicInteger currentNum, AtomicInteger totalPrimeNumbers) {
        this.currentNum = currentNum;
        this.totalPrimeNumbers = totalPrimeNumbers;
    }

    public void run() {
        int localCount = 0;
        Instant startTime = Instant.now();
        while (true) {
            int n = currentNum.getAndIncrement();
            if(n > Constants.MAX_NUM)
                break;
            if(checkPrime(n)) {
                localCount++;
            }
        }
        totalPrimeNumbers.getAndAdd(localCount);
        Instant endTime = Instant.now();
        System.out.printf("%s finished in %d ms, primes=%d%n",
                getName(),
                Duration.between(startTime, endTime).toMillis(),
                localCount);
    }
}
