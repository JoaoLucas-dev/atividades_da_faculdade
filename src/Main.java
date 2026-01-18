public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("João", "joao@email.com");
        Perfil perfil = new Perfil(70, 20, 1.75);
        usuario.criarPerfil(perfil);

        Meta meta = new Meta(8000, 500);
        usuario.definirMeta(meta);

        Treino treino = new Treino();
        treino.adicionarAtividade(new AtividadeFisica("Caminhada", 30));

        SessaoTreino sessao = new SessaoTreino(treino);
        sessao.finalizarSessao();

        Recomendacao recomendacao = new Recomendacao();
        PlanoTreinamento plano = recomendacao.recomendarPlano();

        System.out.println("IMC: " + perfil.calcularIMC());
    }
}
