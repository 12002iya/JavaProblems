package basicproblem;

import java.util.Scanner;

public class Problem01 {

    static void main() {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the First Number");
        int firstNumber = sc.nextInt();
        System.out.println("Enter the Second Number");
        int secondNumber = sc.nextInt();
        System.out.println("Enter the third Number");
        int thirdNumber = sc.nextInt();


        if (firstNumber >= secondNumber && firstNumber >= thirdNumber) {
            System.out.println("Largest Number is " + firstNumber);
        } else if (secondNumber >= thirdNumber) {
            System.out.println("Largest Number is " + secondNumber);
        } else {
            System.out.println("Largest Number is " + thirdNumber);
        }


    }
}
