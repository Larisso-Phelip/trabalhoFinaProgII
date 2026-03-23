import java.util.ArrayList;
import java.util.List;

public class Funcionario extends Pessoa{

    private String cargo;
    private String usuario;
    private String senha;
    private Double salario;
    private List<Transacao> transacoes;

    public Funcionario() {}

    public Funcionario(String nome, String cpf,Endereco endereco,String telefone,String cargo, String usuario, String senha, Double salario) {
        super(nome,cpf,endereco, telefone);
        this.cargo = cargo;
        this.usuario = usuario;
        this.senha = senha;
        this.salario = salario;
        this.transacoes = new ArrayList<>();
    }

    public Double calcularSalarioComissao(List<Transacao> transacoes){
        return salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    public void setTransacoes(List<Transacao> transacoes) {
        this.transacoes = transacoes;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "cargo='" + cargo + '\'' +
                ", usuario='" + usuario + '\'' +
                ", senha='" + senha + '\'' +
                ", salario=" + salario +
                ", transacoes=" + transacoes +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", endereco=" + endereco +
                ", telefoneContato=" + telefoneContato +
                '}';
    }
}
