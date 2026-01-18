public class Recomendacao {

    public PlanoTreinamento recomendarPlano() {
        PlanoTreinamento plano = new PlanoTreinamento("Condicionamento Físico");
        plano.adicionarExercicio(new Exercicio("Corrida", "Pernas", "Média"));
        plano.adicionarExercicio(new Exercicio("Flexão", "Peito", "Alta"));
        return plano;
    }
}
