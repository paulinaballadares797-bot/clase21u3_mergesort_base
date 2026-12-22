import java.util.Arrays;

public class DivisorMitades {

    // TODO 1: Calcular el punto medio seguro evitando desbordamiento:
    // medio = izq + (der - izq) / 2.
    public int calcularPuntoMedio(int izq, int der) {
        return izq + (der - izq) / 2;
    }

    // TODO 1: Copiar los elementos arr[izq..medio] en un nuevo arreglo izquierdo.
    public int[] copiarIzquierda(int[] arr, int izq, int medio) {
        return Arrays.copyOfRange(arr, izq, medio + 1);
    }

    // TODO 1: Copiar los elementos arr[medio+1..der] en un nuevo arreglo derecho.
    public int[] copiarDerecha(int[] arr, int medio, int der) {
        return Arrays.copyOfRange(arr, medio + 1, der + 1);
    }
}
