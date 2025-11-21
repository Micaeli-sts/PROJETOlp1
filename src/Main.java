import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        ListaEncadeada lista = new ListaEncadeada();
        int opc;


        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1 - Inserir no início");
            System.out.println("2 - Inserir no fim");
            System.out.println("3 - Inserir em posição");
            System.out.println("4 - Remover no início");
            System.out.println("5 - Remover no fim");
            System.out.println("6 - Remover por posição");
            System.out.println("7 - Verificar posição de um aluno");
            System.out.println("8 - Pesquisar aluno pelo nome");
            System.out.println("9 - Listar todos os alunos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();
            sc.nextLine();


            switch (opc) {


                case 1 -> {
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    lista.inserirInicio(new Aluno(nome));
                    System.out.println(" Aluno inserido no início!");
                }


                case 2 -> {
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    lista.inserirFim(new Aluno(nome));
                    System.out.println(" Aluno inserido no fim!");
                }


                case 3 -> {
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    System.out.print("Posição para inserir: ");
                    int pos = sc.nextInt();
                    lista.inserirPosicao(new Aluno(nome), pos);
                    System.out.println(" Aluno inserido na posição " + pos + "!");
                }


                case 4 -> {
                    lista.removerInicio();
                    System.out.println(" Primeiro aluno removido!");
                }


                case 5 -> {
                    lista.removerFim();
                    System.out.println(" Último aluno removido!");
                }


                case 6 -> {
                    System.out.print("Posição para remover: ");
                    int pos = sc.nextInt();
                    lista.removerPosicao(pos);
                    System.out.println(" Aluno removido da posição " + pos + "!");
                }


                case 7 -> {
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    int p = lista.verificarPosicao(nome);


                    if (p == -1)
                        System.out.println(" Aluno não encontrado!");
                    else
                        System.out.println(" Aluno encontrado na posição: " + p);
                }


                case 8 -> {
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    boolean achou = lista.pesquisar(nome);


                    if (achou)
                        System.out.println(" Aluno encontrado!");
                    else
                        System.out.println(" Aluno não encontrado!");
                }


                case 9 -> {
                    System.out.println("\n LISTA DE ALUNOS:");
                    lista.listar();
                }


                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println(" Opção inválida!");
            }


        } while (opc != 0);


        sc.close();
    }
}

