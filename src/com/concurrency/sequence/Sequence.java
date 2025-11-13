package com.concurrency.sequence;

import com.concurrency.constants.Constants;

import java.time.Duration;
import java.time.Instant;

public class Sequence {
    int primeNumbers = 1;

    public void checkPrime(int num) {
        boolean isPrime = true;
        int sqrt = (int)Math.sqrt(num);
        for (int i = 2; i <= sqrt; i++) {
            if (num % i == 0)
                return;
        }
        if(isPrime)
            primeNumbers++;
    }

    public void calculateTime() {
        Instant start = Instant.now();
        for (int i = 3; i < Constants.MAX_NUM;i+=2) {
            checkPrime(i);
        }
        Instant stop = Instant.now();
        System.out.println("Found " + primeNumbers + " which took " + Duration.between(start, stop).toMillis() + " ms");
    }
}
