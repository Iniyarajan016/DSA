
class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int l = 0, r = k - 1, count = 0;
        int sum = 0;

        while (l <= r) {
            sum += arr[l++];
        }

        if (sum / k >= threshold) {
            count++;
        }

        while (r + 1 < arr.length) {
            sum = sum - arr[l - k] + arr[r + 1];
            l++;
            r++;

            if (sum / k >= threshold) {
                count++;
            }
        }

        return count;
    }
}
