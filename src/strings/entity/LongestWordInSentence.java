package strings.entity;

public class LongestWordInSentence {
    public static void longestWordInSentence(String s){
        String longest = "";
        String current = "";
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) != ' '){
                current = current + s.charAt(i);
            }
            else {
                if (current.length() > longest.length()) longest = current;
                current = "";
            }
        }
        if (current.length() > longest.length()) longest = current;
        System.out.println("Ən uzun söz : " + longest);
    }
}
