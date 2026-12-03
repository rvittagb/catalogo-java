package util;

// confere os dados digitados na tela, se tiver algo errado lanca excecao com a mensagem
public class Validacao {

    public static String texto(String valor, String campo) {
        valor = valor.trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("O campo " + campo + " e obrigatorio.");
        }
        // o ; e usado como separador no arquivo
        if (valor.contains(";")) {
            throw new IllegalArgumentException("O campo " + campo + " nao pode ter ponto e virgula.");
        }
        return valor;
    }

    public static int inteiro(String valor, String campo, int min, int max) {
        valor = valor.trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("O campo " + campo + " e obrigatorio.");
        }
        int numero;
        try {
            numero = Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("O campo " + campo + " precisa ser um numero inteiro.");
        }
        if (numero < min || numero > max) {
            throw new IllegalArgumentException("O campo " + campo + " deve ficar entre " + min + " e " + max + ".");
        }
        return numero;
    }

    public static double decimal(String valor, String campo, int min, int max) {
        valor = valor.trim().replace(",", ".");
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("O campo " + campo + " e obrigatorio.");
        }
        double numero;
        try {
            numero = Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("O campo " + campo + " precisa ser um numero.");
        }
        if (Double.isNaN(numero) || numero < min || numero > max) {
            throw new IllegalArgumentException("O campo " + campo + " deve ficar entre " + min + " e " + max + ".");
        }
        return numero;
    }
}
