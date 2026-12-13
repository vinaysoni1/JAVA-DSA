public class ExelSheetColmn {
    //Excel Sheet Column Title
     public  static  String convertToTitle(int columnNumber) {
        StringBuilder ans = new StringBuilder();
        while(columnNumber>0){
            columnNumber--;
            int rem = columnNumber%26;
            char ch = (char)('A' + rem);
            ans.append(ch);
            columnNumber /=26;

        }
        return ans.reverse().toString();

    }
    public static void main(String[] args) {

         System.out.println(convertToTitle(28));
    }
}
