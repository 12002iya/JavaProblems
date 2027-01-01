package basicproblem;

import java.util.Scanner;

public class SwapTwoNumber {
    static void main() {




        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number");
        int firstNumber = sc.nextInt();
        System.out.println("Enter the Second Number");
        int secondNumber = sc.nextInt();

        System.out.println("before swap " + " " + firstNumber + " " + secondNumber);

        int tempNumber = firstNumber;
        firstNumber = secondNumber;
        secondNumber = tempNumber;

        System.out.println("after swap " + " " + firstNumber + " " + secondNumber);


    }
}
