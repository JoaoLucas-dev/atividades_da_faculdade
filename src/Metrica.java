public class Metrica {
    private int passos;
    private double distancia;
    private double calorias;

    public void registrarPassos(int passos) {
        this.passos += passos;
    }

    public void registrarDistancia(double distancia) {
        this.distancia += distancia;
    }

    public void registrarCalorias(double calorias) {
        this.calorias += calorias;
    }
}
