public class Usuario {
    private String nome;
    private String email;
    private Perfil perfil;
    private Meta meta;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void criarPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public void definirMeta(Meta meta) {
        this.meta = meta;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public Meta getMeta() {
        return meta;
    }
}

