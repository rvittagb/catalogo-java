package app;

import java.util.ArrayList;

import model.Filme;
import model.Midia;
import model.Serie;
import service.Catalogo;
import util.Entrada;

public class Main {

    static Catalogo catalogo = new Catalogo();

    public static void main(String[] args) {
        // alguns registros para teste
        catalogo.adicionar(new Filme(catalogo.gerarId(), "Interestelar", "Ficcao", 2014, 9.5, true, 169));
        catalogo.adicionar(new Filme(catalogo.gerarId(), "Cidade de Deus", "Drama", 2002, 9.0, true, 130));
        catalogo.adicionar(new Serie(catalogo.gerarId(), "Breaking Bad", "Drama", 2008, 9.8, false, 5, 62));

        int opcao;
        do {
            System.out.println();
            System.out.println("===== CATALOGO DE FILMES E SERIES =====");
            System.out.println("1 - Adicionar filme");
            System.out.println("2 - Adicionar serie");
            System.out.println("3 - Listar todos");
            System.out.println("4 - Buscar por titulo");
            System.out.println("5 - Atualizar registro");
            System.out.println("6 - Remover registro");
            System.out.println("0 - Sair");
            opcao = Entrada.lerInt("Opcao: ", 0, 6);
            System.out.println();

            switch (opcao) {
                case 1:
                    adicionarFilme();
                    break;
                case 2:
                    adicionarSerie();
                    break;
                case 3:
                    listar();
                    break;
                case 4:
                    buscar();
                    break;
                case 5:
                    atualizar();
                    break;
                case 6:
                    remover();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
            }
        } while (opcao != 0);
    }

    static void adicionarFilme() {
        System.out.println("-- Novo filme --");
        String titulo = lerTitulo();
        String genero = Entrada.lerTexto("Genero: ");
        int ano = Entrada.lerInt("Ano: ", 1888, 2100);
        double nota = Entrada.lerDouble("Nota (0 a 10): ", 0, 10);
        boolean assistido = Entrada.lerSimNao("Ja assistiu?");
        int duracao = Entrada.lerInt("Duracao (minutos): ", 1, 1000);

        Filme f = new Filme(catalogo.gerarId(), titulo, genero, ano, nota, assistido, duracao);
        catalogo.adicionar(f);
        System.out.println("Filme adicionado com ID " + f.getId() + ".");
    }

    static void adicionarSerie() {
        System.out.println("-- Nova serie --");
        String titulo = lerTitulo();
        String genero = Entrada.lerTexto("Genero: ");
        int ano = Entrada.lerInt("Ano: ", 1888, 2100);
        double nota = Entrada.lerDouble("Nota (0 a 10): ", 0, 10);
        boolean assistido = Entrada.lerSimNao("Ja assistiu?");
        int temporadas = Entrada.lerInt("Temporadas: ", 1, 100);
        int episodios = Entrada.lerInt("Episodios: ", temporadas, 10000);

        Serie s = new Serie(catalogo.gerarId(), titulo, genero, ano, nota, assistido, temporadas, episodios);
        catalogo.adicionar(s);
        System.out.println("Serie adicionada com ID " + s.getId() + ".");
    }

    // nao deixa cadastrar dois titulos iguais
    static String lerTitulo() {
        String titulo = Entrada.lerTexto("Titulo: ");
        while (catalogo.existeTitulo(titulo)) {
            System.out.println("Esse titulo ja esta cadastrado.");
            titulo = Entrada.lerTexto("Titulo: ");
        }
        return titulo;
    }

    static void listar() {
        if (catalogo.tamanho() == 0) {
            System.out.println("Nenhum registro cadastrado.");
            return;
        }
        for (Midia m : catalogo.listar()) {
            System.out.println(m);
        }
        System.out.println("Total: " + catalogo.tamanho() + " registro(s)");
    }

    static void buscar() {
        String texto = Entrada.lerTexto("Digite o titulo: ");
        ArrayList<Midia> resultado = catalogo.buscarPorTitulo(texto);
        if (resultado.isEmpty()) {
            System.out.println("Nada encontrado.");
        } else {
            for (Midia m : resultado) {
                System.out.println(m);
            }
        }
    }

    static void atualizar() {
        Midia m = escolherRegistro();
        if (m == null) {
            return;
        }

        System.out.println("Aperte Enter para manter o valor atual.");

        String novoTitulo = Entrada.lerTextoOuManter("Titulo", m.getTitulo());
        if (!novoTitulo.equalsIgnoreCase(m.getTitulo()) && catalogo.existeTitulo(novoTitulo)) {
            System.out.println("Esse titulo ja existe, o titulo nao foi alterado.");
        } else {
            m.setTitulo(novoTitulo);
        }
        m.setGenero(Entrada.lerTextoOuManter("Genero", m.getGenero()));
        m.setAno(Entrada.lerIntOuManter("Ano", m.getAno(), 1888, 2100));
        m.setNota(Entrada.lerDoubleOuManter("Nota", m.getNota(), 0, 10));
        m.setAssistido(Entrada.lerSimNaoOuManter("Ja assistiu?", m.isAssistido()));

        if (m instanceof Filme) {
            Filme f = (Filme) m;
            f.setDuracao(Entrada.lerIntOuManter("Duracao", f.getDuracao(), 1, 1000));
        } else if (m instanceof Serie) {
            Serie s = (Serie) m;
            s.setTemporadas(Entrada.lerIntOuManter("Temporadas", s.getTemporadas(), 1, 100));
            s.setEpisodios(Entrada.lerIntOuManter("Episodios", s.getEpisodios(), s.getTemporadas(), 10000));
        }

        System.out.println("Registro atualizado:");
        System.out.println(m);
    }

    static void remover() {
        Midia m = escolherRegistro();
        if (m == null) {
            return;
        }

        if (Entrada.lerSimNao("Remover " + m.getTitulo() + "?")) {
            catalogo.remover(m.getId());
            System.out.println("Registro removido.");
        } else {
            System.out.println("Cancelado.");
        }
    }

    // mostra a lista e pede o id
    static Midia escolherRegistro() {
        if (catalogo.tamanho() == 0) {
            System.out.println("Nenhum registro cadastrado.");
            return null;
        }
        listar();
        int id = Entrada.lerInt("ID: ", 1, 999999);
        Midia m = catalogo.buscarPorId(id);
        if (m == null) {
            System.out.println("ID nao encontrado.");
        }
        return m;
    }
}
