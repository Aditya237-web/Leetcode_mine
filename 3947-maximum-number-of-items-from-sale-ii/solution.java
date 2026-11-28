import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // cnt[v] = number of items with factor v
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;

        // mul[f] = number of items whose factor is a multiple of f
        int[] mul = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            int s = 0;
            for (int m = f; m <= n; m += f) s += cnt[m];
            mul[f] = s;
        }

        // sort items by price (price and index packed into one long)
        long[] order = new long[n];
        long pmin = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            order[i] = ((long) items[i][1] << 17) | i;
            pmin = Math.min(pmin, items[i][1]);
        }
        Arrays.sort(order);

        long B = budget;
        long k = 0, spent = 0;

        for (int t = 0; t < n; t++) {
            int idx = (int) (order[t] & ((1 << 17) - 1));
            long price = items[idx][1];
            if (price >= 2 * pmin) break;          // no gain from value-2 copies anymore

            long g = mul[items[idx][0]] - 1;       // free targets for this item
            long c = Math.min(g, (B - spent) / price);
            spent += c * price;
            k += c;
            if (c < g) break;                      // budget can't cover more
        }

        long ans = 2 * k + (B - spent) / pmin;
        return (int) Math.max(ans, B / pmin);
    }
}