import java.util.Scanner;

/**
 * Разбиение на две группы с равной суммой.
 *
 * Состояние: dp[s] — можно ли набрать сумму s из некоторого подмножества.
 * Переход: для каждого элемента a (s идёт вниз): dp[s] |= dp[s - a]; dp[0] = true.
 * Ответ YES, если сумма чётна и dp[sum/2] == true.
 * Время O(n * sum) (sum ≤ 200000, итого ≤ 2*10^7), память O(sum/2).
 */
public class EqualPartition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }

        // нечётную сумму нельзя поделить пополам
        if (sum % 2 != 0) {
            System.out.println("NO");
            return;
        }

        int half = sum / 2;
        // dp[s] = true, если можно набрать сумму s
        boolean[] dp = new boolean[half + 1];
        dp[0] = true;
        for (int x : a) {
            // идём с конца, чтобы один элемент не использовался дважды
            for (int s = half; s >= x; s--) {
                if (dp[s - x]) {
                    dp[s] = true;
                }
            }
        }

        if (dp[half]) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
