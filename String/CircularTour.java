
public class CircularTour {
    public static void main(String[] args) {

        int gas[] = {4, 6, 7, 4};
        int cost[] = {6, 5, 3, 5};

        int total = 0;
        int balance = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {

            int diff = gas[i] - cost[i];

            total += diff;
            balance += diff;

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }

        if (total >= 0) {
            System.out.println(start);
        } else {
            System.out.println(-1);
        }
    }
}
