public class Carro extends Automovel implements Rastreavel {
    private String placa;
    private boolean rastreadorAtivado;

    public Carro(String nome, int velocidadeMaxima, String placa) {
        super(nome, velocidadeMaxima, 4);
        this.placa = placa;
        this.rastreadorAtivado = false;
    }

    public String getPlaca() {
        return this.placa;
    }

    public boolean getRastreadorAtivado() {
        return this.rastreadorAtivado;
    }

    @Override 
    public void mover(double distanciaKm) {
        avancar(distanciaKm);
        System.out.println(getNome() + " rodou " + distanciaKm + " km pelo asfalto \n");
    }

    // metodos de contrato com a interface
    @Override 
    public void ativaRastreador() {
        this.rastreadorAtivado = true;
        System.out.println("Rastreador de " + getNome() + " placa " + getPlaca() + " ativado. \n");
    }

    @Override 
    public String localizacaoAtual() {
        if (!rastreadorAtivado) {
            return "rastreador desligado";
        }
        return "km " + percorrido + " na rodovia \n";
    }
}
