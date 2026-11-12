package model;

public class Serie extends Midia {

    private int temporadas;
    private int episodios;

    public Serie(int id, String titulo, String genero, int ano, double nota, boolean assistido,
                 int temporadas, int episodios) {
        super(id, titulo, genero, ano, nota, assistido);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public String getTipo() {
        return "Serie";
    }

    @Override
    public String getDetalhes() {
        return temporadas + " temporadas, " + episodios + " episodios";
    }
}
