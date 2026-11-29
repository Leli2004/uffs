public class Lancha extends Barco implements Rastreavel, MeioDeResgate {
    private int passageiros;
    private boolean rastreadorAtivado;

    public Lancha(String nome, int velocidadeMaxima, int passageiros) {
        super(nome, velocidadeMaxima, 0.9);
        this.passageiros = passageiros;
    }

    public int getPassageiros() {
        return this.passageiros;
    }

    @Override 
    public void mover(double distanciaKm) {
        avancar(distanciaKm);
        System.out.println(getNome() + " navegou " + distanciaKm + " km com " + getPassageiros() + " a bordo. \n");
    }

    // metodos de contrato com a interface -> Rastreavel
    @Override 
    public void ativaRastreador() {
        this.rastreadorAtivado = true;
        System.out.println("Rastreador de " + getNome() + " ativado. \n");
    }

    @Override 
    public String localizacaoAtual() {
        if (!rastreadorAtivado) {
            return "rastreador desligado";
        }
        return "km " + percorrido + " no canal de acesso boia 7. \n";
    }

    // metodos de contrato com a interface -> MeioDeResgate
    @Override
    public void atenderOcorrencia(String local) {
        System.out.println(getNome() + " saiu para " + local + " com " + CAPACIDADE_MINIMA + "socoristas a bordo. \n");
    }
}