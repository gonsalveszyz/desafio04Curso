package Exercicio0203;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Titulo> listaDeTitulos = new ArrayList<>();
        listaDeTitulos.add(new Titulo("D"));
        listaDeTitulos.add(new Titulo("A"));
        listaDeTitulos.add(new Titulo("B"));

        Collections.sort(listaDeTitulos);
        for (Titulo titulo : listaDeTitulos) {
            System.out.println(titulo.nome);
        }
    }
}
