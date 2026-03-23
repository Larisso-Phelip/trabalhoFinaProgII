public class Fiador extends Pessoa{

    public Fiador(String nome, String cpf, Endereco endereco, String t) {
        super(nome, cpf, endereco, t);

    }
    @Override
    public String toString() {
        return "Fiador" +
                "\nNome= " + nome +
                "\nCPF= " + cpf +
                "\nEndereco= " + endereco.toString() +
                "\nTelefones para Contato= " + telefoneContato;
    }
}
