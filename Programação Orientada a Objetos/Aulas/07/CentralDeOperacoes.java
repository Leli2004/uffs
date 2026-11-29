
public class CentralDeOperacoes {

    public static void percorreRota(Veiculo[] frota, double distanciaKm) {
        System.out.println("\n======= Rota de " + distanciaKm + " KMs ======= \n");

        for(Veiculo v : frota) {
            v.ligar();
            v.mover(distanciaKm);
            System.out.println("=> " + v);
        }
    }

    public static void conferiRastreio(Veiculo[] frota) {
        System.out.println("\n======= Rastreio ======= \n");

        for(Veiculo v : frota) {
            if (v instanceof Rastreavel) {
                Rastreavel r = (Rastreavel) v;
                
                r.ativaRastreador();
                System.out.println("=> " + v.getNome() + ": " + r.localizacaoAtual());
            }
        }
    }

    public static void acionarResgate(MeioDeResgate[] equipe, String local) {
        System.out.println("\n======= Resgate em "+ local + " ======= \n");

        for(MeioDeResgate m : equipe) {
            System.out.println(m.protocolo());
            m.atenderOcorrencia(local);
        }
    }

    public static void main(String[] args) {
        Carro carro = new Carro("Sandero", 200, "ABC-1234");
        Moto moto = new Moto("CB 500", 180);
        Lancha lancha = new Lancha("Netuno", 70, 8);
        Aviao aviao = new Aviao("ATR-72", 510, 25000, 100);
        Helicoptero helicoptero = new Helicoptero("Esquilo", 260, 80);
        Jetski jetski = new Jetski("Sea-doo", 95);

        Veiculo[] frota = {carro, moto, lancha, aviao, helicoptero, jetski};
        percorreRota(frota, 13);
        conferiRastreio(frota);

        MeioDeResgate[] equipe = {lancha, helicoptero};
        acionarResgate(equipe, "Praia do sul");
    }
}
