package model;

// classe base para Filme e Serie
public abstract class Midia {

    private int id;
    private String titulo;
    private String genero;
    private int ano;
    private double nota;
    private boolean assistido;

    public Midia(int id, String titulo, String genero, int ano, double nota, boolean assistido) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.ano = ano;
        this.nota = nota;
        this.assistido = assistido;
    }

    public abstract String getTipo();

    public abstract String getDetalhes();

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public boolean isAssistido() {
        return assistido;
    }

    public void setAssistido(boolean assistido) {
        this.assistido = assistido;
    }

    @Override
    public String toString() {
        String status;
        if (assistido) {
            status = "Assistido";
        } else {
            status = "Nao assistido";
        }
        return "[" + id + "] " + getTipo() + " | " + titulo + " | " + genero + " | " + ano
                + " | Nota: " + nota + " | " + status + " | " + getDetalhes();
    }
}
