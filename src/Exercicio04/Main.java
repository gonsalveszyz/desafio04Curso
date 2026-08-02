package Exercicio04;

import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        List<String> listaDeArray = new ArrayList<>();
        listaDeArray.add("Elemento 1");
        listaDeArray.add("Elemento 2");

        List<String> listaDeLinkedList = new LinkedList<>();
        listaDeLinkedList.add("Elemento A");
        listaDeLinkedList.add("Elemento B");

        System.out.println("ArrayList: " + listaDeArray);
        System.out.println("LinkedList: " + listaDeLinkedList);
    }
}
