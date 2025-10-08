package strings.entity;

public class ShortWordInSentence {
    public static void shortWordInSentence(String s){
        String shortWord = "";
        String current = "";
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) != ' '){
                current += s.charAt(i);
            } else if (shortWord.equals("") || current.length() < shortWord.length()) {
                shortWord = current;
                current = "";
            }
        }
        if (shortWord.equals("") || current.length() < shortWord.length()) shortWord = current;
        System.out.println("Ən qısa söz : " + shortWord );
    }
}
