package model;

public class LivroFisico extends Item {
    private String localizacao;
    private int exemplares;

    public LivroFisico(int id, String titulo, String autor, String localizacao, int exemplares) {
        super(id, titulo, autor);
        this.localizacao = localizacao;
        this.exemplares = exemplares;
    }

    public String getLocalizacao() { return localizacao; }
    public int getExemplares()     { return exemplares; }

    public String getTipo() { return "Livro Fisico"; }
}
