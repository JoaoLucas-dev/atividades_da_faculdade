public class SessaoTreino {
    private Treino treino;
    private Metrica metrica;

    public SessaoTreino(Treino treino) {
        this.treino = treino;
        this.metrica = new Metrica();
    }

    public void finalizarSessao() {
        metrica.registrarCalorias(treino.calcularTotalCalorias());
    }
}
