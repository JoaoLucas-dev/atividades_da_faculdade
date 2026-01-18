public class AtividadeFisica {
    private String tipo;
    private int duracao;

    public AtividadeFisica(String tipo, int duracao) {
        this.tipo = tipo;
        this.duracao = duracao;
    }

    public double calcularCalorias() {
        return duracao * 5;
    }
}

