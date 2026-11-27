class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int[] f = new int[budget + 1];
        int mn = Integer.MAX_VALUE;

        for (int[] it : items) {
            int factor = it[0], price = it[1];
            mn = Math.min(mn, price);

            // copies from the first purchase of this item
            // (the purchased copy + free copies of every multiple-factor item)
            int cnt = 0;
            for (int[] other : items) {
                if (other[0] % factor == 0) {
                    cnt++;
                }
            }

            // 0/1 knapsack: first purchase of each item used at most once
            for (int b = budget; b >= price; b--) {
                f[b] = Math.max(f[b], f[b - price] + cnt);
            }
        }

        // spend i on first purchases, the rest on the cheapest item (1 copy each)
        int ans = 0;
        for (int i = 0; i <= budget; i++) {
            ans = Math.max(ans, f[i] + (budget - i) / mn);
        }
        return ans;
    }
}