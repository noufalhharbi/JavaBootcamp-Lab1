import java.util.Scanner;

public class Lab1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        // Q1
        /*
        System.out.println("This code will show 5 arithmetic operations between 2 numbers.");
        System.out.print("Enter first number: ");
        int firstNumber = input.nextInt();
        System.out.print("Enter second number: ");
        int secondNumber = input.nextInt();
        System.out.println(firstNumber + " + " + secondNumber + " = " + (firstNumber + secondNumber) );
        System.out.println(firstNumber + " - " + secondNumber + " = " + (firstNumber - secondNumber) );
        System.out.println(firstNumber + " * " + secondNumber + " = " + (firstNumber * secondNumber) );
        System.out.println(firstNumber + " / " + secondNumber + " = " + (firstNumber / secondNumber) );
        System.out.println(firstNumber + " mod " + secondNumber + " = " + (firstNumber % secondNumber) );
        */

        // Q2
        /*
        System.out.println("Please enter the number you would like to find its multiplication table up to 10.");
        int number1 = input.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(number1 + " * " + i + " = " + (number1 * i) );
        }
        */

        // Q3
        /*
        System.out.print("Please enter the radius of a circle to find the circle area and Perimeter: ");
        double radius = input.nextDouble();
        System.out.println("Perimeter is = " + (2* radius * Math.PI));
        System.out.println("Area is = " + ( ( radius * radius ) * Math.PI));
        */

        // Q4
        /*
        System.out.println("Enter the count of numbers you want to find their average:");
        int count = input.nextInt();
        double total = 0;
        for (int i = 1; i <= count; i++) {
            System.out.println("Enter an integer: ");
            double newNum = input.nextInt();
            total = total + newNum;
        }
        System.out.println("The average is:" + (total/count));
        */

        // Q5
        /*
        System.out.println("This program adds the first two integers together, and then determines whether the sum is equal to the third integer.");
        System.out.println("Input the first integer: ");
        int first = input.nextInt();
        System.out.println("Input the second integer: ");
        int second = input.nextInt();
        System.out.println("Input the third integer: ");
        int third = input.nextInt();
        boolean areEqual = false;
        int firstAndSecond = first + second;
        if (firstAndSecond == third) areEqual = true;
        System.out.println("The result is:" + areEqual);
        */

        // Q6
        /*
        System.out.println("This program find a reverse of a word.");
        System.out.print("Input a word: " );
        String word = input.nextLine();
        StringBuilder reverseWord = new StringBuilder(word);
        System.out.print("Reverse word: " + reverseWord.reverse());
        */

        // Q7
        /*
        System.out.println("Enter a number to check if it is odd or even:");
        int numberEntered = input.nextInt();
        if (numberEntered % 2 == 0) {
            System.out.print("The number is Even");
        }
        else {
            System.out.print("The number is Odd");
        }
        */

        // Q8
        /*
        System.out.println("Enter temperature in Centigrade: ");
        double temperature = input.nextDouble();
        double temperatureInF = temperature * 1.8 + 32;
        System.out.println("The temperature in Fahrenheit is " + temperatureInF);
        */

        // Q9
        /*
        System.out.print("Input a string: ");
        String str = input.nextLine();
        System.out.print("Input a number (index) to find which character in it: ");
        int numIndex = input.nextInt();
        System.out.print(str.charAt(numIndex));

         */


        // Q10
        /*
        System.out.print("Enter Width of the rectangle: ");
        double width = input.nextDouble();
        System.out.print("Enter Height of the rectangle: ");
        double height = input.nextDouble();
        System.out.println("Are is " + width + " * " + height + " = " + (width * height));
        System.out.println("Perimeter is " + 2 + " * " + "(" + width + " + " + height + ")" + " = " + (2 *(height +width) ));
        */

        // Q11
        /*
        System.out.println("This program compares two numbers.");
        System.out.println("Input first integer: ");
        int firstInt = input.nextInt();
        System.out.println("Input second integer: ");
        int secondInt = input.nextInt();
        if (firstInt == secondInt) {
            System.out.println(firstInt + " == " + secondInt);
        }
        else {
            System.out.println(secondInt + " != " + firstInt);
        }
        if (firstInt < secondInt) {
            System.out.println(firstInt + " < " + secondInt);
        }
        else {
            System.out.println(secondInt + " > " + firstInt);
        }
        if (firstInt >= secondInt) {
            System.out.println(firstInt + " >= " + secondInt);
        }
        else  {
            System.out.println(secondInt + " <= " + firstInt);
        }
        */

        // Q12
        /*
        System.out.print("Input seconds: ");
        int seconds = input.nextInt();
        int hours = seconds / 3600 ;
        int minutes = ( seconds % 3600 ) / 60 ;
        int secondsLeft = seconds % 60;
        System.out.println(hours + ":" + minutes + ":" + secondsLeft);
        */


        // Q13
        /*
        System.out.println("This program takes four integers and print if they are all equal or not.");
        System.out.print("Input first number: ");
        int number1 = input.nextInt();
        System.out.print("Input second number: ");
        int number2 = input.nextInt();
        System.out.print("Input third number: ");
        int number3 = input.nextInt();
        System.out.print("Input fourth number: ");
        int number4 = input.nextInt();
        if (number1 == number2 && number2 == number3 && number3 == number4)
        {
            System.out.println("Numbers are equal");
        }
        else
        {
            System.out.println("Numbers are not equal!");
        }

         */

         // Q14
        /*
        System.out.println("Input a number and will print weather it is positive, negative or zero: ");
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        if (number >= 1) {
            System.out.println("Number is positive");
        }
        else if (number < 0) {
            System.out.println("Number is negative");
        } else  {
            System.out.println("Number is zero");
        }

         */

        // Q15
        /*
        System.out.println("Enter the numbers you want and if want to stop enter -1.");
        System.out.print("Enter the number: ");
        int nums = input.nextInt();
        int positivesCount = 0;
        int negativesCount = 0;
        int zerosCount = 0;
        while (nums != -1) {
            if (nums >= 1) {
                positivesCount++;
            }
            else if (nums < 0) {
                negativesCount++;
            }
            else {
                zerosCount++;
            }
            System.out.print("Enter the number: ");
            nums = input.nextInt();

        }
        System.out.println(positivesCount + " positives");
        System.out.println(zerosCount + " zero");
        System.out.println(negativesCount + " negatives");
        */

        // Q16
        /*
        System.out.print("Inter integer you want to reverse: ");
        int originalNum = input.nextInt();
        int reversed = 0;

        while (originalNum != 0) {
            int digit = originalNum % 10;
            reversed = reversed * 10 + digit;
            originalNum /= 10;
        }
        System.out.println("Reversed Number: " + reversed);

         */





        // Q17
        /*
        System.out.println("Enter the numbers you want and enter 1 if you want to stop.");
        System.out.print("Enter the number: ");
        int num = input.nextInt();
        int largestNumber = 0;
        int smallestNumber = 0;
        while (num != 1) {
            if (num > largestNumber) {
                largestNumber = num;
            }
            if (num < smallestNumber) {
                smallestNumber = num;
            }
            System.out.print("Enter the number: ");
            num = input.nextInt();
        }
        System.out.println("Largest Number: " + largestNumber);
        System.out.println("Smallest Number: " + smallestNumber);

         */





        // Q18
        /*
        System.out.println("Enter String to find how many number of a's in it: ");
        String str = input.nextLine();
        int countOfA = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a') {
                countOfA++;
            }
        }
        System.out.println("Number of a's: " + countOfA);
        */


    }

}
