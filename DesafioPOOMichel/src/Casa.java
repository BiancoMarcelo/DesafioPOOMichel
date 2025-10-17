class Casa extends Imovel {

    public Casa(String endereco, int numero, boolean alugado, Proprietario proprietario) {
        super(endereco, numero, alugado, proprietario);
        this.alugado = alugado; // define o status do aluguel
    }

    @Override
    public boolean estaAlugado() {
        return alugado;
    }

    @Override
    public Integer calcularAluguel(int meses) {
        int valorBase = 1200;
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

    public String getStatusAluguel() {
        if (this.alugado){
            return "A casa está alugada";
        } else {
            return "A casa está disponível";
        }
    }




}
