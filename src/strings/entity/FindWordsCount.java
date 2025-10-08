package strings.entity;

public class FindWordsCount {
    public static void findWordCount(String s){
        int count = 0;
        boolean inword = false;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i)!= ' ' && !inword){
                count++;
                inword = true;
            }
            else if (s.charAt(i) == ' '){
                inword = false;
            }
        }
        System.out.println("Say : " + count);
    }
}
