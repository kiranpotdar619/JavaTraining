package packg1;

public class Staircase {

    // Function to calculate number of ways to reach the nth stair
    public static int countWays(int n) {
        if (n == 0 || n == 1)
            return 1;
        return countWays(n - 1) + countWays(n - 2);
    }

    public static void main(String[] args) {
        int stairs = 3;
        int ways = countWays(stairs);
        System.out.println("Number of ways to reach the " + stairs + "rd stair: " + ways);
    }
}
