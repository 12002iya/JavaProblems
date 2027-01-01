package basicproblem;

import java.util.Scanner;

public class CheckDivisibility {
    static void main() {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number");
        int inputNumber = sc.nextInt();



        if(inputNumber%5==0 && inputNumber%11==0){
            System.out.println("The number is divisible by 5 and 11");
        }else{
            System.out.println("The number is not divisible by 5 and 11");
        }


    }
}
