import java.util.ArrayList;
import java.util.List;

public abstract class Pessoa {
    protected String nome;
    protected String cpf;
    protected Endereco endereco;
    protected List<String> telefoneContato =  new ArrayList<>();

    public Pessoa() {}

    public Pessoa(String nome, String cpf, Endereco endereco, String telefoneContato) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefoneContato.add(telefoneContato);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<String> getTelefonesContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(ArrayList<String> telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    // metodos
    public void adicionarTelefone(String telefone){
        this.telefoneContato.add(telefone);
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", endereco=" + endereco +
                ", telefoneContato=" + telefoneContato +
                '}';
    }
}
