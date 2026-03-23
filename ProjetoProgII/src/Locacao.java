import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Locacao extends Transacao{
    private List<Fiador> fiadores;
    private List<String> indicacoes;

    public Locacao(ClienteUsuario comprador, Funcionario vendedor, Imovel imovel, LocalDate dataTransacao, FormaPagamento formaPagamento) {
        super(comprador, vendedor, imovel, dataTransacao, formaPagamento);
        this.fiadores = new ArrayList<>();
        this.indicacoes = new  ArrayList<>();
    }

    public List<Fiador> getFiadores() {
        return fiadores;
    }

    public void setFiadores(List<Fiador> fiadores) {
        this.fiadores = fiadores;
    }

    public List<String> getIndicacoes() {
        return indicacoes;
    }

    public void setIndicacoes(List<String> indicacoes) {
        this.indicacoes = indicacoes;
    }

    @Override
    public String toString() {
        return "Locacao{" +
                "fiadores=" + fiadores +
                ", indicacoes=" + indicacoes +
                ", comprador=" + comprador +
                ", vendedor=" + vendedor +
                ", imovel=" + imovel +
                ", dataTransacao=" + dataTransacao +
                ", formaPagamento=" + formaPagamento +
                ", comissaoImobiliaria=" + comissaoImobiliaria +
                ", comissaoFuncionario=" + comissaoFuncionario +
                '}';
    }
}
