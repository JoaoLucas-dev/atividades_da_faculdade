import java.util.ArrayList;

public class PlanoTreinamento {
    private String objetivo;
    private ArrayList<Exercicio> exercicios = new ArrayList<>();

    public PlanoTreinamento(String objetivo) {
        this.objetivo = objetivo;
    }

    public void adicionarExercicio(Exercicio exercicio) {
        exercicios.add(exercicio);
    }
}

