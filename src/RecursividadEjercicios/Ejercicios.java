package RecursividadEjercicios;

public class Ejercicios {

    /*
        Ejercicio 1
        Implementar un algoritmo recursivo que permita invertir una palabra.
        Ejemplo: Entrada: Hola Salida: aloH
     */
    public static String invertir(String palabra) {

        if (palabra == null || palabra.length() == 0) {
            return "";
        }

        return invertir(palabra, palabra.length() - 1);

    }

    private static String invertir(String palabra, int pos) {
        if (pos == 0) {

            return "" + palabra.charAt(0);
        } else {

            return palabra.charAt(pos) + invertir(palabra, pos - 1);
        }

    }

    /*
        Ejercicio 2
        Implementar un algoritmo recursivo que permita sumar los dígitos de un número.
        Ejemplo: Entrada: 123 Resultado: 6
     */
    public static int sumar(int n) {

        if (n < 10) {
            return n;
        } else {

            return n % 10 + sumar(n / 10);
        }
    }

    /*
        Ejercicio 3
        Implementar un algoritmo recursivo que permita sumar los elementos de un vector. Dibuje el
        diagrama de llamadas para el vector[] = {34,2,11,2}
     */
    public static int sumavector(int[] v) {

        return sumavector(v, 0); //pongo pos en 0 porque me aseguro de que arranque en 0 para poder saber si tengo que sumar o restar cuando le pregunto elem en pos sig

    }

    private static int sumavector(int[] v, int pos) {

        if (v.length - 1 == pos) {

            return v[pos];

        } else {

            return v[pos] + sumavector(v, pos + 1);

        }

    }

    /*
        Ejercicio 4
        Implementar un algoritmo recursivo que permita multiplicar los elementos de un vector
     */
    public static int multiplicarVector(int[] vec) {
        if (vec == null || vec.length == 0) {
            throw new IllegalArgumentException("vector vacío");
        }
        return multiplicarVector(vec, 0);
    }

    private static int multiplicarVector(int[] vec, int pos) {
        if (pos == vec.length - 1) {
            return vec[pos];
        }
        return vec[pos] * multiplicarVector(vec, pos + 1);
    }

    /*
        Ejercicio 5
        Implementar una función recursiva que calcule el máximo valor del vector. Dibuje el
        diagrama de llamadas para el vector [] = {34,11,35,1}
     */
    public static int calcularMaximo(int[] vec) {

        return calcularMaximo(vec, 0);

    }

    private static int calcularMaximo(int[] vec, int pos) {
        if (pos == vec.length - 1) {

            return vec[pos];
        } else {
            int maximo = vec[pos];

            int ret = calcularMaximo(vec, pos + 1);

            return maximo >= ret ? maximo : ret; //si no lo haces en una variable llama 2 veces a la recursividad y es ineficiente
        }
    }

    /*
        Ejercicio 6
        Dado un arreglo de números enteros, implementar una función recursiva que indique si se
        encuentra determinado número en un vector desordenado.
     */
    public static boolean existeValorEnArray(int[] v, int val) {

        return existeValorEnArray(v, val, 0);

    }

    private static boolean existeValorEnArray(int[] v, int val, int pos) {

        if (pos == v.length - 1) { //o puedo preguntarle si esta en una posicion mayor a la ultima posicion y retornar falso

            return v[pos] == val; //devuelve booleano de esta pregunta

        } else {

            if (v[pos] == val) {

                return true;
            } else {

                return existeValorEnArray(v, val, pos + 1);

            }

        }

    }

    /*
        Ejercicio 7
        Dado un arreglo de números enteros, implementar una función recursiva que indique si se
        encuentra determinado número en un vector ordenado.
     */
    public static boolean existeValorEnArrayOrdenado(int[] v, int val) {

        return existeValorEnArrayOrdenado(v, val, 0, v.length - 1);

    }

    private static boolean existeValorEnArrayOrdenado(int[] v, int val, int ini, int fin) {
        if (ini > fin) {

            return false;
        } else {
            int medio = (ini + fin) / 2;

            if (v[medio] == val) {

                return true;

            } else {
                if (val < v[medio]) { //comparo con el medio y despues acoto el rango segun si el valor es mayor al punto medio o menor

                    return existeValorEnArrayOrdenado(v, val, ini, medio - 1); //es menor, busco el valor entre el inicio y el medio
                } else {

                    return existeValorEnArrayOrdenado(v, val, medio + 1, fin);
                }

            }
        }

    }

}
