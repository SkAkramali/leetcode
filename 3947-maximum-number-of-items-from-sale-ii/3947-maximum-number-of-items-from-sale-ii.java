import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] gain = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;

            int count = 0;

            for (int multiple = f; multiple <= n; multiple += f) {
                count += freq[multiple];
            }

            gain[f] = count - 1;
        }
        List<int[]> special = new ArrayList<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (gain[factor] > 0 && price < 2 * minPrice) {
                special.add(new int[]{price, gain[factor]});
            }
        }
        special.sort((a, b) -> Integer.compare(a[0], b[0]));

        int answer = 0;

        for (int[] opportunity : special) {
            int price = opportunity[0];
            int count = opportunity[1];

            if (budget < price) break;

            int canBuy = Math.min(count, budget / price);

            budget -= canBuy * price;
            answer += canBuy * 2;
        }
        answer += budget / minPrice;

        return answer;
    }
}