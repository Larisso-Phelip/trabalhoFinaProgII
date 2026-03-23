import java.time.LocalDate;

public class Casa extends Imovel{
    private Integer qntQuartos;
    private Integer qntSuites;
    private Integer qntSalaEstar;
    private Integer qntSalaJantar;
    private Integer vagasGaragem;
    private Boolean possuiArmario;
    private String descricao;

    public Casa(){}

    public Casa(Integer id, LocalDate dataConstrucao, Double areaM2, Endereco endereco, EstadoImovel disponibilidade, Double valorDeVenda, Double valorDeLocacao, Integer qntQuartos, Integer qntSuites, Integer qntSalaEstar, Integer qntSalaJantar, Integer vagasGaragem, Boolean possuiArmario, String descricao) {
        super(id,dataConstrucao, areaM2, endereco, disponibilidade,valorDeVenda, valorDeLocacao);
        this.qntQuartos = qntQuartos;
        this.qntSuites = qntSuites;
        this.qntSalaEstar = qntSalaEstar;
        this.qntSalaJantar = qntSalaJantar;
        this.vagasGaragem = vagasGaragem;
        this.possuiArmario = possuiArmario;
        this.descricao = descricao;
    }

    public Integer getQntQuartos() {
        return qntQuartos;
    }

    public void setQntQuartos(Integer qntQuartos) {
        this.qntQuartos = qntQuartos;
    }

    public Integer getQntSuites() {
        return qntSuites;
    }

    public void setQntSuites(Integer qntSuites) {
        this.qntSuites = qntSuites;
    }

    public Integer getQntSalaEstar() {
        return qntSalaEstar;
    }

    public void setQntSalaEstar(Integer qntSalaEstar) {
        this.qntSalaEstar = qntSalaEstar;
    }

    public Integer getVagasGaragem() {
        return vagasGaragem;
    }

    public void setVagasGaragem(Integer vagasGaragem) {
        this.vagasGaragem = vagasGaragem;
    }

    public Boolean getPossuiArmario() {
        return possuiArmario;
    }

    public void setPossuiArmario(Boolean possuiArmario) {
        this.possuiArmario = possuiArmario;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    @Override
    public String toString() {
        return "Casa" +
                "\nQuantidade de Quartos= " + qntQuartos +
                "  || Quantidade de Suites= " + qntSuites +
                "\nQuantidade de Salas de Estar= " + qntSalaEstar +
                "  || Quantidade de Salas de Jantar= " + qntSalaJantar +
                "\nQuantidaed de Vagas Na Garagem= " + vagasGaragem +
                "  || Possui Armario= " + possuiArmario +
                "\nDescrição do Imóvel" + descricao +
                "\nData da Construção= " + dataConstrucao +
                "\nArea em Metros Quadrados= " + areaM2 +
                "\nEndereco= " + endereco +
                "\nDisponibilidade= " + disponibilidade +
                "\nData da Disponibilidade= " + dataDisponibilidade +
                "\nProprietarios= " + proprietarios;
    }

}
