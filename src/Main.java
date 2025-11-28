public class Main {

    public static int findMin(int[] arr) {

        int min = Integer.MAX_VALUE; // plus grande valeur possible

        // parcourir le tableau
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; // mettre à jour si plus petit
            }
        }

        return min;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 7, 1, 9, 3};
        int result = findMin(numbers);
        System.out.println(result); // 1
    }
}
