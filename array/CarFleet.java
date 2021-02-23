package array;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/**
 * @author sarvo on 2/21/21.
 * N cars are going to the same destination along a one lane road.  The destination is target miles away.
 * Each car i has a constant speed speed[i] (in miles per hour), and initial position position[i] miles towards the target along the road.
 * A car can never pass another car ahead of it, but it can catch up to it, and drive bumper to bumper at the same speed.
 * <p>
 * The distance between these two cars is ignored - they are assumed to have the same position.
 * <p>
 * A car fleet is some non-empty set of cars driving at the same position and same speed.  Note that a single car is also a car fleet.
 * <p>
 * If a car catches up to a car fleet right at the destination point, it will still be considered as one car fleet.
 * <p>
 * How many car fleets will arrive at the destination?
 * <p>
 * Example 1:
 * <p>
 * Input: target = 12, position = [10,8,0,5,3], speed = [2,4,1,1,3]
 * Output: 3
 * Explanation:
 * The cars starting at 10 and 8 become a fleet, meeting each other at 12.
 * The car starting at 0 doesn't catch up to any other car, so it is a fleet by itself.
 * The cars starting at 5 and 3 become a fleet, meeting each other at 6.
 * Note that no other cars meet these fleets before the destination, so the answer is 3.
 */
public class CarFleet {

    public static void main(String[] args) {
        int[] position = {10, 8, 0, 5, 3};
        int[] speed = {2, 4, 1, 1, 3};
        System.out.println(carFleet(12, position, speed));
    }

    /**
     * If car that is ahead in position (smaller [8]) has time greater than car behind (greater [10]) in position, it forms one Fleet.
     */
    public static int carFleet(int target, int[] position, int[] speed) {

        // create map and sort cars by position in descending order.
        TreeMap<Double, Double> map = new TreeMap<>(Comparator.reverseOrder());

        int fleets = 0;
        double time = Double.MIN_VALUE;
        for (int i = 0; i < position.length; i++) {
            // key: position, value: speed
            map.put(Double.valueOf(position[i]), Double.valueOf(speed[i]));
        }

        for (Map.Entry<Double, Double> entry : map.entrySet()) {
            double distRem = target - entry.getKey();
            double carSpeed = entry.getValue();

            double tempTime = distRem / carSpeed;

            if (tempTime > time) {
                fleets++;
                time = tempTime;
            }
        }
        return fleets;
    }
}
