package strings.entity;

public class FirstWord {

    public static void firstWord(String s) {
        String first = "";
        int i = 0;
        while ( i < s.length() && s.charAt(i) != ' ' ) {
                first += s.charAt(i);
                i++;
        }
        System.out.println("İlk söz : " + first);
    }
}
