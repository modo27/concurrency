package com.concurrency.executor;

import com.concurrency.constants.Constants;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class MultiThreadingWithExecutorService {
    AtomicInteger totalPrimeNumbers = new AtomicInteger(0);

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
        ExecutorService executorService = Executors.newFixedThreadPool(numThreads);
        Instant start = Instant.now();
        int begin = 2;
        int end = Constants.MAX_NUM;
        int batch_size = (end - begin + 1) / numThreads;
        for (int i = begin; i <= end; i += batch_size) {
            int rangeStart = i;
            int rangeEnd = Math.min(i + batch_size - 1, end);
            executorService.execute(() -> {
                Instant startTime = Instant.now();
                int localCount = 0;
                for (int n = rangeStart; n <= rangeEnd; n++) {
                    if (checkPrime(n))
                        localCount++;
                }
                totalPrimeNumbers.getAndAdd(localCount);
                Instant endTime = Instant.now();
                System.out.printf("Thread %s finished range [%d - %d] in %d ms, primes=%d%n",
                        Thread.currentThread().getName(), rangeStart, rangeEnd, Duration.between(startTime, endTime).toMillis(), localCount);
            });
        }
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.HOURS);
        Instant stop = Instant.now();
        System.out.println("Found " + totalPrimeNumbers.get() + " which took " + Duration.between(start, stop).toMillis() + " ms");
    }
}
