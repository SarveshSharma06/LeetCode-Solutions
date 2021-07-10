package array;

/**
 * @author sarvo on 3/5/21..
 * <p>
 * On an infinite plane, a robot initially stands at (0, 0) and faces north. The robot can receive one of three instructions:
 * <p>
 * "G": go straight 1 unit;
 * "L": turn 90 degrees to the left;
 * "R": turn 90 degrees to the right.
 * The robot performs the instructions given in order, and repeats them forever.
 * <p>
 * Return true if and only if there exists a circle in the plane such that the robot never leaves the circle.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: instructions = "GGLLGG"
 * Output: true
 * Explanation: The robot moves from (0,0) to (0,2), turns 180 degrees, and then returns to (0,0).
 * When repeating these instructions, the robot remains in the circle of radius 2 centered at the origin.
 * Example 2:
 * <p>
 * Input: instructions = "GG"
 * Output: false
 * Explanation: The robot moves north indefinitely.
 */
public class RobotBoundedInCircle {

    public static void main(String[] args) {
        System.out.println(isRobotBounded("GL"));
    }

    /**
     * dir = 0 means North;
     * dir = 1 means east;
     * dir = 2 means south;
     * dir = 3 means west;
     * and x = 0 and y=0 initially.
     */

    public static boolean isRobotBounded(String instructions) {

        int x = 0, y = 0;
        int dir = 0;

        for (Character c : instructions.toCharArray()) {

            // we start from North. Each Left will increment direction by 1
            if (c == 'L') {
                dir++;

                if (dir == 4) {
                    dir = 0;
                }
            } else if (c == 'R') {
                dir--;
                if (dir == -1) {
                    dir = 3;
                }
            } else {
                if (dir == 0) {
                    y++;
                } else if (dir == 1) {
                    x--;
                } else if (dir == 2) {
                    y--;
                } else { //dir ==3
                    x++;
                }
            }

        }

        // robot returns to org position
        if (x == 0 || y == 0) {
            return true;
        }

        // robot not facing initial direction i.e. North
        if (dir != 0) {
            return true;
        }

        return false;
    }
}
