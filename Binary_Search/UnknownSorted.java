//What if we dont know given array is sorted in ascending or descending way-
package Binary_Search;
class Main {
    public static void main(String[] args) {

        int[] arr = { 90, 75, 60, 45, 30, 15 }; // try ascending too
        int target = 45;
        int ans = orderAgnosticBinarySearch(arr, target);
        System.out.println(ans);
    }

    static int orderAgnosticBinarySearch(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        // check sorting order
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAsc) { // ascending order
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else { // descending order
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1; // not found
    }
}
