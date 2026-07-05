public class Aluno {

    private String nome;
    private final String matricula;
    private final String cpf;
    private final short idade;
    private String curso;
    private String email;
    private String telefone;
    private String situacao;

    public Aluno(String nome, String matricula, String cpf, short idade,
                 String curso, String email, String telefone, String situacao) {

        this.nome = nome;
        this.matricula = matricula;
        this.cpf = cpf;
        this.idade = idade;
        this.curso = curso;
        this.email = email;
        this.telefone = telefone;
        this.situacao = situacao;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCpf() {
        return cpf;
    }

    public short getIdade() {
        return idade;
    }

    public String getCurso() {
        return curso;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    @Override
    public String toString() {
        return "\n===============================" +
                "\nNome: " + nome +
                "\nMatrícula: " + matricula +
                "\nCPF: " + cpf +
                "\nIdade: " + idade +
                "\nCurso: " + curso +
                "\nEmail: " + email +
                "\nTelefone: " + telefone +
                "\nSituação: " + situacao +
                "\n===============================";
    }
}