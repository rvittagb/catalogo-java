package service;

import java.io.IOException;
import java.util.ArrayList;

import dados.ArquivoCSV;
import model.Midia;

// guarda os registros em uma lista e salva no arquivo a cada alteracao
public class Catalogo {

    private ArrayList<Midia> lista = new ArrayList<>();
    private int proximoId = 1;
    private ArquivoCSV arquivo;

    public Catalogo(ArquivoCSV arquivo) {
        this.arquivo = arquivo;
    }

    // le o arquivo e acerta o proximo id
    public void carregar() throws IOException {
        lista = arquivo.carregar();
        proximoId = 1;
        for (Midia m : lista) {
            if (m.getId() >= proximoId) {
                proximoId = m.getId() + 1;
            }
        }
    }

    public void salvar() throws IOException {
        arquivo.salvar(lista);
    }

    public void adicionar(Midia m) throws IOException {
        m.setId(proximoId);
        proximoId++;
        lista.add(m);
        salvar();
    }

    // troca o registro antigo pelo novo (mesmo id)
    public boolean atualizar(Midia novo) throws IOException {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == novo.getId()) {
                lista.set(i, novo);
                salvar();
                return true;
            }
        }
        return false;
    }

    public boolean remover(int id) throws IOException {
        Midia m = buscarPorId(id);
        if (m == null) {
            return false;
        }
        lista.remove(m);
        salvar();
        return true;
    }

    public ArrayList<Midia> listar() {
        return lista;
    }

    public Midia buscarPorId(int id) {
        for (Midia m : lista) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<Midia> buscarPorTitulo(String texto) {
        ArrayList<Midia> resultado = new ArrayList<>();
        for (Midia m : lista) {
            if (m.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // idIgnorado serve pra atualizacao, o proprio registro nao conta como repetido
    public boolean existeTitulo(String titulo, int idIgnorado) {
        for (Midia m : lista) {
            if (m.getId() != idIgnorado && m.getTitulo().equalsIgnoreCase(titulo)) {
                return true;
            }
        }
        return false;
    }

    public int tamanho() {
        return lista.size();
    }

    public String getCaminhoArquivo() {
        return arquivo.getCaminho();
    }
}
