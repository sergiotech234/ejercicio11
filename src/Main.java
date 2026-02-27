import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un tamaño de numero: ");
        int n = sc.nextInt();

        int[] A = new int[n];
        int[] B = new int[n];
        int[] C = new int[n];

        // Llenar array A
        System.out.println("\nIngrese el numero del array de A: ");
        for (int i = 0; i < n; i++) {
            System.out.println("A ["+ i + "]: ");
            A[i] = sc.nextInt();
        }
        // Llenar array B
        System.out.println("Ingrese el numero del array de B: ");
        for (int i = 0; i < n; i++) {
            System.out.println("B ["+ i + "]: ");
            B[i] = sc.nextInt();
        }
        // Construir array C según la condición
        for (int i = 0; i < n; i++) {
            if (A[i] > 0 && B[i]>0) {
                C[i] = A[i] + B[i];
            }else  {
                C[i] = 0;
            }
        }
        System.out.println("\nArray A: ");
        for (int i = 0; i < n; i++) {
            System.out.println(A[i] + " ");
        }

        System.out.println("\nArray B: ");
        for (int i = 0; i < n; i++) {
            System.out.println(B[i] + " ");
        }

        System.out.println("\nArray C: ");
        for (int i = 0; i < n; i++) {
            System.out.println(C[i] + " ");
        }
        sc.close();
    }
}