import com.sun.source.tree.Tree;

import java.lang.reflect.Array;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Matheus", "41998379404");
        ListaClientes lista = new ListaClientes();
        Scanner sc = new Scanner(System.in);
        int num = 1;
        int outraOpcao;
        do {

            System.out.println("-----------------------------------------");
            System.out.println("\tSISTEMA OFICINA");
            System.out.println("-----------------------------------------");
            System.out.println("\nEscolha uma opçao:");
            System.out.println("[1] - Adicionar um cliente\n" +
                    "[2] - Adicionar carro do cliente\n[3] - Listar clientes\n[4] - Listar carros do cliente\n" +
                    "[5] - Excluir cliente\n[6] - Criar ordem de serviço");
            System.out.println("-----------------------------------------");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome o cliente: ");
                    String nome = sc.nextLine();

                    System.out.println("Digite o telefone do cliente: ");
                    String telefone = sc.nextLine();

                    Cliente newClient = new Cliente(nome, telefone);
                    lista.adicionarCliente(newClient);

                    System.out.println("Cliente adicionado com sucesso!");

                    break;

                case 2:

                    System.out.println("Digite o nome do cliente: ");
                    String nome2 = sc.nextLine();

                    Cliente clienteEncontrado = lista.buscarCliente(nome2);

                    if (clienteEncontrado != null) {
                        System.out.print("Digite a marca do carro: ");
                        String marca = sc.nextLine();

                        System.out.print("Digite o modelo do carro: ");
                        String modelo = sc.nextLine();

                        System.out.print("Digite o ano do carro: ");
                        int ano = sc.nextInt();
                        sc.nextLine();

                        Automovel novoAutomovel = new Automovel(marca, modelo, ano);
                        clienteEncontrado.adicionarCarro(novoAutomovel);

                        System.out.println("Automovel adicioado com sucesso!");
                    } else {
                        System.out.println("Cliente não encontrado");
                    }

                    break;

                case 3:
                    lista.listarMeusClientes();
                    break;

                case 4:
                    System.out.println("Digite o nome do cliente: ");
                    String nomeBusca = sc.nextLine();

                    Cliente clienteBuscar = lista.buscarCliente(nomeBusca);

                    if (clienteBuscar != null) {
                        clienteBuscar.listarAutomoveis();
                    }
                    break;
                case 5:
                    lista.listarMeusClientes();

                    System.out.println("Digite o nome do cliente que deseja escluir: ");
                    String nomeExcluir = sc.nextLine();

                    lista.removerCliente(nomeExcluir);
                    System.out.println("Cliente excluido com sucesso!\n\n");
                    break;

                default:
                    System.out.println("Opção invalida, digite uma opção valida!\n\n");

            }
            System.out.println("-----------------------------------------");
            System.out.println("Deseja fazer outra operação:\n[1] - SIM\n[2] - NÃO");
            System.out.println("-----------------------------------------");
            outraOpcao = sc.nextInt();
            sc.nextLine();

        } while (outraOpcao == 1);

    }
}
