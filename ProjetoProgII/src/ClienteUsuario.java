import java.util.ArrayList;
import java.util.List;

public class ClienteUsuario extends Cliente{

    private List<Fiador> fiadores;
    private List<String> indicadores;

    public ClienteUsuario() {}

    public ClienteUsuario(String nome,String cpf,Endereco endereco,String telefoneContato, String email,String profissao, EstadoCivil estadoCivil,Sexo sexo) {
        super(nome,cpf,endereco, telefoneContato, email,profissao,estadoCivil,sexo);
    }
    @Override
    public String toString() {
        return "ClienteProprietario" + "\nNome= " + nome + "\nCPF= " + cpf +
                "\nEndereço=" + endereco.toString() + "\nProfissão= " + profissao +
                "\nEstado Civíl= " + estadoCivil + "\nSexo= " + sexo + "\n" +
                "Telefones para Contato= " +  telefoneContato+ "\n";
    }
}
