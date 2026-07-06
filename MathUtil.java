package syncproject;

public class MathUtil {

    public static int sumTo(int n) {

        int sum = 0;

        for (int i = 0; i <= n; i++) {
            sum = sum + i;
        }

        return sum;
    }

}