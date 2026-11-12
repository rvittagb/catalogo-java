package model;

public class Filme extends Midia {

    private int duracao; // em minutos

    public Filme(int id, String titulo, String genero, int ano, double nota, boolean assistido, int duracao) {
        super(id, titulo, genero, ano, nota, assistido);
        this.duracao = duracao;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    @Override
    public String getTipo() {
        return "Filme";
    }

    @Override
    public String getDetalhes() {
        return "Duracao: " + duracao + " min";
    }
}
