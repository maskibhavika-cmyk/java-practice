
public class TimeNeeded {
    public static void main(String[] args) {

        int tickets[] = {2, 3, 2};
        int k = 2;

        int time = 0;

        while (tickets[k] > 0) {

            for (int i = 0; i < tickets.length; i++) {

                if (tickets[i] > 0) {
                    tickets[i]--;
                    time++;
                }

                if (tickets[k] == 0) {
                    break;
                }
            }
        }

        System.out.println(time);
    }
}
