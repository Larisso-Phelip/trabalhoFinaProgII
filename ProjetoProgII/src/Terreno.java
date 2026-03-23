import java.time.LocalDate;

public class Terreno extends Imovel{

    private Double largura;
    private Double comprimento;
    private Boolean possuiAclive;
    private Boolean possuiDeclive;

    public Terreno(){}

    public Terreno(Integer id,LocalDate dataConstrucao, Double areaM2, Endereco endereco, EstadoImovel disponibilidade,
                   Double valorDeVenda, Double valorDeLocacao, Double largura, Double comprimento, Boolean possuiAclive,
                   Boolean possuiDeclive) {
        super(id,dataConstrucao, areaM2, endereco, disponibilidade,valorDeVenda, valorDeLocacao);
        this.largura = largura;
        this.comprimento = comprimento;
        this.possuiAclive = possuiAclive;
        this.possuiDeclive = possuiDeclive;
    }

    public Double getLargura() {
        return largura;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }

    public Double getComprimento() {
        return comprimento;
    }

    public void setComprimento(Double comprimento) {
        this.comprimento = comprimento;
    }

    public Boolean getPossuiAclive() {
        return possuiAclive;
    }

    public void setPossuiAclive(Boolean possuiAclive) {
        this.possuiAclive = possuiAclive;
    }

    public Boolean getPossuiDeclive() {
        return possuiDeclive;
    }

    public void setPossuiDeclive(Boolean possuiDeclive) {
        this.possuiDeclive = possuiDeclive;
    }

    @Override
    public String toString() {
        return "Terreno{" +
                "largura=" + largura +
                ", comprimento=" + comprimento +
                ", possuiAclive=" + possuiAclive +
                ", possuiDeclive=" + possuiDeclive +
                ", dataConstrucao=" + dataConstrucao +
                ", areaM2=" + areaM2 +
                ", endereco=" + endereco +
                ", proprietarios=" + proprietarios +
                ", disponibilidade=" + disponibilidade +
                ", dataDisponibilidade=" + dataDisponibilidade +
                '}';
    }
}
