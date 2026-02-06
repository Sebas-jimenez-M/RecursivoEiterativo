package sjjm.recursivoeiterativo;

public class MultiplicacionPorsumas {

    public int multiplicacionPorsumaiterativa (int x,int y){
        int resultado = 0;
        for (int i=1; i<=x; i++){
            resultado = resultado + y;
        }
        return resultado;
    }
    public int multiplicarRecursivo(int numero, int multiplicador) {
        // Caso Base: Si el multiplicador es 1, devolver el número
        if (multiplicador == 1)  return numero;


        if (multiplicador == 0) return 0;


        return numero + multiplicarRecursivo(numero, multiplicador - 1);
    }
    }

