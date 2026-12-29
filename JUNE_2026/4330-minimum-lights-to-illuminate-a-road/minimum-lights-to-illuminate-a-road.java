class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark all intervals covered by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Compute prefix sums to determine which positions are already visible
        boolean[] isLit = new boolean[n];
        int activeBulbs = 0;
        for (int i = 0; i < n; i++) {
            activeBulbs += diff[i];
            if (activeBulbs > 0) {
                isLit[i] = true;
            }
        }

        // 2. Greedily place new bulbs (reach = 1) for unlit positions
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (isLit[i]) {
                i++;
            } else {
                // Place a bulb at i + 1 to cover [i, i + 1, i + 2]
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;
    }
}
