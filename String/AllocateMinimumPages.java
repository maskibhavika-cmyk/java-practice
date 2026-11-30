 
 public class AllocateMinimumPages {
    
    public static void main(String[] args) {

        int[] pages = {12, 34, 67, 90};
        int students = 2;

        int start = 0;
        int end = 0;

        for (int i = 0; i < pages.length; i++) {
            start = Math.max(start, pages[i]);
            end += pages[i];
        }

        int ans = -1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            int count = 1;
            int sum = 0;

            for (int i = 0; i < pages.length; i++) {

                if (sum + pages[i] <= mid) {
                    sum += pages[i];
                }
                else {
                    count++;
                    sum = pages[i];
                }
            }

            if (count <= students) {
                ans = mid;
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        System.out.println(ans);
    }
}


