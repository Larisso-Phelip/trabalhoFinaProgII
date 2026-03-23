import java.util.ArrayList;
import java.util.List;

public abstract class Cliente extends Pessoa{
    protected String email;
    protected String profissao;
    protected EstadoCivil estadoCivil;
    protected Sexo sexo;

    public Cliente() {}

    public Cliente(String nome, String cpf, Endereco endereco,String telefone, String email, String profissao, EstadoCivil estadoCivil, Sexo sexo) {
        super(nome,cpf,endereco, telefone);
        this.email = email;
        this.profissao = profissao;
        this.estadoCivil = estadoCivil;
        this.sexo = sexo;

    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }


    @Override
    public String toString() {
        return "Cliente{" +
                "endereco=" + this.endereco +
                ", cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                ", telefonesContato=" + getTelefonesContato() +
                ", sexo=" + sexo +
                ", estadoCivil=" + estadoCivil +
                ", profissao='" + profissao + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
