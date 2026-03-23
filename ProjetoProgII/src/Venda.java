import java.time.LocalDate;

public class Venda extends Transacao{

    public Venda(Cliente comprador, Funcionario vendedor, Imovel imovel, LocalDate dataTransacao, FormaPagamento formaPagamento) {
        super(comprador, vendedor, imovel, dataTransacao, formaPagamento);

    }

    public void calcularComissaoImobiliaria(){
        this.comissaoImobiliaria =  imovel.valorDeVenda * 0.1;
    }

    public void calcularComissaoFuncionario(){
        this.comissaoFuncionario = this.imovel.valorDeVenda * 0.05;
    }

    public void vendido(){
        this.imovel.disponibilidade = EstadoImovel.VENDIDO;
        this.imovel.proprietarios.clear();
        ClienteProprietario novoProprietario = new ClienteProprietario(comprador.nome, comprador.cpf, comprador.endereco,
                comprador.telefoneContato.getFirst(), comprador.email, comprador.profissao, comprador.estadoCivil, comprador.sexo);
        this.imovel.proprietarios.add(novoProprietario);
        novoProprietario.getImoveis().add(imovel);
    }

    @Override
    public String toString() {
        return "Venda{" +
                "comprador=" + comprador +
                ", vendedor=" + vendedor +
                ", imovel=" + imovel +
                ", dataTransacao=" + dataTransacao +
                ", formaPagamento=" + formaPagamento +
                ", comissaoImobiliaria=" + comissaoImobiliaria +
                ", comissaoFuncionario=" + comissaoFuncionario +
                '}';
    }
}
