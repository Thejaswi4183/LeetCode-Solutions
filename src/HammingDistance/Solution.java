package HammingDistance;

// Approach 1: XOR + Integer.bitCount
// Time: O(1) | Space: O(1)
class Solution {
    public int hammingDistance(int x, int y) {
        return Integer.bitCount(x ^ y);
    }
}


// Approach 2: Brian Kernighan's Algorithm
// Time: O(k) | Space: O(1)
/*
class Solution {
    public int hammingDistance(int x, int y) {
        int xor = x ^ y;
        int count = 0;

        while (xor != 0) {
            xor = xor & (xor - 1);
            count++;
        }

        return count;
    }
}
*/
