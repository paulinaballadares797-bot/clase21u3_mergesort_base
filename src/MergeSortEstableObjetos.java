import java.util.Arrays;

public class MergeSortEstableObjetos {

    // TODO 4: Implementar MergeSort estable sobre Pedido[] ordenando por prioridad ascendente.
    // Mantener el orden relativo en empates usando <= al comparar getPrioridad().
    public void ordenarPorPrioridad(Pedido[] pedidos, int izq, int der) {
        if (izq >= der) {
            return;
        }

        int medio = izq + (der - izq) / 2;

        ordenarPorPrioridad(pedidos, izq, medio);
        ordenarPorPrioridad(pedidos, medio + 1, der);
        fusionar(pedidos, izq, medio, der);
    }

    private void fusionar(Pedido[] pedidos, int izq, int medio, int der) {
        Pedido[] izquierda = Arrays.copyOfRange(pedidos, izq, medio + 1);
        Pedido[] derecha = Arrays.copyOfRange(pedidos, medio + 1, der + 1);

        int i = 0;
        int j = 0;
        int k = izq;

        while (i < izquierda.length && j < derecha.length) {
            // <= : en empate gana el de la izquierda (llego primero)
            if (izquierda[i].getPrioridad() <= derecha[j].getPrioridad()) {
                pedidos[k++] = izquierda[i++];
            } else {
                pedidos[k++] = derecha[j++];
            }
        }

        while (i < izquierda.length) {
            pedidos[k++] = izquierda[i++];
        }
        while (j < derecha.length) {
            pedidos[k++] = derecha[j++];
        } 
    }
}
