public class Que_4 {

    // find the number of way in which you can invite n people to your party single
    // in pair
    public static int callGuest(int n) {
        if (n <= 1) {
            return 1;
        }

        // single
        int way1 = callGuest(n - 1);

        // pair
        int way2 = (n - 1) * callGuest(n - 2);

        return way1 + way2;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(callGuest(n));
    }
}
