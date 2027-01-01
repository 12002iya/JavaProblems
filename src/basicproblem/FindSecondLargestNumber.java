package basicproblem;

import java.util.Scanner;

public class FindSecondLargestNumber {

    static void main() {



        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the First Number");
        int firstNumber = sc.nextInt();
        System.out.println("Enter the Second Number");
        int secondNumber = sc.nextInt();
        System.out.println("Enter the third Number");
        int thirdNumber = sc.nextInt();


        if(firstNumber<=secondNumber && firstNumber<=thirdNumber){
            System.out.println("first Number is smallest"+firstNumber);
        }else if(secondNumber<=thirdNumber){
            System.out.println("Second Number is smallest"+secondNumber);
        }else{
            System.out.println("third Number is smallest"+thirdNumber);
        }




    }


}
