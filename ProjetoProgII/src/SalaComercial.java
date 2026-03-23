import java.time.LocalDate;

public class SalaComercial extends Imovel{

    private Integer qntBanheiros;
    private Integer qntComodos;

    public SalaComercial(){}

    public SalaComercial(Integer id, LocalDate dataConstrucao, Double areaM2, Endereco endereco,
                         EstadoImovel disponibilidade, Double valorDeVenda, Double valorDeLocacao,
                         Integer qntBanheiros, Integer qntComodos) {
        super (id,dataConstrucao, areaM2, endereco, disponibilidade,valorDeVenda, valorDeLocacao);
        this.qntBanheiros = qntBanheiros;
        this.qntComodos = qntComodos;
    }

    public Integer getQntBanheiros() {
        return qntBanheiros;
    }

    public void setQntBanheiros(Integer qntBanheiros) {
        this.qntBanheiros = qntBanheiros;
    }

    public Integer getQntComodos() {
        return qntComodos;
    }

    public void setQntComodos(Integer qntComodos) {
        this.qntComodos = qntComodos;
    }
    @Override
    public String toString() {
        return "Sala Comercial" +
                "\nQuantidade de Banheiros= " + qntBanheiros +
                " || Quantidade de Comodos= " + qntComodos +
                "\nData de Construção= " + dataConstrucao +
                "\nArea em Metros Quadrados= " + areaM2 +
                "\nEndereço= " + endereco +
                "\nDisponibilidade= " + disponibilidade +
                "\nData de Disponibilidade= " + dataDisponibilidade +
                "Proprietarios =" + proprietarios +
                " }";
    }


}
