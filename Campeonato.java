package CocheDeChoque;

import java.util.ArrayList;

public class Campeonato {
    public static void main (String [] args){

        ArrayList <CocheDeCarreras> lista = new ArrayList<>();

        lista.add(new PrototipoLM("Toyota", "GR010", 340, true));
        lista.add(new PrototipoLM("Peugeot", "9X8", 330, false));

        // Gran Turismo
        lista.add(new GranTurismo("Porsche", "911 GT3", 310, 50));
        lista.add(new GranTurismo("Ferrari", "488 GT", 305, 60));


        for (CocheDeCarreras coche : lista) {
            coche.mostrarDatos();
            coche.competir();
            System.out.println(".,.,.,.,.,.,.,.,");
        }



    }
}