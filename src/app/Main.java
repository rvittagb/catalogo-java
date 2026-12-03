package app;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import dados.ArquivoCSV;
import gui.JanelaPrincipal;
import model.Filme;
import model.Serie;
import service.Catalogo;

public class Main {

    public static void main(String[] args) {
        ArquivoCSV arquivo = new ArquivoCSV("dados/catalogo.csv");
        Catalogo catalogo = new Catalogo(arquivo);

        try {
            boolean primeiraVez = !arquivo.existe();
            catalogo.carregar();

            // na primeira execucao o arquivo ainda nao existe, entao cria com alguns exemplos
            if (primeiraVez) {
                catalogo.adicionar(new Filme(0, "Interestelar", "Ficcao", 2014, 9.5, true, 169));
                catalogo.adicionar(new Filme(0, "Cidade de Deus", "Drama", 2002, 9.0, true, 130));
                catalogo.adicionar(new Serie(0, "Breaking Bad", "Drama", 2008, 9.8, false, 5, 62));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Nao foi possivel ler o arquivo: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }

        // abre a janela
        SwingUtilities.invokeLater(() -> {
            JanelaPrincipal janela = new JanelaPrincipal(catalogo);
            janela.setVisible(true);
        });
    }
}
