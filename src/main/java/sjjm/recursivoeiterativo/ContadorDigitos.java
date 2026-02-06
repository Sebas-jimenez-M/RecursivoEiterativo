package sjjm.recursivoeiterativo;

public class ContadorDigitos {
    public int contarDigitosIterativo(int x) {
        if (x == 0) return 1;

        x = Math.abs(x);
        int contador = 0;

        while (x > 0) {
            x = x / 10;
            contador++;
        }
        return contador;
    }

    public int contarDigitosRecursivo(int n) {
        n = Math.abs(n); // Aseguramos que sea positivo
        if (n < 10) {
            return 1;
        }
        return 1 + contarDigitosRecursivo(n / 10);
    }
}
