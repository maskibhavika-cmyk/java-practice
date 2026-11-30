
public class PeakIndexMountain {
    public static void main(String[] args) {

        int[] arr = {0, 2, 5, 3, 1};

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] < arr[mid + 1]) {
                start = mid + 1;
            }
            else {
                end = mid;
            }
        }

        System.out.println(start);
    }
}
