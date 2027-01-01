package basicproblem.string;

public class JewelsAndStones_LeetCode771 {

    static void main() {


        String jewels = "aA";
        String stones = "aAAbbbb";

        int count = 0;

        for (char jew : jewels.toCharArray()) {
            for (char sto : stones.toCharArray()) {
                if (jew == sto) {
                    count++;
                }
            }
        }
//        System.out.println(count);


        String s = "Hello World";
        String temp = s.trim();

        String[] str = temp.split(" ");


        int len=0;
        for (int i = str.length - 1; i >= 0; i--) {

            len = str[i].length();
            break;

        }
        System.out.println(len);

    }
}
