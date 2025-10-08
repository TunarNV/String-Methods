package strings.entity;

public class ReverseWords {
    public static void reverseWords(String s){
        String reversWords = "";
        String words = "";
        for (int i = s.length() - 1; i >= 0 ; i--){
            if (s.charAt(i) != ' '){
                words = s.charAt(i) + words;
            }
            else {
                reversWords += words + " ";
                words = "";
            }
        }
        reversWords += words;
        System.out.println("Sözləri tərsinə çevirildi : " + reversWords);
    }
}
