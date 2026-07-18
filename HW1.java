//Make a Calculator. Take 2 numbers (a & b) from the user and an operation as follows : 
//1 : + (Addition) a + b
//2 : - (Subtraction) a - b
//3 : * (Multiplication) a * b
//4 : / (Division) a / b
//5 : % (Modulo or remainder) a % b
//Calculate the result according to the operation given and display it to the user.    


// BASIC CALCULATOR

import java.util.*;
public class HW1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("Enter second number");
        int b = sc.nextInt();

        System.out.println("Enter your choice");
        int choice = sc.nextInt();

        switch(choice){
            case 1 : System.out.println("Result = " + (a + b));
            break;
            case 2 : System.out.println("Result = " + (a - b));
            break;
            case 3 : System.out.println("Result = " + (a * b));
            break;
            case 4 : System.out.println("Result = " + (a / b));
            break;
            case 5 : System.out.println("Result = " + (a % b));
            break;
            default : System.out.println("invalid choice");

        }
        }
    }
