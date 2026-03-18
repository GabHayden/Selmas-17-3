package exercicio03;

public class Usuario {
    String nome;
    long cpf;
    String tipoTarifa;

    public Usuario(long cpf, String nome, String tipoTarifa) {
        this.cpf = cpf;
        this.tipoTarifa = tipoTarifa;
        this.nome = nome;
    }
}
