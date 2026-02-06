package sjjm.recursivoeiterativo;

import java.util.Arrays;

public class SumaArreglo {

    public int sumaiterativos (int[] x) {
        int resultado = 0;
        for (int i = 0; i < x.length; i++) {
            resultado = resultado + x[i];
        }
        return resultado;
    }
    public int sumarArregloRecursivo(int[] array, int indice) {
        if (indice == array.length) {
            return 0;
        }

        return array[indice] + sumarArregloRecursivo(array, indice + 1);
    }

}
