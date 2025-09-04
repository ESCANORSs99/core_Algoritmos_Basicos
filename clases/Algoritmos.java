package clases;

public class Algoritmos {
    //Es par
    public static boolean esPar(int numero){
        if(numero % 2 == 0){
            return true;
        } else {
            return false;
        }
    }

    //Es primo
    public static boolean esPrimo(int numero){
        if(numero <= 1){
        return false;
        }
        for(int i = 2; i < numero; i++){
            if(numero % i == 0){
                return false;
            }
        }
        return true;
        }

    //String en reversa
    public static String stringEnReversa(String texto){
        String reversa = "";
        for(int i = texto.length() - 1; i >= 0; i--){
            reversa += texto.charAt(i);
        }
        return reversa;
    }
    
    //Es palindromo
    public static boolean esPalindromo(String texto){
        texto = texto.toLowerCase();

        String reversa = "";

        for(int i = texto.length() -1; i >= 0; i--){
            reversa += texto.charAt(i);
        }
        return texto.equals(reversa);
    }

    //FizzBuzz
    public static int secuenciaFizzBuzz(int numero){
        for(int i = 1; i <= numero; i++){
            if(i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            } else if(i % 3 == 0){
                System.out.println("Fizz");
            } else if(i % 5 == 0){
                System.out.println("Buzz");
            }
        }
        return numero;
    }
    }

