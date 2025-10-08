package strings.entity;

public class LastLetters {
    public static void lastLetters(String s){
        String result = "";
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) != 0 && (i == s.length()-1 || s.charAt(i + 1) == ' ')){
                result += s.charAt(i) + " ";
            }
        }
        System.out.println("Son Hərflər : " + result);
    }
}
