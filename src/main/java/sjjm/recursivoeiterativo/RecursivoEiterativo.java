/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sjjm.recursivoeiterativo;

/**
 *
 * @author sebai
 */
public class RecursivoEiterativo {

    public static void main(String[] args) {
        SumaArreglo a = new SumaArreglo();
        MultiplicacionPorsumas m = new MultiplicacionPorsumas();
        ContadorDigitos c = new ContadorDigitos();

        int[] myLista = {1,2,3,4,5};

       System.out.println("El resultado de la suma es : "+ a.sumaiterativos(myLista));

        int x = 2;
        int y = 5;

        System.out.println("La multiplicacion de "+x+" X "+y+" = "+m.multiplicacionPorsumaiterativa(x,y));

        int n = 1058;
        System.out.println("Los cantidad de digitos en " + n + " es de " + c.contarDigitosIterativo(n));

        System.out.println("\n Recursivos \n");

        System.out.println("El resultado de la suma es : "+ a.sumaiterativos(myLista));


        System.out.println("La multiplicacion de "+x+" X "+y+" = "+m.multiplicarRecursivo(x,y));


        System.out.println("Los cantidad de digitos en " + n + " es de " + c.contarDigitosRecursivo(n));

    }
}
