package com.concurrency.thread;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

import static com.concurrency.constants.Constants.MAX_NUM;

public class MultiThreadingWithThreads {

    AtomicInteger currentNum = new AtomicInteger(2);
    AtomicInteger totalPrimeNums = new AtomicInteger(0);

    public boolean checkPrime(int num) {
        boolean isPrime = true;
        int sqrt = (int) Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            if (num % i == 0)
                return false;
        }
        return isPrime;
    }

    public void calculateTime() throws InterruptedException {
        int numThreads = 10;
        PrimeThread[] threads = new PrimeThread[numThreads];
        Instant start = Instant.now();

        for (int i = 0; i < numThreads; i++) {
            threads[i] = new PrimeThread(currentNum, totalPrimeNums);
            threads[i].start();
        }
        for(PrimeThread thread : threads) {
            thread.join();
        }
        Instant stop = Instant.now();

        System.out.printf(
                "Found %d primes between 2 and %d in %d ms%n",
                totalPrimeNums.get(),
                MAX_NUM,
                Duration.between(start, stop).toMillis()
        );
    }
}
