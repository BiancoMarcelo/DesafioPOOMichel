import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Menu {

    private static List<Imovel> imoveis = new ArrayList<>();
    private static List<Inquilino> inquilinos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Proprietario marcelo = Proprietario.buscaNome("Marcelo Bianco");
        Proprietario marcio = Proprietario.buscaNome("Marcio Bianco");
        Casa casa = new Casa("Rua William Booth", 213, true, marcelo);
        imoveis.add(casa);
        Apartamento apartamento = new Apartamento("Rua Dona Maria Custodia", 197, false, marcio);
        imoveis.add(apartamento);
        int opcao;

        do {
            System.out.println("\n=== SISTEMA IMOBILIÁRIO ===");
            System.out.println("1. Cadastrar Casa");
            System.out.println("2. Cadastrar Apartamento");
            System.out.println("3. Listar Imóveis");
            System.out.println("4. Deletar Imóvel");
            System.out.println("5. Calcular Aluguel por Período");
            System.out.println("6. Alugar Imóvel");
            System.out.println("7. Disponibilizar Imóvel");
            System.out.println("8. Cadastro de novo inquilino");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarCasa();
                    break;
                case 2:
                    cadastrarApartamento();
                    break;
                case 3:
                    listarImoveis();
                    break;
                case 4:
                   deletarImovel();
                    break;
                case 5:
                    calculoAluguelPeriodo();
                    break;
                case 6:
                    alugarImovel();
                    break;
                case 7:
                    disponibilizarImovel();
                    break;
                case 8:
                    cadastroInquilo();
                    break;
                case 0:
                    System.out.println("Saindo do sistema");
                    break;
                default:
                    System.out.println("Opção Invalida");
            }
        } while (opcao != 0);
    }

    private static void cadastroInquilo() {
        System.out.println("Digite o nome do Inquilino: ");
        String nome = scanner.nextLine();
        System.out.println("Digite o numero do inquilino: ");
        String telefone = scanner.nextLine();
        System.out.println("Digite o CPF do inquilino: ");
        String cpf = scanner.nextLine();
        Inquilino inquilino = new Inquilino(nome, telefone, cpf);
        inquilinos.add(inquilino);
        System.out.println("Inquilino adicionado com sucesso! ");
        for (int i = 0; i < inquilinos.size(); i++) {
            Inquilino inquilino1 = inquilinos.get(i);
            System.out.println("Nome do inquilino " + inquilino1.getNome());
            System.out.println("Contato do inquilino " + inquilino1.getTelefone());
            System.out.println("CPF do inquilino " + inquilino1.getCpf());
        };
    }

    private static void calculoAluguelPeriodo() {
        listarImoveis();
        System.out.println("Digite o numero do imóvel que deseja disponibilizar para locação: ");
        int opcao = scanner.nextInt() - 1;
        Imovel imovel = imoveis.get(opcao);
        System.out.println("Escolha quantos meses você deseja calcular o aluguel: ");
        int meses = scanner.nextInt();
        Integer resultado = imovel.calcularAluguel(meses);

        System.out.println("O valor do aluguel é: R$" + resultado);


    }

    private static void disponibilizarImovel() {
        listarImoveis();
        System.out.println("Digite o numero do imóvel que deseja disponibilizar para locação: ");
        int opcao = scanner.nextInt() - 1;
        if (opcao >= 0 && opcao < imoveis.size()){
            Imovel imovel = imoveis.get(opcao);
            if (imovel.estaAlugado()){
                imovel.setAlugado(false);
                System.out.println(imovel instanceof Casa ? "Casa " : "Apartamento " + " disponibilizado para locação com sucesso");
            } else {
                System.out.println("Imóvel já esta disponível para locação");
            }
        }
    }

    private static void alugarImovel() {
        listarImoveis();
        System.out.println("Digite o numero do imóvel que deseja alugar: ");
        int opcao = scanner.nextInt() - 1;
        if (opcao >= 0 && opcao < imoveis.size()) {
            Imovel imovel = imoveis.get(opcao);
            if (!imovel.estaAlugado()) {
                imovel.setAlugado(true);
                System.out.println(imovel instanceof Casa ? "Casa " : "Apartamento " + " alugado com sucesso");
            } else {
                System.out.println("Imóvel já esta alugado");
            }

        } else {
            System.out.println("Numero inválido!");
        }
    }


    private static void deletarImovel() {
        listarImoveis();
        System.out.println("Digite o numero do imóvel que deseja deletar: ");
        int deletar = scanner.nextInt() - 1; //lembrar que a lista começa no numero 0, embora a gente tenha adicionado +1 na listagem

        if (deletar >= 0 && deletar < imoveis.size()) {
            System.out.println("Deseja realmente deletar esse imovel? \n 1- Sim \n 2- Não");
            int escolha = scanner.nextInt();
            if (escolha == 1) {
                Imovel imovelRemovido = imoveis.remove(deletar);
                System.out.println("O imovel: " + imovelRemovido.getEndereco() + " foi deletado com sucesso");
            }
        }
    }

    private static void listarImoveis() {
        System.out.println("Imóveis cadastrados na plataforma: \n");
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado");
            return;
        }

        for (int i = 0; i < imoveis.size(); i++) {
            Imovel imovel = imoveis.get(i);
            System.out.println("\n" + (i + 1) + ". " +
                    (imovel instanceof Casa ? "CASA " : "APARTAMENTO"));
            System.out.println("Endereço: " + imovel.getEndereco() + ", " + imovel.getNumero());
            System.out.println("Proprietario: " + imovel.getProprietario());
            System.out.println("Status: " + (imovel.estaAlugado() ? "ALUGADO" : "DISPONIVEL"));


        }
    }

    private static void cadastrarApartamento() {
        System.out.println("\n CADASTRO DE NOVO APTO ");
        System.out.println("Digite o endereço do APTO: ");
        String endereco = scanner.nextLine();
        System.out.println("Digite o numero do APTO: ");
        int numero = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Escreva o nome do proprietário: ");
        String proprietario = scanner.nextLine();
        System.out.println("Digite o numero de telefone do proprietário: ");
        String telefone = scanner.nextLine();
        System.out.println("Digite o CPF do proprietário: ");
        String cpf = scanner.nextLine();
        Proprietario proprietario1 = new Proprietario(proprietario, telefone, cpf);
        Apartamento apartamento = new Apartamento(endereco, numero, false, proprietario1);
        imoveis.add(apartamento);
        System.out.println("Apartamento cadastrado com sucesso!");
    }

    private static void cadastrarCasa() {
        System.out.println("\n CADASTRO DE NOVA CASA ");
        System.out.println("Digite o endereço da casa: ");
        String endereco = scanner.nextLine();
        System.out.println("Digite o numero da casa: ");
        int numero = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Escreva o nome do proprietário: ");
        String proprietario = scanner.nextLine();
        System.out.println("Digite o numero de telefone do proprietário: ");
        String telefone = scanner.nextLine();
        System.out.println("Digite o CPF do proprietário: ");
        String cpf = scanner.nextLine();
        Proprietario proprietario1 = new Proprietario(proprietario, telefone, cpf);

        Casa casa = new Casa(endereco, numero, false, proprietario1);
        imoveis.add(casa);
        System.out.println("Casa cadastrada com sucesso!");

    }


}
