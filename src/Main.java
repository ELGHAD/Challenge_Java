public class Main {

    public static int findMax(int[] arr) {

        int max = 0; // plus petite valeur possible

        // parcourir le tableau
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // mettre à jour si plus grand
            }
        }

        return max;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 7, 1, 9, 3};
        int result = findMax(numbers);
        System.out.println(result); // 9
    }
}
