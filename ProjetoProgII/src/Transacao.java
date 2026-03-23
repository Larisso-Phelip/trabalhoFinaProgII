import java.time.LocalDate;

public class Transacao {

    protected Cliente comprador;
    protected Funcionario vendedor;
    protected Imovel imovel;
    protected LocalDate dataTransacao;
    protected static Integer nContador = 0;
    protected FormaPagamento formaPagamento;
    protected Double comissaoImobiliaria;
    protected Double comissaoFuncionario;


    public Transacao(Cliente comprador, Funcionario vendedor, Imovel imovel, LocalDate dataTransacao, FormaPagamento formaPagamento) {
        this.comprador = comprador;
        this.vendedor = vendedor;
        this.imovel = imovel;
        this.dataTransacao = dataTransacao;
        this.formaPagamento = formaPagamento;
        this.comissaoFuncionario = imovel.valorDeVenda * 0.05;
        this.comissaoImobiliaria =  imovel.valorDeVenda * 0.1;
        this.nContador++;
    }

    public Transacao(Cliente comprador, Funcionario vendedor, Imovel imovel, int dayOfYear, FormaPagamento pagamento) {
    }

    public Cliente getComprador() {
        return comprador;
    }

    public void setComprador(Cliente comprador) {
        this.comprador = comprador;
    }

    public Funcionario getVendedor() {
        return vendedor;
    }

    public void setVendedor(Funcionario vendedor) {
        this.vendedor = vendedor;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public void setImovel(Imovel imovel) {
        this.imovel = imovel;
    }

    public LocalDate getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(LocalDate dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public static Integer getnContador() {
        return nContador;
    }

    public static void setnContador(Integer nContador) {
        Transacao.nContador = nContador;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Double getComissaoImobiliaria() {
        return comissaoImobiliaria;
    }

    public void setComissaoImobiliaria(Double comissaoImobiliaria) {
        this.comissaoImobiliaria = comissaoImobiliaria;
    }

    public Double getComissaoFuncionario() {
        return comissaoFuncionario;
    }

    public void setComissaoFuncionario(Double comissaoFuncionario) {
        this.comissaoFuncionario = comissaoFuncionario;
    }

    @Override
    public String toString() {
        return "Transacao{" +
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
