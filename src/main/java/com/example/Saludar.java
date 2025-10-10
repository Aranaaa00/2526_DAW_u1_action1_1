package com.example;

/**
 * Clase que contiene métodos relacionados con saludos.
 */
public class Saludar {

    /**
     * Muestra un saludo personalizado por consola.
     *
     * @param nombre El nombre de la persona a saludar. 
     */
    public static void saludo(String nombre) {
        System.out.println("Hola " + nombre);
    }

    /*
     * Este metodo hace un print del saludo con el parámetro enviado.
     */
    public static void main(String[] args) {
        Saludar.saludo("Manuel");
    }
}
