package slidingwindow;

/**
 * @author sarvo on 2/15/21.
 * <p>
 * There are several cards arranged in a row, and each card has an associated number of points The points are given in the integer array cardPoints.
 * In one step, you can take one card from the beginning or from the end of the row. You have to take exactly k cards.
 * Your score is the sum of the points of the cards you have taken.
 * <p>
 * Given the integer array cardPoints and the integer k, return the maximum score you can obtain.
 */
public class MaximumPointsYouCanObtainFromCards {

    public static void main(String[] args) {
        int[] cardPoints = new int[]{9, 7, 7, 9, 7, 7, 9};
        System.out.println(maxScore(cardPoints, 7));
    }

    public static int maxScore(int[] cardPoints, int k) {

        int leftScore = 0;
        for (int i = 0; i < k; i++) {
            leftScore = leftScore + cardPoints[i];
        }
        int maxScore = leftScore;
        int rightScore = 0;

        int len = cardPoints.length;
        for (int i = 0; i < k; i++) {
            rightScore = rightScore + cardPoints[len - 1 - i];
            leftScore = leftScore - cardPoints[k - i - 1];

            maxScore = Math.max(maxScore, leftScore + rightScore);
        }

        return maxScore;
    }
}
