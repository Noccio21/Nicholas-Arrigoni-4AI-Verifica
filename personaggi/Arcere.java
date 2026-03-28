package personaggi;

public class Arcere extends Personaggio {// Classe Arcere che estende la classe astratta Personaggio
    // Costruttore
    public Arcere(String nome, int livello, int puntiVita) {
        super(nome, livello, puntiVita);
    }

    // Implementazione del metodo attacca()
    @Override
    public void attacca() {
        System.out.println(nome + " attacca i nemici con il suo arco   ");
    }

    // Implementazione del metodo attacca()
    @Override
    public void difendi() {
        System.out.println(nome + " si difende dai nemici nascondendosi dietro il muro   ");
    }
}