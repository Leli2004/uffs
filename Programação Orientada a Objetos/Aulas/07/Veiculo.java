
public abstract class Veiculo {
    public String nome;
    public int velocidadeMaxima;
    public double percorrido;

    public Veiculo(String nome, int velocidadeMaxima) {
        this.nome = nome;
        this.velocidadeMaxima = velocidadeMaxima;
        this.percorrido = 0;
    }

    // comportamento concreto
    public void ligar() {
        System.out.println(this.nome + " ligado! \n");
    }

    public void desligar() {
        System.out.println(this.nome + " desligado! \n");
    }

    // contrato => comportamento abstrato
    public abstract void mover(double distanciaKm);

    public abstract String meioDeLocomocao();

    // porta de entrada para as subclasses
    protected void avancar(double km) {
        if(km <= 0 ) {
            throw new IllegalArgumentException("Distância deve ser positiva");
        }

        this.percorrido += km;
    }

    // getters
    public String getNome() {
        return this.nome;
    }

    public int getVelocidadeMaxima() {
        return this.velocidadeMaxima;
    }

    public double getPercorrido() {
        return this.percorrido;
    }

}
