package util;

import java.util.Scanner;

// metodos para ler dados do teclado com validacao
public class Entrada {

    private static Scanner sc = new Scanner(System.in);

    public static String lerTexto(String msg) {
        String texto;
        do {
            System.out.print(msg);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Campo obrigatorio.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    public static int lerInt(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            String texto = sc.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Digite um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, digite um numero inteiro.");
            }
        }
    }

    public static double lerDouble(String msg, double min, double max) {
        while (true) {
            System.out.print(msg);
            String texto = sc.nextLine().trim().replace(",", ".");
            try {
                double valor = Double.parseDouble(texto);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Digite um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, digite um numero.");
            }
        }
    }

    public static boolean lerSimNao(String msg) {
        while (true) {
            System.out.print(msg + " (s/n): ");
            String texto = sc.nextLine().trim().toLowerCase();
            if (texto.equals("s")) {
                return true;
            } else if (texto.equals("n")) {
                return false;
            }
            System.out.println("Digite s ou n.");
        }
    }

    // usados na atualizacao: se apertar Enter mantem o valor atual

    public static String lerTextoOuManter(String msg, String atual) {
        System.out.print(msg + " (" + atual + "): ");
        String texto = sc.nextLine().trim();
        if (texto.isEmpty()) {
            return atual;
        }
        return texto;
    }

    public static int lerIntOuManter(String msg, int atual, int min, int max) {
        while (true) {
            System.out.print(msg + " (" + atual + "): ");
            String texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                return atual;
            }
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Digite um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, digite um numero inteiro.");
            }
        }
    }

    public static double lerDoubleOuManter(String msg, double atual, double min, double max) {
        while (true) {
            System.out.print(msg + " (" + atual + "): ");
            String texto = sc.nextLine().trim().replace(",", ".");
            if (texto.isEmpty()) {
                return atual;
            }
            try {
                double valor = Double.parseDouble(texto);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Digite um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, digite um numero.");
            }
        }
    }

    public static boolean lerSimNaoOuManter(String msg, boolean atual) {
        while (true) {
            System.out.print(msg + " s/n (" + (atual ? "s" : "n") + "): ");
            String texto = sc.nextLine().trim().toLowerCase();
            if (texto.isEmpty()) {
                return atual;
            } else if (texto.equals("s")) {
                return true;
            } else if (texto.equals("n")) {
                return false;
            }
            System.out.println("Digite s ou n.");
        }
    }
}
