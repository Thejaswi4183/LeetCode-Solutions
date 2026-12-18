package NumberOfBoomerangs;

import java.util.HashMap;

class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int ans = 0;

        for (int i = 0; i < points.length; i++) {
            HashMap<Long, Integer> map = new HashMap<>();

            for (int j = 0; j < points.length; j++) {
                if (i == j) continue;

                long dx = (long) points[i][0] - points[j][0];
                long dy = (long) points[i][1] - points[j][1];

                long dist = dx * dx + dy * dy;

                map.put(dist, map.getOrDefault(dist, 0) + 1);
            }

            for (int count : map.values()) {
                ans += count * (count - 1);
            }
        }

        return ans;
    }
}
