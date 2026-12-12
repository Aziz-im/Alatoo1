package Lesson9Projects;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Words {

     static void fillWords(ArrayList<String> words) {
        words.add("Aziz");
        words.add("java");
        words.add("programming");
        words.add("student");
        words.add("keyboard");
        words.add("university");
    }

     static String pickRandomWord(ArrayList<String> words) {
        Random rand = new Random();
        int index = rand.nextInt(words.size());
        return words.get(index);
    }


     static StringBuilder createHidden(int length) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append("_");
        }

        return sb;
    }

     static boolean isWon(StringBuilder hidden) {
        return hidden.indexOf("_") == -1;
    }

     static void status(StringBuilder hidden, int score, int misses, int limit, ArrayList<Character> guesses) {
        System.out.println("\nWord: "+hidden);
        System.out.println("Scores: " + score);
        System.out.println("Fails: " + misses + " из " + limit);
        System.out.println("Entered letters: " + guesses);
    }

     static char readLetter(Scanner sc) {
        System.out.println("Enter a letter: ");
        String input = sc.nextLine().toUpperCase();

        while (input.length() == 0 || !Character.isLetter(input.charAt(0))) {
            System.out.println("Enter a letter again: ");
            input = sc.nextLine().toLowerCase();
        }

        return input.charAt(0);
    }

     static int processGuess(String word, StringBuilder hidden, char letter) {
        int count = 0;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter && hidden.charAt(i) == '_') {
                hidden.setCharAt(i, letter);
                count++;
            }
        }

        return count;
    }

     static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean Again = true;

        while (Again) {


            ArrayList<String> words = new ArrayList<>();
            fillWords(words);

            String word = pickRandomWord(words).toUpperCase();

            StringBuilder hidden = createHidden(word.length());


            int score = 0;
            int misses = 0;
            int limit = 6;

            ArrayList<Character> guesses = new ArrayList<>();

            while (!isWon(hidden) && misses < limit) {

                status(hidden, score, misses, limit, guesses);

                char letter = readLetter(sc);

                if (guesses.contains(letter)) {
                    System.out.println("You have already entered this letter!");
                    continue;
                }

                guesses.add(letter);

                int foundCount = processGuess(word, hidden, letter);

                if (foundCount > 0) {
                    System.out.println("Reveal the letter " + letter + " !");
                    score += foundCount * 10;
                } else {
                    misses++;
                    System.out.println("There is no such letter!");
                }
            }


            if (isWon(hidden)) {
                System.out.println("\nCONGRATS! Word:  " + word);
                System.out.println("Your score: " + score);
            } else {
                System.out.println("\nDefeat! The word was: " + word);
            }


            System.out.println("\n Are you want to play again? (yes/no)");
            String answer = sc.nextLine().toLowerCase().trim();

            if (!answer.equals("yes")) {
                Again = false;
                System.out.println("Thanks for playing!");
            }

        }
    }



}