package com.kmr;

import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public final class TestSSNGenerator {

    private TestSSNGenerator() {
    }

    /**
     * Approach-1 :
     *
     * Generates a test SSN based on ThreadLocalRandom.
     *  @return a random SSN
     */
    public static String generateSSN() {
        return build(ThreadLocalRandom.current());
    }

    /**
     * Approach-2:
     * Generates an SSN from the userId.
     *
     * @param userId the user id.
     * @return the SSN for the given userId.
     */
    public static String generateSSN(String userId) {
        Objects.requireNonNull(userId, "userId must not be null.");
        return build(new Random(userId.hashCode()));
    }

    private static String build(Random random) {
        int area = random.nextInt(899) + 1;
        int group = random.nextInt(99) + 1;
        int serial = random.nextInt(9999) + 1;
        return String.format("%03d-%02d-%04d", area, group, serial);
    }

    //Main method to call the methods
    public static void main(String[] args) {
        System.out.println(generateSSN());
        System.out.println(generateSSN("1211212"));
    }
}
