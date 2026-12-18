package Lesson10;

import java.util.Scanner;

public class StringBuilder1 {

    static Scanner sc = new Scanner(System.in);



    static int readInt(String text) {
        System.out.print(text);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Please enter a number: ");
        }
        int x = sc.nextInt();
        sc.nextLine();
        return x;
    }

    static void task1() {
        StringBuilder sb = new StringBuilder();
        sb.append("Java");
        sb.append(" ");
        sb.append("is");
        sb.append(" ");
        sb.append("fun");
        System.out.println(sb);
    }

    static void task2() {
        StringBuilder sb = new StringBuilder("I love programming");
        int pos = sb.indexOf("programming");
        sb.insert(pos, "Java ");
        System.out.println(sb);
    }

    static void task3() {
        StringBuilder sb = new StringBuilder("Hello beautiful world");
        String word = "beautiful ";
        int start = sb.indexOf(word);
        int end = start + word.length();
        sb.delete(start, end);
        System.out.println(sb);
    }

    static void task4() {
        StringBuilder sb = new StringBuilder("I like Pythin");
        int pos = sb.indexOf("Pythin") + 4;
        sb.setCharAt(pos, 'o');
        System.out.println(sb);
    }

    static void task5() {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + sb);
    }

    static void task6() {
        int n = readInt("Enter n: ");
        if (n < 1) {
            System.out.println("Invalid number.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(i);
            if (i < n) {
                sb.append(", ");
            }
        }
        System.out.println("Result: " + sb);
    }

    static void task7() {
        System.out.print("Enter sentence: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        int i = 0;
        while (i < sb.length()) {
            if (sb.charAt(i) == ' ') {
                sb.deleteCharAt(i);
            } else {
                i++;
            }
        }
        System.out.println("Result: " + sb);
    }

    static void task8() {
        System.out.print("Enter text: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);
            if (c >= '0' && c <= '9') {
                sb.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + sb);
    }

    static void task9() {
        StringBuilder sb = new StringBuilder("Hello");
        boolean run = true;

        while (run) {
            System.out.println();
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");

            int choice = readInt("Choose option: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter text: ");
                    sb.append(sc.nextLine());
                    System.out.println("Text: " + sb);
                    break;
                case 2:
                    int pos = readInt("Enter position (0-" + sb.length() + "): ");
                    if (pos < 0 || pos > sb.length()) {
                        System.out.println("Invalid position.");
                    } else {
                        System.out.print("Enter text: ");
                        sb.insert(pos, sc.nextLine());
                        System.out.println("Text: " + sb);
                    }
                    break;
                case 3:
                    if (sb.length() == 0) {
                        System.out.println("Text is empty.");
                        break;
                    }
                    int index = readInt("Enter index (0-" + (sb.length() - 1) + "): ");
                    if (index < 0 || index > sb.length() - 1) {
                        System.out.println("Invalid index.");
                    } else {
                        sb.deleteCharAt(index);
                        System.out.println("Text: " + sb);
                    }
                    break;
                case 4:
                    sb.reverse();
                    System.out.println("Text: " + sb);
                    break;
                case 5:
                    System.out.println("Text: " + sb);
                    break;
                case 6:
                    run = false;
                    System.out.println("Exit.");
                    break;
                default:
                    System.out.println("Choose 1-6.");
            }
        }
    }

    static void task10() {
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("Name: ");
            names[i] = sc.nextLine();
            ages[i] = readInt("Age: ");
            grades[i] = readInt("Grade (0-100): ");
            while (grades[i] < 0 || grades[i] > 100) {
                grades[i] = readInt("Invalid grade. Enter 0-100: ");
            }
        }

        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += grades[i];
        }
        double avg = (double) sum / 3;

        StringBuilder sb = new StringBuilder();
        sb.append("===== STUDENT REPORT =====\n");
        for (int i = 0; i < 3; i++) {
            sb.append(i + 1).append(". ")
                    .append(names[i])
                    .append(" | Age: ").append(ages[i])
                    .append(" | Grade: ").append(grades[i])
                    .append("\n");
        }
        sb.append("\n");
        sb.append("Average grade: ").append(String.format("%.2f", avg));

        String report = sb.toString();
        System.out.println();
        System.out.println(report);
    }


    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
    }
}
