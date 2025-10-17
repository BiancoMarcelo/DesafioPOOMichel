class Apartamento extends Imovel{
    public Apartamento(String endereco, int numero, boolean alugado, Proprietario proprietario) {
        super(endereco, numero, alugado, proprietario);
        this.alugado = alugado;
    }

    @Override
    public Integer calcularAluguel(int meses) {
        int valorBase = 1500;
        int valorTotal = valorBase * meses;

        if (meses < 12) {
            return valorTotal;
        } else if (meses < 24) {
            return (int) (valorTotal * 0.9);
        } else if (meses < 36) {
            return (int) (valorTotal * 0.8);
        } else {
            return (int) (valorTotal * 0.7);
        }
    }

    @Override
    public boolean estaAlugado() {
        return super.estaAlugado();
    }

    public String getStatusAluguel() {
        if (this.alugado){
            return "O apartamento de número " + getNumero() + " esta alugado";
        } else {
            return "O apartamento de número "  + getNumero() + " esta disponivel";
        }
    }




}
