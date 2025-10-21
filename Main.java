import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //Q1 Write Java program that accepts three numbers from the user and point the largest number.
        System.out.println("Q1 Max of three numbers.");

        //take the first number
        System.out.print("Enter the first  number: ");
        int inputNum = in.nextInt();
        int max = inputNum;

        //take the second number
        System.out.print("Enter the second number: ");
        inputNum = in.nextInt();
        if (inputNum > max) {
            max = inputNum;
        }

        //take the third number
        System.out.print("Enter the third  number: ");
        inputNum = in.nextInt();
        if (inputNum > max) {
            max = inputNum;
        }

        //show the biggest number
        System.out.println("The largest number of the three input is: " + max);
        System.out.println("\n=======================================================\n");
        //Q1 end.

        //==========================================================================================================================

        //Q2 Write a java program that accepts a String and a number from the user and print the character that's in the given index
        System.out.println("Q2 Character of index.");

        //take the string
        System.out.print("Enter a String please: ");
        in.nextLine(); //to avoid skipping
        String s = in.nextLine();

        //take the index
        System.out.print("Enter an index to return its character: ");
        int index = in.nextInt();
        //avoid index out of bound error
        if(index >= s.length()) {
            System.out.println("The index " + index + " is out of bound!");
        }
        else { //show the char of that index of the string
            System.out.printf("The character in index %d of the string \"%s\" is: %s\n", index, s, s.charAt(index));
        }
        System.out.println("\n=======================================================\n");
        //Q2 end

        //==========================================================================================================================

        //---------------------------------------------------------------------------------------------------------------------------
        //Q3 Write a program to enter the number till the user wants and at the end is should display the sum of entered.
        System.out.println("Q3 Sum.");

        //create variables needs to apply the logic
        int sum = 0;
        int numberToSum;

        //loop to take ints from user and add it to sum
        do {
            System.out.print("Enter a number to sum (0 to stop): ");
            inputNum = in.nextInt();
            sum += inputNum;
        } while (inputNum != 0);

        //display the result
        System.out.println("Sum = " + sum);
        System.out.println("\n=======================================================\n");
        //Q3 end.

        //==========================================================================================================================

        //---------------------------------------------------------------------------------------------------------------------------
        //Q4 Write a Java program to find positive and negative numbers of a given array
        System.out.println("Q4 Sign of numbers of the given array are:");

        //initialize the array with numbers
        int[] numbers = {10, -21, 30, 31, -25};

        //loop to display the sign of each number on the array
        for (int n : numbers) {
            System.out.printf("%3d",n); //to format the number at the beginning of each line
            if (n > 0) {
                System.out.println(" is a positive number");
            } else if (n == 0) {
                System.out.println(" is a zero");
            } else {
                System.out.println(" is a negative number");
            }
        }
        System.out.println("\n=======================================================\n");
        //Q4 end.

        //==========================================================================================================================

        //---------------------------------------------------------------------------------------------------------------------------
        //Q5 Write a Java program to find a shortest word of a given array.
        System.out.println("Q5 Shortest word of a given array.");

        //initialize the array
        String[] words = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};

        //find the shortest word
        String shortest = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() < shortest.length()) {
                shortest = words[i];
            }
        }

        //display the result.
        System.out.println("The shortest word of the given array is: " + shortest);
        System.out.println("\n=======================================================\n");
        //Q5 end

        //==========================================================================================================================

        //close the program
        in.close();
        System.out.println("Goddbye!");
        System.exit(0);
    }
}
