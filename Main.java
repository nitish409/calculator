// class car {
//     String model;
//     int year;
    
//     car(String model, int year){
//         this.model=model;
//         this.year=year;
//     }
// }


// public class Main {
//     public static void main(String[] args) {
//         car myCar= new car("Hondai", 2003);
//         System.out.println(myCar.model);
//         System.out.println(myCar.year);
//     }
// }


// public class Main {
//     public static void main(String[] args) {
//         int r= 5;
//         for(int i=1; i<=r;i++){
//             for(int j=0; j<=i ; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         int[] arr={40,55,63,17,22,68,89,97,89};
//         int n = arr.length;

//         for(int i=0; i<=n; i++){
//             System.out.print(arr[i]+" ");}
        
//     }
// }


// public class Main {
//     public static void main(String[] args) {
//         int r = 5;

//         int arr[][]= new int[r][];
//         for (int i =0; i< arr.length;i++){
//             arr[i]= new int[i+1];
//         }
//         int count=0;
//         for (int i = 0;i< arr.length; i++){
//             for (int j=0;j<arr[i].length;j++){
//                 arr[i][j]=count++;
//             }
//         }
//             System.out.println("Contents of 2D jagged Array");

//         for (int i = 0;i<arr.length;i++){
//             for (int j = 0; j<arr[i].length;j++){
//                 System.out.print(arr[i][j]+" ");

//             }
//             System.out.println();
//         }

//     }
// }

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Error! Division by zero.");
                }
                break;

            default:
                System.out.println("Invalid operator!");
                break;
        }

        sc.close();
    
    }
}
