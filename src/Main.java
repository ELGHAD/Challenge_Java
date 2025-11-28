public class Main {

    public static boolean isPalindrome(String s) {
        int left = 0;                 // début de la string
        int right = s.length() - 1;   // fin de la string

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;         // si 2 chars sont différents → pas palindrome
            }
            left++;
            right--;
        }

        return true;                  // si tout correspond → palindrome
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("radar")); // true
        System.out.println(isPalindrome("hello")); // false
    }
}
