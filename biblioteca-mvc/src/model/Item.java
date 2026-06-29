package model;


public abstract class Item {

    protected int id;
    protected String titulo;
    protected String autor;
    protected boolean disponivel = true;

    public Item(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }
    public boolean estaDisponivel() { return disponivel; }
    public void emprestar()         { this.disponivel = false; }
    public void devolver()          { this.disponivel = true; }
    public String getTitulo()       { return titulo; }
    public String getAutor()        { return autor; }
    public abstract String getTipo();
}
