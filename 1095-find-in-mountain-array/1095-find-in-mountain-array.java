/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {

        int n = mountainArr.length();
        int start = 0;
        int end = n - 1;

        // Step 1: Find peak
        while (start < end) {
            int mid = start + (end - start) / 2;

            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                start = mid + 1;
            }
            else {
                end = mid;
            }
        }

        int peak = start;

        // Step 2: Search left side (ascending)
        start = 0;
        end = peak;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < mountainArr.get(mid)) {
                end = mid - 1;
            }
            else if (target > mountainArr.get(mid)) {
                start = mid + 1;
            }
            else {
                return mid;
            }
        }

        // Step 3: Search right side (descending)
        start = peak + 1;
        end = n - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < mountainArr.get(mid)) {
                start = mid + 1;
            }
            else if (target > mountainArr.get(mid)) {
                end = mid - 1;
            }
            else {
                return mid;
            }
        }

        return -1;
    }
}
