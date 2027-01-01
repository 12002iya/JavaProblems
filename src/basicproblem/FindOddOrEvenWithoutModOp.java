package basicproblem;

import java.util.Scanner;

public class FindOddOrEvenWithoutModOp {
    static void main() {


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int inputNumber = sc.nextInt();

       if((inputNumber&1)==0) {
            System.out.println("input number is Even");
       }else{
           System.out.println("input number is Odd");
       }

    }
}
