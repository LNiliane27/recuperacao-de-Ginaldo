public class Matriz5x5 {
    public static void main(String[] args) {

        int[][] matriz = new int[5][5];

        for (int l = 0; l < 5; l++) {
            for (int j = 0; j < 5; j++) {
                matriz[l][j] = l + j;
            }
        }

        for (int l = 0; l < 5; l++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[l][j] + " ");
            }
            System.out.println();
        }
    }
}
