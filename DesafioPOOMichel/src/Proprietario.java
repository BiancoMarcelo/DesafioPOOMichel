import java.util.Arrays;
import java.util.List;

public class Proprietario {
    public String nome;
    public String telefone;
    public String cpf;

    @Override
    public String toString() {
        return nome + "\nTelefone: " + telefone + "\nCPF: " + cpf;
    }

    public String getContato() {
        return nome + " - Tel: " + telefone;
    }

    public Proprietario(String nome, String telefone, String cpf) {
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getcpf() {
        return cpf;
    }

    public void setcpf(String cpf) {
        this.cpf = cpf;
    }

   static final List<Proprietario> proprietarios = Arrays.asList(
            new Proprietario("Marcelo Bianco", "11985518523", "45544529809"),
            new Proprietario("Marcio Bianco", "1199262551", "12593870893")
   );

    static Proprietario buscaNome(String nome) {
        return proprietarios.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }


}
