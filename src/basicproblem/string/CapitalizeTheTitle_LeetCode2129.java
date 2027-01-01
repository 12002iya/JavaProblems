package basicproblem.string;

public class CapitalizeTheTitle_LeetCode2129 {

    static void main() {


        String title = "First leTTeR of EACH Word";

        String[] str = title.split(" ");

        StringBuilder stringBuilder = new StringBuilder();

        for (String s : str) {

            if (s.length() == 1 || s.length() == 2) {

                String temp = s.toLowerCase();

                stringBuilder.append(temp).append(" ");;

            } else {


                String temp = String.valueOf(s.charAt(0));

                String temp1 = temp.toUpperCase();

                String sub = s.substring(1);

                String result = temp1 + sub.toLowerCase();

                stringBuilder.append(result).append(" ");

            }
        }

        System.out.println(stringBuilder.toString().trim());


    }
}
