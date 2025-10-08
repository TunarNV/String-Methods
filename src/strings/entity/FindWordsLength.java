package strings.entity;

public class FindWordsLength {
    public static void findWordsLength(String s){
        String lengths = "";
        int leng = 0;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) != ' ') {
                leng ++;
            }
            else {
                lengths += leng + " ";
                leng = 0;
            }
        }
        lengths = lengths + leng;
        System.out.println("Uzunluq : " + lengths);
    }
}
