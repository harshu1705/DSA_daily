class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int i = 0;
        int count = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                // Condition 1: Check the right side first (Greedy choice)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i += 3;
                } 
                // Condition 2: If right is blocked, check the left side
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i++;
                } 
                // Condition 3: Both sides are blocked
                else {
                    return -1;
                }
            } else {
                // Current character is '.', move to the next index
                i++;
            }
        }

        return count;
    }
}
