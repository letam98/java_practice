package SearchingAlgoritm;

public class PeakElement {
    public static void main(String[] args) {
        int arr[] = {1, 2, 45, 3, 49};

        int peakIndex = PeakElem(arr);
        System.out.println("Peak Index = " + peakIndex);
        System.out.println("Peak Value = " + arr[peakIndex]);
    }

    private static int PeakElem(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < arr[mid + 1]) {
                // Peak lies on right side
                low = mid + 1;
            } else {
                // Peak lies on left side (including mid)
                high = mid;
            }
        }
        return low; // or high (both same)
    }
}