package RecursividadEjercicios;

import java.util.Arrays;

public class Pruebas {

    public static void main(String[] args) {

        titulo("Ejercicio 1 - invertir");
        System.out.println("invertir(\"Hola\") = " + Ejercicios.invertir("Hola"));      // aloH
        System.out.println("invertir(\"\") = \"" + Ejercicios.invertir("") + "\"");     // ""

        titulo("Ejercicio 2 - sumar (suma de digitos)");
        System.out.println("sumar(123) = " + Ejercicios.sumar(123)); // 6
        System.out.println("sumar(9)   = " + Ejercicios.sumar(9));   // 9
        System.out.println("sumar(0)   = " + Ejercicios.sumar(0));   // 0

        titulo("Ejercicio 3 - sumavector");
        int[] v1 = {3, 5, 2, 5, 7};
        int[] v2 = {42};
        int[] v3 = {-2, 5, -3};
        System.out.println("sumavector" + Arrays.toString(v1) + " = " + Ejercicios.sumavector(v1)); // 22
        System.out.println("sumavector" + Arrays.toString(v2) + " = " + Ejercicios.sumavector(v2)); // 42
        System.out.println("sumavector" + Arrays.toString(v3) + " = " + Ejercicios.sumavector(v3)); // 0

        titulo("Ejercicio 4 - multiplicarVector");
        int[] m1 = {2, 3, 4};
        int[] m2 = {-2, 2, 2};
        int[] m3 = {7, 0, 10};
        System.out.println("multiplicarVector" + Arrays.toString(m1) + " = " + Ejercicios.multiplicarVector(m1)); // 24
        System.out.println("multiplicarVector" + Arrays.toString(m2) + " = " + Ejercicios.multiplicarVector(m2)); // -8
        System.out.println("multiplicarVector" + Arrays.toString(m3) + " = " + Ejercicios.multiplicarVector(m3)); // 0

        titulo("Ejercicio 5 - calcularMaximo");
        int[] a1 = {7, 2, 9, -3, 9};
        int[] a2 = {-5, -2, -8};
        System.out.println("calcularMaximo" + Arrays.toString(a1) + " = " + Ejercicios.calcularMaximo(a1)); // 9
        System.out.println("calcularMaximo" + Arrays.toString(a2) + " = " + Ejercicios.calcularMaximo(a2)); // -2

        titulo("Ejercicio 6 - existeValorEnArray (desordenado)");
        int[] b = {4, 1, 7, 3};
        System.out.println("existeValorEnArray" + Arrays.toString(b) + ", 7 = " + Ejercicios.existeValorEnArray(b, 7)); // true
        System.out.println("existeValorEnArray" + Arrays.toString(b) + ", 5 = " + Ejercicios.existeValorEnArray(b, 5)); // false
        System.out.println("existeValorEnArray" + Arrays.toString(b) + ", 4 = " + Ejercicios.existeValorEnArray(b, 4)); // true (primero)
        System.out.println("existeValorEnArray" + Arrays.toString(b) + ", 3 = " + Ejercicios.existeValorEnArray(b, 3)); // true (último)

        titulo("Ejercicio 7 - existeValorEnArrayOrdenado (binaria)");
        int[] c = {-3, 0, 2, 5, 9, 11};
        System.out.println("existeValorEnArrayOrdenado" + Arrays.toString(c) + ", 5  = " + Ejercicios.existeValorEnArrayOrdenado(c, 5));  // true
        System.out.println("existeValorEnArrayOrdenado" + Arrays.toString(c) + ", 6  = " + Ejercicios.existeValorEnArrayOrdenado(c, 6));  // false
        System.out.println("existeValorEnArrayOrdenado" + Arrays.toString(c) + ", -3 = " + Ejercicios.existeValorEnArrayOrdenado(c, -3)); // true
        System.out.println("existeValorEnArrayOrdenado" + Arrays.toString(c) + ", 11 = " + Ejercicios.existeValorEnArrayOrdenado(c, 11)); // true
    }

    private static void titulo(String t) {
        System.out.println("\n=== " + t + " ===");
    }
}
