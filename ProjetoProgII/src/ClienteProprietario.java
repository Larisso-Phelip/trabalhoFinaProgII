import java.util.ArrayList;
import java.util.List;

public class ClienteProprietario extends Cliente{

    private List<Imovel> imoveis;

    public ClienteProprietario() {}

    public ClienteProprietario(String nome,String cpf,Endereco endereco,String telefone, String email,String profissao,EstadoCivil estadoCivil,Sexo sexo){
        super(nome,cpf,endereco, telefone, email,profissao,estadoCivil,sexo);
        this.imoveis = new ArrayList<>();
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    public void setImoveis(List<Imovel> imoveis) {
        this.imoveis = imoveis;
    }
    @Override
    public String toString() {
        return "ClienteProprietario" + "\nNome= " + nome + "\nCPF= " + cpf +
                "\nEndereço=" + endereco.toString() + "\nProfissão= " + profissao +
                "\nEstado Civíl= " + estadoCivil + "\nSexo= " + sexo + "\n" +
                "Telefones para Contato= " +  telefoneContato+ "\n" +
                "Quantidade de Imoveis= " + imoveis.size() + "\n";
    }

}
