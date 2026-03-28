package GiocoUtils;

import personaggi.*;// Importa tutte le classi presenti nel package "personaggi(guerriero e mago)"

import java.util.ArrayList;

public class GiocoMain {

    public static void main(String[] args) {

        ArrayList<Personaggio> personaggi = new ArrayList<>();

        personaggi.add(new Guerriero("Pippo", 16, 200));// Creazione personaggio Guerriero
        personaggi.add(new Mago("Merlino", 9, 110));// Creazione personaggio Mago
        personaggi.add(new Arcere("Topolino", 11, 180));// Creazione personaggio Arcere

        for (Personaggio p : personaggi) {
            GiocoUtils.stampaStatus(p);

            p.attacca();
            p.difendi();

            System.out.println();
        }
    }
}