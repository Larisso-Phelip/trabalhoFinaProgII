import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;

public abstract class Imovel {
    protected Integer id;
    protected LocalDate dataConstrucao;
    protected Double areaM2;
    protected Endereco endereco;
    protected List<ClienteProprietario> proprietarios;
    protected EstadoImovel disponibilidade;
    protected LocalDate dataDisponibilidade; // DATA EM QUE FOI ADICIONADO NA IMOBILIARIA
    protected Double valorDeVenda;
    protected Double valorDeLocacao;

    public Imovel() {}

    public Imovel(Integer id,LocalDate dataConstrucao, Double areaM2, Endereco endereco, EstadoImovel disponibilidade,
                  Double valorDeVenda, Double valorDeLocacao) {
       this.id = id;
        this.dataConstrucao = dataConstrucao;
        this.areaM2 = areaM2;
        this.endereco = endereco;
        this.disponibilidade = disponibilidade;
        this.valorDeVenda = valorDeVenda;
        this.valorDeLocacao = valorDeLocacao;
        this.proprietarios = new ArrayList<>();
        this.dataDisponibilidade = LocalDate.now();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDataConstrucao() {
        return dataConstrucao;
    }

    public void setDataConstrucao(LocalDate dataConstrucao) {
        this.dataConstrucao = dataConstrucao;
    }

    public Double getAreaM2() {
        return areaM2;
    }

    public void setAreaM2(Double areaM2) {
        this.areaM2 = areaM2;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<ClienteProprietario> getProprietarios() {
        return proprietarios;
    }

    public void setProprietarios(List<ClienteProprietario> proprietarios) {
        this.proprietarios = proprietarios;
    }

    public EstadoImovel getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(EstadoImovel disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public LocalDate getDataDisponibilidade() {
        return dataDisponibilidade;
    }

    public void setDataDisponibilidade(LocalDate dataDisponibilidade) {
        this.dataDisponibilidade = dataDisponibilidade;
    }

    public Double getValorDeVenda() {
        return valorDeVenda;
    }

    public void setValorDeVenda(Double valorDeVenda) {
        this.valorDeVenda = valorDeVenda;
    }

    public Double getValorDeLocacao() {
        return valorDeLocacao;
    }

    public void setValorDeLocacao(Double valorDeLocacao) {
        this.valorDeLocacao = valorDeLocacao;
    }

    public void adicionarNovoProprietario(ClienteProprietario novoProprietario) {
        this.proprietarios.add(novoProprietario);
    }

    @Override
    public String toString() {
        return "Imovel{" +
                "dataConstrucao=" + dataConstrucao +
                ", areaM2=" + areaM2 +
                ", endereco=" + endereco +
                ", proprietarios=" + proprietarios +
                ", disponibilidade=" + disponibilidade +
                ", dataDisponibilidade=" + dataDisponibilidade +
                '}';
    }
}
