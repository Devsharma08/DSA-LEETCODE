public class TowerOfHanoi {
    public static void solve(int n, char source, char auxiliary, char destination) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + source + " -> " + destination);
            return;
        }
        solve(n - 1, source, destination, auxiliary);
        System.out.println("Move disk " + n + " from " + source + " -> " + destination);
        solve(n - 1, auxiliary, source, destination);
    }

    public static void main(String[] args) {
        solve(4, 'A', 'B', 'C');
    }
}