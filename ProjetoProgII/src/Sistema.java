import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Sistema {
    static void main () {
        Scanner scanner = new Scanner(System.in);

        //String nomeImobiliaria = JOptionPane.showInputDialog("DIGITE O NOME DA IMOBILIARIA");
        //String cnpj = JOptionPane.showInputDialog("DIGITE O CNPJ");

        //Imobiliaria im2 = new Imobiliaria(nomeImobiliaria, cnpj);
        Imobiliaria im = new Imobiliaria("CARLINHOS CORP", "324234234234234");

        int menu ;

        do{

            menu = Integer.parseInt(JOptionPane.showInputDialog("BEM VINDO A IMOBILIARIA \n1- NOVO CLIENTE\n2- NOVO FUNCIONARIO" +
                    "\n3- NOVO TRANSAÇÃO\n4- NOVO IMOVEL\n5- INFORMACOES DE IMOVEIS \n0- SAIR DO PROGRAMA"));
            if (menu == 1){
                String nome = JOptionPane.showInputDialog("DIGITE SEU NOME:");
                String cpf = JOptionPane.showInputDialog("DIGITE SEU CPF:");
                String rua = JOptionPane.showInputDialog("Infome seu endereco:\nNome da rua");
                String cep = JOptionPane.showInputDialog("Infome seu endereco:\nCep:");
                int numero = Integer.parseInt(JOptionPane.showInputDialog("Infome seu endereco:\nNumero:"));
                String bairro = JOptionPane.showInputDialog("Infome seu endereco:\nBairro:");
                Endereco endereco = new Endereco(rua, cep, numero, bairro);
                String telefoneContato = JOptionPane.showInputDialog("Digite um numero para contato:");
                String email = JOptionPane.showInputDialog("Informe seu email:");
                String profissao = JOptionPane.showInputDialog("Informe seu profissao:");
                EstadoCivil estadoCivil = (EstadoCivil) JOptionPane.showInputDialog(
                        null,
                        "Opcoes:",
                        "Seleção de estado civil",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        EstadoCivil.values(),
                        EstadoCivil.SOLTEIRO
                );
                Sexo sexo = (Sexo) JOptionPane.showInputDialog(
                        null,
                        "Opcoes",
                        "Selecao de sexo",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        Sexo.values(),
                        Sexo.OUTRO
                );
                if (estadoCivil != null && sexo != null) {

                    // INSTANCIAÇÃO DO OBJETO
                    ClienteUsuario novoCliente = new ClienteUsuario(
                            nome,
                            cpf,
                            endereco,
                            telefoneContato,
                            email,
                            profissao,
                            estadoCivil,
                            sexo
                    );

                    im.cadastrarCliente(novoCliente);

                    JOptionPane.showMessageDialog(null, "Cliente " + novoCliente.getNome() + " cadastrado com sucesso!");

                } else {
                    JOptionPane.showMessageDialog(null, "Cadastro cancelado: Estado Civil ou Sexo não selecionados.");
                }

            }else if (menu == 2){
                String nome = JOptionPane.showInputDialog("DIGITE SEU NOME:");
                String cpf = JOptionPane.showInputDialog("DIGITE SEU CPF:");
                String rua = JOptionPane.showInputDialog("Infome seu endereco:\nNome da rua");
                String cep = JOptionPane.showInputDialog("Infome seu endereco:\nCep:");
                int numero = Integer.parseInt(JOptionPane.showInputDialog("Infome seu endereco:\nNumero:"));
                String bairro = JOptionPane.showInputDialog("Infome seu endereco:\nBairro:");
                Endereco endereco = new Endereco(rua, cep, numero, bairro);
                String telefoneContato = JOptionPane.showInputDialog("Digite um numero para contato:");
                String cargo = JOptionPane.showInputDialog("qual cargo trabalha:");
                String usuario = JOptionPane.showInputDialog("Informe seu username:");
                String senha = JOptionPane.showInputDialog("Informe seu senha:");
                Double salario = Double.parseDouble(JOptionPane.showInputDialog("Informe seu salario:"));
                Funcionario funcionario = new Funcionario(nome,cpf,endereco,telefoneContato,cargo,usuario,senha,salario);
            }else if (menu == 3){
                String compradorNome = JOptionPane.showInputDialog("nome de usuario");
                Cliente comprador = new ClienteUsuario();
                for(Cliente c : im.getClientes()){
                    if (c.getNome().equals(compradorNome)){
                        comprador = c;
                        JOptionPane.showMessageDialog(null, "Cliente " + compradorNome + " encontrado com sucesso!");
                        break;
                    }
                }
                String vendedorNome = JOptionPane.showInputDialog("nome do vendedor");
                Funcionario vendedor = new Funcionario();
                for(Funcionario f : im.getFuncionarios()){
                    if (f.getNome().equals(vendedorNome)){
                        vendedor = f;
                        break;
                    }
                }
                Imovel imovel = null;
                String input = JOptionPane.showInputDialog("Escolha o tipo do imovel:"+ "\n1-Casa:\n2-Apartamento\n3-Sala Comercial\n4-Terreno");
                if (input != null) {
                    try {
                        int opcao = Integer.parseInt(input);

                        switch (opcao) {
                            case 1:
                                imovel = new Casa();
                                break;
                            case 2:
                                imovel = new Apartamento();
                                break;
                            case 3:
                                imovel = new SalaComercial();
                                break;
                            case 4:
                                imovel = new Terreno();
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Opção inválida!");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Por favor, digite apenas números.");
                    }

                    int idImovel = Integer.parseInt(JOptionPane.showInputDialog("ID do Imovel:"));
                for(Imovel i : im.getImoveis()){
                    if(i.getId().equals(idImovel)){
                        imovel = i;
                        JOptionPane.showMessageDialog(null,"Imovel encontrado!");
                        break;
                    }
                        JOptionPane.showMessageDialog(null,"Imovel nao encontrado!");
                    }
                }
                FormaPagamento pagamento =(FormaPagamento) JOptionPane.showInputDialog(
                        null,
                        "Opcoes",
                        "Forma de pagamento:",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        FormaPagamento.values(),
                        FormaPagamento.DEBITO
                );
                Venda transacao = new Venda(comprador,vendedor,imovel, LocalDate.now(),pagamento);
                transacao.vendido();
                JOptionPane.showMessageDialog(null,"Transacao realizada com sucesso!");
            }else if (menu == 4){
                int id = Integer.parseInt(JOptionPane.showInputDialog("DIGITE o id do imovel:"));
                String dataInput = JOptionPane.showInputDialog(null, "Digite a data de Construcao (dd/MM/yyyy):");

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataConstrucao = LocalDate.parse(dataInput, formatter);

                JOptionPane.showMessageDialog(null, "Data recebida: " + dataConstrucao);
                double aream2 = Double.parseDouble(JOptionPane.showInputDialog("Tamanho em metro quadrado :"));

                String rua = JOptionPane.showInputDialog("Infome seu endereco:\nNome da rua");
                String cep = JOptionPane.showInputDialog("Infome seu endereco:\nCep:");
                int numero = Integer.parseInt(JOptionPane.showInputDialog("Infome seu endereco:\nNumero:"));
                String bairro = JOptionPane.showInputDialog("Infome seu endereco:\nBairro:");
                Endereco endereco = new Endereco(rua, cep, numero, bairro);

                EstadoImovel disponibilidade =(EstadoImovel) JOptionPane.showInputDialog(
                        null,
                        "Opcoes",
                        "Disponibilidade do Imovel:",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        EstadoImovel.values(),
                        EstadoImovel.DISPONIVEL_VENDA_ALUGUEL

                );
                double valorDeVenda = Double.parseDouble(JOptionPane.showInputDialog("Valor de venda:"));
                double valorDeAluguel = Double.parseDouble(JOptionPane.showInputDialog("Valor de aluguel:"));
                Imovel imovel = null;
                String input = JOptionPane.showInputDialog("Escolha o tipo do imovel:"+ "\n1-Casa:\n2-Apartamento\n3-Sala Comercial\n4-Terreno");
                    try {
                        int opcao = Integer.parseInt(input);

                        switch (opcao) {
                            case 1:
                                int qtdQuartos = Integer.parseInt(JOptionPane.showInputDialog("quantidade de quartos:"));
                                int qtdSuites = Integer.parseInt(JOptionPane.showInputDialog("quantidade de suites:"));
                                int qtdSalaEstar = Integer.parseInt(JOptionPane.showInputDialog("quantidade de salas de estar:"));
                                int qntSalaJantar =  Integer.parseInt(JOptionPane.showInputDialog("quantidade de salas de jantar:"));
                                int vagasGaragem = Integer.parseInt(JOptionPane.showInputDialog("quantidade de vagas de garagem:"));
                                int possuiArmario = JOptionPane.showConfirmDialog(
                                        null,
                                        "A Casa possui Armarios?",
                                        "Seleção",
                                        JOptionPane.YES_NO_OPTION
                                );
                                boolean possui = (possuiArmario == JOptionPane.YES_OPTION);
                                String descricao = JOptionPane.showInputDialog("Adicione uma descricao ao imovel");
                                imovel = new Casa(id,dataConstrucao,aream2,endereco,disponibilidade,valorDeVenda,valorDeAluguel,qtdQuartos,qtdSuites,qtdSalaEstar,qntSalaJantar,vagasGaragem,possui,descricao);
                                im.cadastrarImoveis(imovel);
                                JOptionPane.showMessageDialog(null, "Casa cadastrada com sucesso!");
                                break;
                            case 2:
                                int qtdQuartos1 = Integer.parseInt(JOptionPane.showInputDialog("quantidade de quartos:"));
                                int qtdSuites1 = Integer.parseInt(JOptionPane.showInputDialog("quantidade de suites:"));
                                int qtdSalaEstar1 = Integer.parseInt(JOptionPane.showInputDialog("quantidade de salas de estar:"));
                                int qntSalaJantar1 =  Integer.parseInt(JOptionPane.showInputDialog("quantidade de salas de jantar:"));
                                int vagasGaragem1 = Integer.parseInt(JOptionPane.showInputDialog("quantidade de vagas de garagem:"));
                                int possuiArmario1 = JOptionPane.showConfirmDialog(
                                        null,
                                        "O apartamento possui Armarios?",
                                        "Seleção",
                                        JOptionPane.YES_NO_OPTION
                                );
                                boolean possui1 = (possuiArmario1 == JOptionPane.YES_OPTION);
                                String descricao1 = JOptionPane.showInputDialog("Adicione uma descricao ao imovel");
                                int andar = Integer.parseInt(JOptionPane.showInputDialog("Qual andar fica o apartamento:"));
                                Double valorCondominho = Double.parseDouble(JOptionPane.showInputDialog("Valor de condominho:"));
                                int possuiPortaria24h = JOptionPane.showConfirmDialog(
                                        null,
                                        "O apartamento possui Armarios?",
                                        "Seleção",
                                        JOptionPane.YES_NO_OPTION
                                );
                                boolean possui2 = (possuiPortaria24h == JOptionPane.YES_OPTION);
                                imovel = new Apartamento(id,dataConstrucao,aream2,endereco,disponibilidade,valorDeVenda,valorDeAluguel,qtdQuartos1,qtdSuites1,qtdSalaEstar1,qntSalaJantar1,vagasGaragem1,possui1,descricao1,andar,valorCondominho,possui2);
                                im.cadastrarImoveis(imovel);
                                JOptionPane.showMessageDialog(null, "Apartamento cadastrado com sucesso!");
                                break;
                            case 3:
                                int qtdBanheiros = Integer.parseInt(JOptionPane.showInputDialog("Digite o qtd de banheiros:"));
                                int qtdComodos = Integer.parseInt(JOptionPane.showInputDialog("Digite o qtd de comodos:"));
                                imovel = new SalaComercial(id,dataConstrucao,aream2,endereco,disponibilidade,valorDeVenda,valorDeAluguel,qtdBanheiros,qtdComodos);
                                im.cadastrarImoveis(imovel);
                                JOptionPane.showMessageDialog(null, "Sala comercial cadastrada com sucesso!");
                                break;
                            case 4:
                                double largura = Double.parseDouble(JOptionPane.showInputDialog("Largura do terreno :"));
                                double comprimento = Double.parseDouble(JOptionPane.showInputDialog("Comprimento do terreno :"));
                                int possuiAclive = JOptionPane.showConfirmDialog(
                                        null,
                                        "O terreno possui Aclive?",
                                        "Seleção",
                                        JOptionPane.YES_NO_OPTION
                                );
                                boolean concorda = (possuiAclive == JOptionPane.YES_OPTION);
                                int possuiDeclive = JOptionPane.showConfirmDialog(
                                        null,
                                        "O terreno possui Declive?",
                                        "Seleção",
                                        JOptionPane.YES_NO_OPTION
                                );
                                boolean concorda1 = (possuiAclive == JOptionPane.YES_OPTION);
                                imovel = new Terreno(id,dataConstrucao,aream2,endereco,disponibilidade,valorDeVenda,
                                        valorDeAluguel,largura,comprimento,concorda,concorda1);
                                im.cadastrarImoveis(imovel);
                                JOptionPane.showMessageDialog(null, "terreno cadastrado com sucesso!");
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Opção inválida!");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Por favor, digite apenas números.");
                    }
            } else if (menu == 5) {
                for(Imovel i : im.getImoveis()){
                    JOptionPane.showMessageDialog(null,"\nID: "+((Imovel)i).getId()+"\nMetro Quadrado: "+
                            ((Imovel)i).getAreaM2()+"\nData de Construcao: " +((Imovel)i).getDataConstrucao()+ "\nValor locacao: "
                            + ((Imovel)i).getValorDeLocacao() +"\nValor venda: "+((Imovel)i).getValorDeVenda()+"\nDisponibilidade: "
                            +((Imovel)i).getDisponibilidade()+"\nEndereco: "+((Imovel)i).getEndereco()+"\n"+((Imovel)i).getProprietarios());
                }
            }

        }while(menu != 0);

        scanner.close();
    }
}
