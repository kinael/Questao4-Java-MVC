package model;

public class LivroDigital extends Item {
    private String urlDownload;
    private int tamanhoMB;

    public LivroDigital(int id, String titulo, String autor, String urlDownload, int tamanhoMB) {
        super(id, titulo, autor);
        this.urlDownload = urlDownload;
        this.tamanhoMB = tamanhoMB;
    }

    public String getUrlDownload() { return urlDownload; }
    public int getTamanhoMB()      { return tamanhoMB; }

    public String getTipo() { return "Livro Digital"; }
}
