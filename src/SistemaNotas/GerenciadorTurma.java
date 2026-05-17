package SistemaNotas;

public class GerenciadorTurma {

    // Atributos privados
	
    private String nomeTurma;

    private Aluno[] alunos;

    private int contador;

    // Construtor parametrizado
    
    public GerenciadorTurma(String nomeTurma) {

        this.nomeTurma = nomeTurma;

        alunos = new Aluno[4];

        contador = 0;
    }

    // Método para cadastrar aluno
    
    public void cadastrarAluno(Aluno a) {

        if (contador < alunos.length) 
        {
        	alunos[contador] = a;
        	contador++;
        } 
        else 
        {

            System.out.println("\nTurma com capacidade máxima atingida.");
        }
    }

    // Método para emitir boletins
    
    public void emitirBoletins() {

        System.out.println("===== BOLETINS DA TURMA " + nomeTurma + " =====\n");

        for (int i = 0; i < contador; i++) 
        {
        	alunos[i].exibirBoletim();
        }
    }

    // Método para contar aprovados
    
    public int contarAprovados() {

        int quantidade = 0;

        for (int i = 0; i < contador; i++) 
        {
        	if (alunos[i].verificarSituacao().equals("APROVADO")) 
        	{
        		quantidade++;
            }
        }

        return quantidade;
    }

    // Método para exibir maior média
    
    public void exibirMaiorMedia() {

        double maiorMedia = alunos[0].getMedia();

        String nomeAluno = alunos[0].getNome();

        for (int i = 1; i < contador; i++) 
        {
        	if (alunos[i].getMedia() > maiorMedia) 
        	{
        		maiorMedia = alunos[i].getMedia();

                nomeAluno = alunos[i].getNome();
            }
        }

        System.out.println("\nAluno com maior média:");

        System.out.println("Nome: " + nomeAluno);

        System.out.printf("Média: %.2f\n", maiorMedia);
    }

    // Método do aluno pelo índice
    public Aluno getAluno(int indice) {return alunos[indice];}
}

