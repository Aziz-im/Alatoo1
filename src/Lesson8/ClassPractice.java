package Lesson8;

import java.util.Locale;
import java.util.Scanner;

public class ClassPractice {
    Scanner sc = new Scanner(System.in);

    public  void  task1(){
        System.out.print("Enter a word: ");
        String str = sc.next();
        System.out.println(str.length());
        System.out.println(str.charAt(0));
        System.out.println(str.charAt(str.length() - 1));
        System.out.println(str.toUpperCase());
    }

    public void task2(){
        System.out.print("Enter a name: ");
        String name = sc.nextLine();
        if(name.isBlank() || name.contains(" ")){
            System.out.println("Error!!");
        }else {
            System.out.println("Username : " + name);
        }
    }

    public void task3(){
        System.out.print("Enter email: ");
        String email = sc.next();
        if(email.contains("@university.edu")){
            System.out.println("Email accept");
        }else System.out.println("ERROR email  should contain @alatoo.edu.kg");
    }

    public  void task4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = sc.nextLine().trim();
        char f = Character.toUpperCase(firstName.charAt(0));
        char l = Character.toUpperCase(lastName.charAt(0));
        System.out.println("Initials: " + f + "." + l + ".");
    }

    public  void task5() {
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        System.out.println("Result: " + text.replace("Java", "Programming"));
    }

    public  void task6() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine().trim();
        if (word.length() < 4) {
            System.out.println("Word must have at least 4 characters.");
            return;
        }
        System.out.println("First 3: " + word.substring(0, 3));
        System.out.println("Last 2: " + word.substring(word.length() - 2));
    }

    public  void task7() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine().toLowerCase();
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        System.out.println("Vowels: " + count);
    }

    public  void task8() {
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                count++;
            }
        }
        System.out.println("Digits: " + count);
    }

    public  void task9() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine();
        String rev = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            rev += word.charAt(i);
        }
        System.out.println("Reversed: " + rev);
    }

    public void task10() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine();
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        if(reversed.equals(word)){
            System.out.println("Your word Palindrome  ");
            System.out.println("Original: " + word);
            System.out.println("Reversed: " + reversed);
        }else System.out.println("Your word not Palindrome");

    }

    public void task11() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine();
        int count = 0;
        boolean a = false;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != ' ') {
                if (!a) {
                    count++;
                    a = true;
                }
            } else {
                a = false;
            }
        }
        System.out.println(count);
    }

    public void task12() {
         System.out.print("Enter a word: ");
         String word = sc.nextLine().toLowerCase();

         char best = ' ';
         int bs = 0;

         for (int i = 0; i < word.length(); i++) {
             char c = word.charAt(i);
             if (!Character.isLetter(c)) continue;
             int count = 0;
             for (int j = 0; j < word.length(); j++) {
                 if (word.charAt(j) == c) count++;
             }

             if (count > bs) {
                 bs = count;
                 best = c;
             }
         }

         if (bs == 0) {
             System.out.println("No letters ");
         } else {
             System.out.println("Most letter: " + best + " (" + bs + " times)");
         }
    }

    public void hw1() {
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean up = false, low = false, dig = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) up = true;
            else if (Character.isLowerCase(c)) low = true;
            else if (Character.isDigit(c)) dig = true;
        }

        if (password.length() >= 8 && up && low && dig) {
            System.out.println("Password is valid");
        } else {
            System.out.println("Password is invalid");
        }
    }

    public void hw2() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine();
        String res = "";

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                if (c == 'Z') c = 'A';
                else c++;
            }
            res += c;
        }

        System.out.println(res);
    }

    public void hw3() {
        System.out.print("Enter a word: ");
        String word = sc.nextLine();
        String res = "";

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (word.indexOf(c) < i) continue;

            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == c) count++;
            }

            if (!res.isEmpty()) res += ", ";
            res += c + ":" + count;
        }

        System.out.println(res);
    }



    void main(String[] args){
        hw1();
    }

}
