
public class CelebrityProblem {
    public static void main(String[] args) {

        int n = 3;

        int M[][] = {
            {0, 1, 0},
            {0, 0, 0},
            {0, 1, 0}
        };

        int celebrity = -1;

        for (int i = 0; i < n; i++) {

            boolean knowsNobody = true;
            boolean everyoneKnows = true;

            for (int j = 0; j < n; j++) {

                if (i != j) {

                    if (M[i][j] == 1) {
                        knowsNobody = false;
                    }

                    if (M[j][i] == 0) {
                        everyoneKnows = false;
                    }
                }
            }

            if (knowsNobody && everyoneKnows) {
                celebrity = i;
                break;
            }
        }

        System.out.println(celebrity);
    }
}
