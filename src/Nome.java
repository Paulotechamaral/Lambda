public class Nome {

    private String nome;


    public Nome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }

    @FunctionalInterface
    interface  FiltroNome{
        boolean testar(String nome);

    }
}
