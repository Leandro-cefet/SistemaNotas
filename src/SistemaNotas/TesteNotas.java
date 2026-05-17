package SistemaNotas;

import java.util.Scanner;

public class TesteNotas {

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        // 1 - Criando turma
        
        GerenciadorTurma turma = new GerenciadorTurma("3º Ano A");

        // 2 - Criando alunos
        
        Aluno aluno1 = new Aluno("Keslei", "101");

        Aluno aluno2 = new Aluno("Assucena", "102");

        Aluno aluno3 = new Aluno();

        // Lançando notas iniciais
        
        aluno1.lancarNotas(7.0, 8.0, 9.0);

        aluno2.lancarNotas(5.0, 6.0, 4.0);

        // 3 - Alterando dados do aluno default
        
        aluno3.lancarNotas(10.0, 9.0, 8.0);

        // 4 - Cadastrando alunos
        
        turma.cadastrarAluno(aluno1);

        turma.cadastrarAluno(aluno2);

        turma.cadastrarAluno(aluno3);

        int opcao;

        // Menu interativo
        do {

            System.out.println();
            System.out.println("===== SISTEMA DE NOTAS – 3º Ano A =====\n");

            System.out.println("1 – Emitir boletins de todos os alunos");

            System.out.println("2 – Exibir quantidade de alunos aprovados");

            System.out.println("3 – Exibir aluno com maior média");

            System.out.println("4 – Lançar notas para um aluno pelo índice");

            System.out.println("0 – Sair do sistema");

            System.out.print("\nEscolha uma opção: ");

            opcao = leia.nextInt();

            switch (opcao) {

                case 1:

                    turma.emitirBoletins();

                    break;

                case 2:

                    int aprovados = turma.contarAprovados();

                    System.out.println("\nQuantidade de aprovados: " + aprovados);

                    break;

                case 3:

                    turma.exibirMaiorMedia();

                    break;

                case 4:

                    int indice;

                    double n1;
                    double n2;
                    double n3;

                    System.out.print("\nDigite o índice do aluno (0, 1 ou 2): ");

                    indice = leia.nextInt();

                    // Verificação do índice
                    
                    if (indice >= 0 && indice <= 2) 
                    {
                    	System.out.print("Digite a nota 1: ");
                        n1 = leia.nextDouble();

                        System.out.print("Digite a nota 2: ");
                        n2 = leia.nextDouble();

                        System.out.print("Digite a nota 3: ");
                        n3 = leia.nextDouble();

                        turma.getAluno(indice).lancarNotas(n1, n2, n3);

                        System.out.println("Boletim atualizado:");

                        turma.getAluno(indice).exibirBoletim();

                    } 
                    else 
                    {

                        System.out.println("\nÍndice inválido.");
                    }

                    break;
                    
                case 0:

                    System.out.println("\nSistema encerrado.");

                    break;

                default:

                    System.out.println("\nOpção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        leia.close();
    }
}

