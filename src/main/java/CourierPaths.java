import java.util.Scanner;

/**
 * Количество путей курьера из левого верхнего угла в правый нижний (только вправо/вниз).
 *
 * Состояние: dp[i][j] — число путей из (0,0) в клетку (i,j).
 * Переход: dp[i][j] = 0, если клетка '#', иначе dp[i-1][j] + dp[i][j-1]; dp[0][0] = 1.
 * Время O(rows * cols), память O(cols) (храним одну строку).
 */
public class CourierPaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        // dp[j] — число путей до клетки j в текущей строке
        long[] dp = new long[cols];
        for (int i = 0; i < rows; i++) {
            String line = sc.next();
            for (int j = 0; j < cols; j++) {
                if (line.charAt(j) == '#') {
                    dp[j] = 0;
                } else if (i == 0 && j == 0) {
                    dp[j] = 1;
                } else if (j > 0) {
                    // dp[j] — значение сверху (предыдущая строка), dp[j-1] — слева (текущая строка)
                    dp[j] = dp[j] + dp[j - 1];
                }
                // при j == 0 остаётся только значение сверху, оно уже лежит в dp[0]
            }
        }
        System.out.println(dp[cols - 1]);
    }
}
