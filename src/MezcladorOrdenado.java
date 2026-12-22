import java.util.Arrays;

public class MezcladorOrdenado {
    private int comparaciones = 0;

    public void reiniciarContador() {
        comparaciones = 0;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    // TODO 2: Implementar la fusion ordenada merge(arr, izq, medio, der) usando
    // subarreglos auxiliares, punteros i, j, k, condicion <= para estabilidad
    // e incrementando comparaciones en cada comparacion entre mitades.
    public void merge(int[] arr, int izq, int medio, int der) {
        int[] izquierda = Arrays.copyOfRange(arr, izq, medio + 1);
        int[] derecha = Arrays.copyOfRange(arr, medio + 1, der + 1);

        int i = 0;   // recorre izquierda
        int j = 0;   // recorre derecha
        int k = izq; // posicion donde se escribe en arr

        while (i < izquierda.length && j < derecha.length) {
            comparaciones++;
            if (izquierda[i] <= derecha[j]) { // <= mantiene la estabilidad
                arr[k++] = izquierda[i++];
            } else {
                arr[k++] = derecha[j++];
            }
        }

        // copiar los elementos sobrantes
        while (i < izquierda.length) {
            arr[k++] = izquierda[i++];
        }
        while (j < derecha.length) {
            arr[k++] = derecha[j++];
        }
    }
}
