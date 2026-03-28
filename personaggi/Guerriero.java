package personaggi;

public class Guerriero extends Personaggio {// Classe Guerriero che estende la classe astratta Personaggio
    // Costruttore
    public Guerriero(String nome, int livello, int puntiVita) {
        super(nome, livello, puntiVita);
    }

    // Implementazione del metodo attacca()
    @Override
    public void attacca() {
        System.out.println(nome + " attacca i nemici con la sua spada  ");
    }

    // Implementazione del metodo attacca()
    @Override
    public void difendi() {
        System.out.println(nome + " si difende dai nemici con il suo scudo  ");
    }
}