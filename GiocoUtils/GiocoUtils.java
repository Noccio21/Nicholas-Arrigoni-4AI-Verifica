package GiocoUtils;

import personaggi.Personaggio;

public class GiocoUtils {

    public static void stampaStatus(Personaggio p) {
        System.out.println("Nome: " + p.getNome());//stampa nome del personaggio
        System.out.println("Livello: " + p.getLivello());//stampa il livello del personaggio
        System.out.println("Punti Vita: " + p.getPuntiVita());//stampa i punti vita del personaggio
    }
}