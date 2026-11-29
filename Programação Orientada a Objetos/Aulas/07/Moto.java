public class Moto extends Automovel {

    public Moto(String nome, int velocidadeMaxima) {
        super(nome, velocidadeMaxima, 2);
    }

    @Override 
    public void mover(double distanciaKm) {
        avancar(distanciaKm);
        System.out.println(getNome() + " costurou " + distanciaKm + " km pelo transito\n");
    }
}