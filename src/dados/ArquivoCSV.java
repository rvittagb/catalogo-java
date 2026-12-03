package dados;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import model.Filme;
import model.Midia;
import model.Serie;

// salva e carrega os registros num arquivo csv separado por ;
public class ArquivoCSV {

    private static final String CABECALHO = "tipo;id;titulo;genero;ano;nota;assistido;duracao;temporadas;episodios";

    private String caminho;

    public ArquivoCSV(String caminho) {
        this.caminho = caminho;
    }

    public String getCaminho() {
        return caminho;
    }

    public boolean existe() {
        return new File(caminho).exists();
    }

    public void salvar(ArrayList<Midia> lista) throws IOException {
        File arquivo = new File(caminho);

        // cria a pasta se ainda nao existir
        File pasta = arquivo.getParentFile();
        if (pasta != null && !pasta.exists()) {
            pasta.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {
            bw.write(CABECALHO);
            bw.newLine();
            for (Midia m : lista) {
                bw.write(paraLinha(m));
                bw.newLine();
            }
        }
    }

    public ArrayList<Midia> carregar() throws IOException {
        ArrayList<Midia> lista = new ArrayList<>();
        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
            String linha;
            int numero = 0;
            while ((linha = br.readLine()) != null) {
                numero++;
                // pula o cabecalho e linhas vazias
                if (linha.startsWith("tipo;") || linha.trim().isEmpty()) {
                    continue;
                }
                Midia m = lerLinha(linha);
                if (m != null) {
                    lista.add(m);
                } else {
                    System.out.println("Linha " + numero + " do arquivo ignorada (formato invalido).");
                }
            }
        }
        return lista;
    }

    private String paraLinha(Midia m) {
        String linha = m.getTipo() + ";" + m.getId() + ";" + m.getTitulo() + ";" + m.getGenero() + ";"
                + m.getAno() + ";" + m.getNota() + ";" + m.isAssistido();

        if (m instanceof Filme) {
            Filme f = (Filme) m;
            linha += ";" + f.getDuracao() + ";0;0";
        } else if (m instanceof Serie) {
            Serie s = (Serie) m;
            linha += ";0;" + s.getTemporadas() + ";" + s.getEpisodios();
        }
        return linha;
    }

    // transforma uma linha do arquivo em objeto, retorna null se a linha estiver errada
    private Midia lerLinha(String linha) {
        String[] partes = linha.split(";");
        if (partes.length != 10) {
            return null;
        }

        try {
            String tipo = partes[0];
            int id = Integer.parseInt(partes[1]);
            String titulo = partes[2];
            String genero = partes[3];
            int ano = Integer.parseInt(partes[4]);
            double nota = Double.parseDouble(partes[5]);
            boolean assistido = Boolean.parseBoolean(partes[6]);

            if (tipo.equals("Filme")) {
                int duracao = Integer.parseInt(partes[7]);
                return new Filme(id, titulo, genero, ano, nota, assistido, duracao);
            } else if (tipo.equals("Serie")) {
                int temporadas = Integer.parseInt(partes[8]);
                int episodios = Integer.parseInt(partes[9]);
                return new Serie(id, titulo, genero, ano, nota, assistido, temporadas, episodios);
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return null;
    }
}
