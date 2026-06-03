import java.util.Arrays;

public class merge2 {

    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 4, 2, 1};

        mergesort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }

    static void mergesort(int[] arr, int start, int end) {

        // base condition
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        // left half
        mergesort(arr, start, mid);

        // right half
        mergesort(arr, mid + 1, end);

        // merge both halves
        merge(arr, start, mid, end);
    }

    static void merge(int[] arr, int start, int mid, int end) {

        int[] temp = new int[end - start + 1];

        int i = start;
        int j = mid + 1;
        int k = 0;

        // compare and store
        while (i <= mid && j <= end) {

            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // remaining left part
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // remaining right part
        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // copy back to original array
        for (int l = 0; l < temp.length; l++) {
            arr[start + l] = temp[l];
        }
    }
}
