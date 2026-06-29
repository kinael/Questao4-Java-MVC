package model;

public class ItemFactory {
    private static int contador = 1;

    public static Item criarItem(String tipo, String titulo, String autor) {
        switch (tipo.toLowerCase()) {
            case "fisico":
                return new LivroFisico(contador++, titulo, autor, "Estante A", 1);
            case "digital":
                return new LivroDigital(contador++, titulo, autor, "http://biblioteca/download", 5);
            default:
                throw new IllegalArgumentException("Tipo invalido: " + tipo);
        }
    }
}
