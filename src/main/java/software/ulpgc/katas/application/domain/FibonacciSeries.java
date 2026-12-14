package software.ulpgc.katas.application.domain;

public class FibonacciSeries {
    public static long[] calculate(int n) {
        long[] result = new long[n];
        long a = 0;
        long b = 1;

        for (int i = 0; i < n; i++) {
            result[i] = a;

            if (i < n - 1) {
                long next = a + b;
                a = b;
                b = next;
            }
        }

        return result;
    }
}