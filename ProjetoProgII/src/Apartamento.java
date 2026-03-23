import java.time.LocalDate;

public class Apartamento extends Imovel {
    private Integer qntQuartos;
    private Integer qntSuites;
    private Integer qntSalaEstar;
    private Integer qntSalaJantar;
    private Integer vagasGaragem;
    private Boolean possuiArmario;
    private String descricao;
    private Integer andar;
    private Double valorCondominio;
    private Boolean portaria24h;

    public Apartamento(){}

    public Apartamento(Integer id, LocalDate dataConstrucao, Double areaM2, Endereco endereco, EstadoImovel disponibilidade, Double valorDeVenda,
                       Double valorDeLocacao, Integer qntQuartos, Integer qntSuites, Integer qntSalaEstar,Integer qntSalaJantar,
                       Integer vagasGaragem, Boolean possuiArmario, String descricao, Integer andar, Double valorCondominio, Boolean portaria24h) {
        super(id,dataConstrucao, areaM2, endereco, disponibilidade, valorDeVenda, valorDeLocacao);
        this.qntQuartos = qntQuartos;
        this.qntSuites = qntSuites;
        this.qntSalaEstar = qntSalaEstar;
        this.qntSalaJantar = qntSalaJantar;
        this.vagasGaragem = vagasGaragem;
        this.possuiArmario = possuiArmario;
        this.descricao = descricao;
        this.andar = andar;
        this.valorCondominio = valorCondominio;
        this.portaria24h = portaria24h;
    }

    public Integer getVagasGaragem() {
        return vagasGaragem;
    }

    public void setVagasGaragem(Integer vagasGaragem) {
        this.vagasGaragem = vagasGaragem;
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

    public Integer getAndar() {
        return andar;
    }

    public void setAndar(Integer andar) {
        this.andar = andar;
    }

    public Double getValorCondominio() {
        return valorCondominio;
    }

    public void setValorCondominio(Double valorCondominio) {
        this.valorCondominio = valorCondominio;
    }

    public Boolean getPortaria24h() {
        return portaria24h;
    }

    public void setPortaria24h(Boolean portaria24h) {
        this.portaria24h = portaria24h;
    }


    @Override
    public String toString() {
        return "Apartamento" +
                "\nQuantidade de Quartos= " + qntQuartos +
                "  || Quantidade de Suites= " + qntSuites +
                "\nQuantidade de Salas de Estar= " + qntSalaEstar +
                "  || Quantidade de Salas de Jantar= " + qntSalaJantar +
                "\nQuantidaed de Vagas Na Garagem= " + vagasGaragem +
                "  || Possui Armario= " + possuiArmario +
                "\nDescrição do Imóvel" + descricao +
                "\nAndar= " + andar +
                "\nValor do Condominio= R$ " + valorCondominio +
                "  ||  Portaria 24horas= " + portaria24h +
                "Data de Construção= " + dataConstrucao +
                "\nÁrea em Metros Quadrados= " + areaM2 +
                "\nEndereço= " + endereco +
                "\nDisponibilidade= " + disponibilidade +
                "Data de Disponibilidade= " + dataDisponibilidade +
                "\nProprietarios=" + proprietarios;
    }
}
