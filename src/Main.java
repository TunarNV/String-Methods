import strings.entity.*;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your sentence");
        String sentences = sc.nextLine().toLowerCase();
        Polindrom p = new Polindrom();
        p.isPalindrome(sentences);
//
//        System.out.println("<<< XOŞ GƏLDİNİZ! >>>");
//        System.out.println("Nə etmək istəyirsiniz?\n" +
//                "1) Ədəd tapma oyunu\n" +
//                "2) String Methodlara bax");
//        int choiceOperator = sc.nextInt();
//        sc.nextLine();
//        if (choiceOperator == 1){
//           Random randomNumber = new Random();
//           int numberToGuess = randomNumber.nextInt(100);
//           int userGuess = 0;
//           int attempts = 0;
//            System.out.println("1 - dən 100 - ə qədər təyin olunmuş rəqəmi tapın");
//            while (userGuess != numberToGuess){
//                System.out.println("Ədədi Daxil Edin");
//                int input = sc.nextInt();
//                sc.nextLine();
//                userGuess = input;
//                attempts++;
//                if (userGuess < numberToGuess){
//                    System.out.println("Ədəd təyin edilmiş ədəddən kiçikdir");
//                } else if ( userGuess > numberToGuess) {
//                    System.out.println("Ədəd təyin edilmiş ədəddən böyükdür");
//                }
//                else {
//                    System.out.println("Təbriklər! " + numberToGuess + " ədədini " + attempts + " cəhddə tapdınız.");
//                }
//            }
//        }
//        else {
//            System.out.println("<<< String Methodlara XOŞ GƏLDİNİZ >>>");
//            System.out.println(" Zəhmət olmasa cümlənizi daxil edin");
//            String sentence = sc.nextLine();
//            System.out.println("Stringin hansı methoduna baxmaq istəyirsiniz?");
//            boolean retry = true;
//            while (retry) {
//                System.out.println("1) Sözlərin sayını tap\n" +
//                        "2) İlk sözü çıxart\n" +
//                        "3) Son sözü çıxart\n" +
//                        "4) Sözləri tərsinə düz\n" +
//                        "5) Sözlərin uzunluqlarını tap\n" +
//                        "6) Cümlədəki ən uzun sözü tap\n" +
//                        "7) Cümlədəki ən qısa sözü tap\n" +
//                        "8) Sözlərin baş hərflərini çıxart\n" +
//                        "9) Sözlərin son hərflərini çıxart\n" +
//                        "10) Çıxış");
//                int choice = sc.nextInt();
//                switch (choice){
//                    case 1:
//                        FindWordsCount.findWordCount(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase = sc.nextInt();
//                        if (choiceInCase != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 2:
//                        FirstWord.firstWord(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase2 = sc.nextInt();
//                        if (choiceInCase2 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 3:
//                        LastWord.lastWord(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase3 = sc.nextInt();
//                        if (choiceInCase3 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 4:
//                        ReverseWords.reverseWords(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase4 = sc.nextInt();
//                        if (choiceInCase4 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 5:
//                        FindWordsLength.findWordsLength(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase5 = sc.nextInt();
//                        if (choiceInCase5 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 6:
//                        LongestWordInSentence.longestWordInSentence(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase6 = sc.nextInt();
//                        if (choiceInCase6 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 7:
//                        ShortWordInSentence.shortWordInSentence(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase7 = sc.nextInt();
//                        if (choiceInCase7 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 8 :
//                        Initials.initials(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase8 = sc.nextInt();
//                        if (choiceInCase8 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case 9:
//                        LastLetters.lastLetters(sentence);
//                        System.out.println("Davam etmək istəyirsiz?\n1) He\n2) Yox");
//                        int choiceInCase9 = sc.nextInt();
//                        if (choiceInCase9 != 1) {
//                            retry = false;
//                        }
//                        break;
//                    case  10:
//                        retry = false;
//                        break;
//                    default:
//                        System.out.println("Düzgün daxil edin!");
//                }
//
//            }
//        }

    }
}