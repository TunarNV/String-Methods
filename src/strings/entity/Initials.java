package strings.entity;

public class Initials {
    public static void initials(String s){
        String initials = "";
        boolean newWord = true;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) != ' ' && newWord){
                initials += s.charAt(i) + " ";
                newWord = false;
            } else if (s.charAt(i) == ' ') {
                newWord = true;
            }
        }
        System.out.println("Baş hərfləri : " + initials);
    }
}
