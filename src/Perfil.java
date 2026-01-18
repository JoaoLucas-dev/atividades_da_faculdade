public class Perfil {
    private double peso;
    private int idade;
    private double altura;

    public Perfil(double peso, int idade, double altura) {
        this.peso = peso;
        this.idade = idade;
        this.altura = altura;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }
}

