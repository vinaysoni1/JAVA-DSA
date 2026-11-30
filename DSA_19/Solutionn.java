 class Solutionn {
    public static void getPermutation(int n, int Permutation) {

        String str = String.valueOf(n);

        if (n== -1) {
            System.out.println(Permutation);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            int curdigit = str.charAt(i) - '0';
            String newString = str.substring(0, i) + str.substring(i + 1);
            int newNum = newString.isEmpty() ? -1 : Integer.parseInt(newString);

            getPermutation(newNum, Permutation*10 + curdigit);

        }
    }

    public static void main(String[] args) {
     int n=123;
    getPermutation(n, 0);
    }
}
