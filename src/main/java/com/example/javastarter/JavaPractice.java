package com.example.javastarter;

import java.util.Arrays;

public class JavaPractice {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 2, 9, 5};

        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Sum: " + sumArray(numbers));
        System.out.println("Largest: " + findLargest(numbers));
        System.out.println("Reversed word: " + reverseString("java"));
        System.out.println("Is 17 prime? " + isPrime(17));
        printMultiplicationTable(5);

        Student student = new Student("Kabita", 92);
        student.printDetails();
    }

    public static int sumArray(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static int findLargest(int[] numbers) {
        int largest = numbers[0];
        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }
        return largest;
    }

    public static String reverseString(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void printMultiplicationTable(int number) {
        System.out.println("Multiplication table for " + number + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    static class Student {
        private final String name;
        private final int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        void printDetails() {
            System.out.println("Student: " + name + ", Score: " + score + ", Grade: " + getGrade());
        }

        String getGrade() {
            if (score >= 90) {
                return "A";
            }
            if (score >= 80) {
                return "B";
            }
            if (score >= 70) {
                return "C";
            }
            if (score >= 60) {
                return "D";
            }
            return "F";
        }
    }
}
