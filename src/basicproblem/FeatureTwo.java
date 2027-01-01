package basicproblem;

public class FeatureTwo {

    public static void main(String[] args) {

        int number = 12345;
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }

        System.out.println("hello this change from remote branch");


        System.out.println("hello this is my second change from remote brenach");
        System.out.println("Sum of digits: " + sum);
    }
}
