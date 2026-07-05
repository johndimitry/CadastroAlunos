import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            Cadastro cadastro = new Cadastro();

            cadastro.cadastrarAluno(new Aluno("John", "123456", "123.456.789-00",
                    (short)20, "Engenharia de Software",
                    "john@email.com", "(11)99999-9999", "Ativo"));

            cadastro.cadastrarAluno(new Aluno("Mariany", "654321", "987.654.321-00",
                    (short)22, "Medicina Veterinária",
                    "mary@email.com", "(11)88888-8888", "Ativo"));

            cadastro.cadastrarAluno(new Aluno("Daniel", "789012", "456.789.123-00",
                    (short)21, "Direito Penal",
                    "buga@email.com", "(11)77777-7777", "Ativo"));

            cadastro.cadastrarAluno(new Aluno("Ana", "210987", "321.654.987-00",
                    (short)23, "Finanças",
                    "ana@email.com", "(11)66666-6666", "Ativo"));

            cadastro.cadastrarAluno(new Aluno("Guilherme", "345678", "654.321.987-00",
                    (short)24, "Administração",
                    "gui@email.com", "(11)55555-5555", "Ativo"));

            cadastro.cadastrarAluno(new Aluno("Beatriz", "876543", "789.123.456-00",
                    (short)25, "Psicologia",
                    "bia@email.com", "(11)44444-4444", "Ativo"));

            cadastro.cadastrarAluno(new Aluno("Kenric", "432109", "987.321.654-00",
                    (short)26, "ADS",
                    "kenric@email.com", "(11)33333-3333", "Inativo"));

            cadastro.cadastrarAluno(new Aluno("Livia", "567890", "123.987.456-00",
                    (short)27, "Relações Internacionais",
                    "livia@email.com", "(11)22222-2222", "Ativo"));

            int opcao;

            do {

                System.out.println("\n========== MENU ==========");
                System.out.println("1 - Listar alunos");
                System.out.println("2 - Buscar matrícula");
                System.out.println("3 - Remover aluno");
                System.out.println("4 - Quantidade de alunos");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1:

                        cadastro.listarAlunos();

                        break;

                    case 2:

                        System.out.print("Digite a matrícula: ");
                        String matricula = sc.nextLine();

                        Aluno aluno = cadastro.buscarPorMatricula(matricula);

                        if (aluno != null) {
                            System.out.println(aluno);
                        } else {
                            System.out.println("Aluno não encontrado.");
                        }

                        break;

                    case 3:

                        System.out.print("Digite a matrícula: ");
                        matricula = sc.nextLine();

                        if (cadastro.removerAluno(matricula)) {
                            System.out.println("Aluno removido com sucesso.");
                        } else {
                            System.out.println("Aluno não encontrado.");
                        }

                        break;

                    case 4:

                        System.out.println("Quantidade de alunos cadastrados: "
                                + cadastro.quantidadeAlunos());

                        break;

                    case 0:

                        System.out.println("Encerrando o programa...");

                        break;

                    default:

                        System.out.println("Opção inválida.");

                }

            } while (opcao != 0);

        }

    }
}