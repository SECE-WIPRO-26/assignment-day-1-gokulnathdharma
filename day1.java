//Check if a number is Positive, Negative, or Zero
import java.util.Scanner;

public class day1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0)
            System.out.println("The number is Positive.");
        else if (n < 0)
            System.out.println("The number is Negative.");
        else
            System.out.println("The number is Zero.");
    }
}


//Print the Greater of Two Numbers
import java.util.Scanner;

public class GreaterOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b)
            System.out.println(a + " is greater.");
        else if (b > a)
            System.out.println(b + " is greater.");
        else
            System.out.println("Both numbers are equal.");
    }
}


// Check if a Number is EVEN or ODD
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n % 2 == 0)
            System.out.println("The number is EVEN.");
        else
            System.out.println("The number is ODD.");
    }
}


//Check if the SUM of Two Numbers is EVEN or ODD
import java.util.Scanner;

public class SumEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int sum = a + b;

        if (sum % 2 == 0)
            System.out.println("The sum " + sum + " is EVEN.");
        else
            System.out.println("The sum " + sum + " is ODD.");
    }
}



//Print Numbers from 1 to 100

public class Numbers1To100 {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }
    }
}


//Print Alternate Numbers from 0 to 100 (Even Numbers)

public class AlternateEvenNumbers {
    public static void main(String[] args) {
        for (int i = 0; i <= 100; i += 2) {
            System.out.print(i + " ");
        }
    }
}



//Print Numbers Backwards from 100 to 0
public class Backward100To0 {
    public static void main(String[] args) {
        for (int i = 100; i >= 0; i--) {
            System.out.print(i + " ");
        }
    }
}


//Print Numbers Backwards from 100 to 1 by Skipping 2 Numbers

public class BackwardSkipTwo {
    public static void main(String[] args) {
        for (int i = 100; i >= 1; i -= 3) {
            System.out.print(i + " ");
        }
    }
}


//

