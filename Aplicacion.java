import clases.Algoritmos;

public class Aplicacion {
    
    public static void main(String[] args) {
        System.out.println("-----Par-----");
        System.out.println( Algoritmos.esPar(5));
        System.out.println( Algoritmos.esPar(10));

        System.out.println("-----Primo-----");

        System.out.println(Algoritmos.esPrimo(13));
        System.out.println(Algoritmos.esPrimo(4));

        System.out.println("-----String en reversa-----");
        System.out.println(Algoritmos.stringEnReversa("Star Wars"));

        System.out.println("-----Es palindromo-----");
        System.out.println(Algoritmos.esPalindromo("oso"));
        System.out.println(Algoritmos.esPalindromo("casa"));

        System.out.println("-----FizzBuzz-----");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
