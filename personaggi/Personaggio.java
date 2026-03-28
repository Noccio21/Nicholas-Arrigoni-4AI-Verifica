package personaggi;

public abstract class Personaggio {
    protected String nome;
    protected int livello;
    protected int puntiVita;// Classe astratta che rappresenta un personaggio generico con nome,livello e i
                            // suoi puntivita

    // Costruttore
    public Personaggio(String nome, int livello, int puntiVita) {
        this.nome = nome;
        this.livello = livello;
        this.puntiVita = puntiVita;
    }

    // Metodo astratto per l'attacco
    public abstract void attacca();

    // Metodo astratto per la difesa
    public abstract void difendi();

    // Restituisce il nome del personaggio
    public String getNome() {
        return nome;
    }

    // Restituisce il livello del personaggio
    public int getLivello() {
        return livello;
    }

    // Restituisce i punti vita del personaggio
    public int getPuntiVita() {
        return puntiVita;
    }
}