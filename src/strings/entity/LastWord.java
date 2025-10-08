package strings.entity;

public class LastWord {
    public static void lastWord(String s){
        int i = s.length()-1;
        while (i >= 0 && s.charAt(i) != ' '){
            i--;
        }
        String lastWord = s.substring(i+1);
        System.out.println("Son söz: " + lastWord);
    }
}
