public class Main {

    public static int countVowels(String s) {
        int count = 0;
        String vowels = "aeiouAEIOU";

        // parcourir chaque caractère de la string
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // vérifier si le caractère est une voyelle
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String text = "hello world";
        int result = countVowels(text);
        System.out.println(result); // 3
    }
}
