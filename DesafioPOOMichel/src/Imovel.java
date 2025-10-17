abstract class Imovel {
    protected String endereco;
    protected int numero;
    protected boolean alugado;
    private Proprietario proprietario;

    public Imovel(String endereco, int numero, boolean alugado, Proprietario proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.alugado = false;
        this.proprietario = proprietario;
    }

    public boolean estaAlugado(){
        return alugado;
    }


    public abstract Integer calcularAluguel(int meses);

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public String contatoProprietario() {
        return proprietario.getContato();

    }



}
