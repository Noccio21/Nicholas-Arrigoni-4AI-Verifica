package personaggi;

public class Mago extends Personaggio { // Classe Mago che estende la classe astratta Personaggio

    // Costruttore
    public Mago(String nome, int livello, int puntiVita) {
        super(nome, livello, puntiVita);
    }

    // Implementazione del metodo attacca()
    @Override
    public void attacca() {
        System.out.println(nome + " lancia una sfera infuocata ai nemici");
    }

    // Implementazione del metodo difendi()
    @Override
    public void difendi() {
        System.out.println(nome + " crea uno scudo per proteggersi dai nemici ");
    }
}
