package strings.entity;

public class Polindrom {
    public boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        if (str.equals(reversed)) {
            System.out.println("Polindromdur");
        }
        else {
            System.out.println("Polindrom deyil");
        }
        return true;
    }

}