public class Main {

    // Fonction qui calcule la somme du tableau
    public static int sumArray(int[] arr) {
        int sum = 0; // initialiser la somme à 0

        // parcourir tous les éléments du tableau
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; // ajouter chaque élément à la somme
        }

        return sum; // retourner le résultat
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        int result = sumArray(numbers);
        System.out.println(result); // affichera 10
    }
}
