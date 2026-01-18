import java.util.ArrayList;

public class Treino {
    private ArrayList<AtividadeFisica> atividades = new ArrayList<>();

    public void adicionarAtividade(AtividadeFisica atividade) {
        atividades.add(atividade);
    }

    public double calcularTotalCalorias() {
        double total = 0;
        for (AtividadeFisica a : atividades) {
            total += a.calcularCalorias();
        }
        return total;
    }
}

