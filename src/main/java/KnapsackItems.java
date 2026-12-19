import java.util.Scanner;

/**
 * Рюкзак 0/1 с восстановлением ответа.
 *
 * Состояние: dp[i][w] — максимальная ценность, используя первые i предметов при вместимости w.
 * Переход: dp[i][w] = max(dp[i-1][w], dp[i-1][w - wt[i-1]] + val[i-1]) (второе — если wt[i-1] ≤ w).
 * Восстановление: идём с (n, W) назад; если dp[i][w] != dp[i-1][w], предмет i-1 взят, w -= wt[i-1].
 * Время O(n * W), память O(n * W) (нужна для восстановления).
 */
public class KnapsackItems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cap = sc.nextInt();

        int[] wt = new int[n];     // вес предмета
        long[] val = new long[n];  // ценность предмета
        for (int i = 0; i < n; i++) {
            wt[i] = sc.nextInt();
            val[i] = sc.nextLong();
        }

        // dp[i][w] — максимум ценности из первых i предметов при вместимости w
        long[][] dp = new long[n + 1][cap + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= cap; w++) {
                // вариант 1: не берём предмет i-1
                dp[i][w] = dp[i - 1][w];
                // вариант 2: берём его, если он влезает
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - wt[i - 1]] + val[i - 1]);
                }
            }
        }

        // восстановление: какие предметы взяли
        boolean[] taken = new boolean[n];
        int w = cap;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                taken[i - 1] = true;
                w -= wt[i - 1];
            }
        }

        // собираем индексы по возрастанию через пробел
        String result = "";
        for (int i = 0; i < n; i++) {
            if (taken[i]) {
                result = result + i + " ";
            }
        }

        System.out.println(dp[n][cap]);
        System.out.println(result.trim()); // если ничего не взято — пустая строка
    }
}
