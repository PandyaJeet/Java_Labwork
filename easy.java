/*Write a menu-driven Java program using Scanner, switch-case, loops and separate methods. Show the menu again until the user chooses 0 (Exit).

Number checks: Accept an integer and display:
whether it is positive, negative or zero
whether it is even or odd
whether it is divisible by both 5 and 3
its square and cube
its factorial
its reverse, sum of digits and number of digits
whether it is a palindrome
its multiplication table from 1 to 10
Student marks: Accept marks of three subjects. Display the total and average. Display the grade: A for 80 or above, B for 60–79, C for 40–59, otherwise Fail. Display Pass if the average is 40 or more, otherwise Fail.
Compare and maths: Accept three integers and display the largest. For the first two, display the smaller one and their sum using a separate method. Also display their difference, multiplication and division.
Five numbers: Accept five numbers in an array. Display their total and average.
Shapes: Display the area and circumference of a circle (use 3.14 for pi). Display the area and perimeter of a rectangle and of a square. Display the area of a triangle.
Conversions and money:
Convert Celsius to Fahrenheit: Fahrenheit = (Celsius × 9 / 5) + 32.
Convert kilometres to metres.
Calculate Simple Interest = (Principal × Rate × Time) / 100.
Accept an amount and discount percentage. Display the discount amount and final amount.
Accept quantity and price per item. Display the total bill.
Year, age and character: Display whether a year is a leap year. Display whether a person can vote (18 or above). Display whether a character is a vowel or consonant. */

import java.util.*;

class easy{
    public static void main(String [] args){
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        a = sc.nextInt();
        sc.nextLine();
        int org = a;
        int sum=0;
        for(int i = a; i!=0;i=i/10){
            sum=sum*10;
            sum+=a%10;
            a=a/10;
        }
        System.out.println(sum);
        a=org;
        int pal=1;
        while(a!=0){
            pal*=a--;
        }
        System.out.println(pal);
    }
}