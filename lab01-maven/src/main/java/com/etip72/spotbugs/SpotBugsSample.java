package com.etip72.spotbugs;

/**
 * Дополнительное задание Maven: класс с дефектом для {@code mvn spotbugs:check}.
 */
public final class SpotBugsSample {

    private SpotBugsSample() {
    }

    @SuppressWarnings("unused")
    public static int lengthWithoutNullCheck(String value) {
        return value.length();
    }
}
