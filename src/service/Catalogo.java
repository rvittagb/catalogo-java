package service;

import java.util.ArrayList;

import model.Midia;

// guarda os registros em uma lista (sem persistencia)
public class Catalogo {

    private ArrayList<Midia> lista = new ArrayList<>();
    private int proximoId = 1;

    public int gerarId() {
        return proximoId++;
    }

    public void adicionar(Midia m) {
        lista.add(m);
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

    public boolean existeTitulo(String titulo) {
        for (Midia m : lista) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                return true;
            }
        }
        return false;
    }

    public boolean remover(int id) {
        Midia m = buscarPorId(id);
        if (m == null) {
            return false;
        }
        lista.remove(m);
        return true;
    }

    public int tamanho() {
        return lista.size();
    }
}
