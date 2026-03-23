import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Imobiliaria {
    private String nome;
    private String cnpj;
    private List<Imovel> imoveis;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;
    private List<Transacao> transacoes;
    private Double totalFaturamento;

    public Imobiliaria(String nome, String cnpj) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.imoveis = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();

        // CRIANDO ALGUNS IMÓVEIS
        Casa casa1 = new Casa(1,LocalDate.of(2021, 1, 22), 80.0,
                new Endereco("Rua 01", "68500-000", 22, "Bairro 01"),
                EstadoImovel.DISPONIVEL_VENDA, 350000.0, 1500.0, 4, 2, 1,
                1, 1, true, "Casa massa");

        Casa casa2 = new Casa(2,LocalDate.of(2025, 5, 12), 80.0,
                new Endereco("Rua 01", "68500-000", 22, "Bairro 02"),
                EstadoImovel.DISPONIVEL_LOCACAO, 400000.0, 2000.0, 4, 2, 1,
                1, 1, false, "Casa massa 02");


        Apartamento apartamento1 = new Apartamento(3,LocalDate.of(2020, 1, 22), 80.0,
                new Endereco("Rua 02", "68000-000", 212, "Bairro 01"),
                EstadoImovel.DISPONIVEL_VENDA_ALUGUEL, 350000.0, 1500.0, 4, 2, 1,
                1, 1, false, "Apartamento massa", 4, 150.0, true);

        // CRIANDO PROPRIETÁRIOS
        ClienteProprietario proprietario1 = new ClienteProprietario("Raimundin", "32423423423", new Endereco("Rua 01", "68500-000", 22, "Bairro 02"),
                "3423423423", "2asdasdas@gmil.com", "Pedreiro", EstadoCivil.CASADO, Sexo.MASCULINO);

        ClienteProprietario proprietario2 = new ClienteProprietario("Maria", "3242332433423", new Endereco("Rua 01", "68500-000", 22, "Bairro 02"),
                "32131233423", "2aASDASsdas@gmil.com", "Professora", EstadoCivil.CASADO, Sexo.FEMININO);

        ClienteProprietario proprietario3 = new ClienteProprietario("Carlinhos", "3242332433423", new Endereco("Rua 04", "68500-000", 12, "Bairro 05"),
                "32131233423", "2adasdsdas@gmil.com", "Ferreiro", EstadoCivil.CASADO, Sexo.MASCULINO);

        // DESIGNAR OS IMOVEIS AOS PROPRIETÁRIOS - aqui adiciona na lista de proprietários do imovel
        casa1.proprietarios.add(proprietario1); // DESIGNAR A CASA 1 PARA DOIS PROPRIETÁRIOS
        casa1.proprietarios.add(proprietario2);

        casa2.proprietarios.add(proprietario3); // DESIGNAR A CASA2 E O APARTAMENTO PARA O MESMO PROPRIETARIO.
        apartamento1.proprietarios.add(proprietario3);

        // DESIGNAR OS PROPRIETARIOS AOS IMOVEIS - aqui adiciona na lista de imoveis do proprietario
        proprietario1.getImoveis().add(casa1);
        proprietario2.getImoveis().add(casa1);
        proprietario3.getImoveis().add(casa2);
        proprietario3.getImoveis().add(apartamento1);

        // ADICIONANDO OS PROPRIETÁRIOS CRIADOS NA LISTA DE PROPRIETARIOS
        this.clientes.add(proprietario1);
        this.clientes.add(proprietario2);
        this.clientes.add(proprietario3);

        // ADICIONA OS IMOVEIS CRIADOS NA LISTA DE IMOVEIS
        this.imoveis.add(casa1);
        this.imoveis.add(casa2);
        this.imoveis.add(apartamento1);


        this.transacoes = new ArrayList<>();

        // DEIXANDO UM FUCIONÁRIO CRIADO
        this.funcionarios.add(new Funcionario("Domingos", "123.456.789-10", new Endereco("Rua 02", "68000-000", 212, "Bairro 01"),
                "949999-9999", "Vendedor", "usuario", "senha", 2150.0));

        this.totalFaturamento = 0.0;

    }

    public Double getTotalFaturamento() {
        return totalFaturamento;
    }

    public void setTotalFaturamento(Double totalFaturamento) {
        this.totalFaturamento = totalFaturamento;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    public void setTransacoes(ArrayList<Transacao> transacoes) {
        this.transacoes = transacoes;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    public void setImoveis(ArrayList<Imovel> imoveis) {
        this.imoveis = imoveis;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void cadastrarCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }

    public void cadastrarFuncionario(Funcionario funcionario) {
        this.funcionarios.add(funcionario);
    }

    public void cadastrarImoveis(Imovel imovel) {
        this.imoveis.add(imovel);
    }

    public void adicionarTransacao(Transacao transacao) {
        this.transacoes.add(transacao);
    }

    public void calcularTotalFaturamento() {
        for (Transacao transacao : transacoes) {
            this.totalFaturamento += transacao.getComissaoImobiliaria();
        }
        IO.println("total de faturamento da imobiliaria: R$ " + this.totalFaturamento);
    }


}