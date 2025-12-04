package it.raffele.Main;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
      			
		    List<Integer> listaInteri = new ArrayList<>(List.of(10, 20, 30, 40));
	        System.out.println("Somma lista di interi: " + somma(listaInteri));

	        List<Double> listaDouble = new ArrayList<>(List.of(1.5, 2.3, 3.7, 5.2));
	        System.out.println("Somma lista Double: " + somma(listaDouble));

	        List<Float> listaFloat = new ArrayList<>(List.of(1.1f, 2.2f, 3.3f));
	        System.out.println("Somma lista Float: " + somma(listaFloat));
       
	        System.out.println("");
	      
	        listaInteri.add(50);
	        System.out.println("Nuova somma lista di interi: " + somma(listaInteri));
    }

 
	public static double somma(List<? extends Number> lista) {
        double totale = 0;
        for (Number numero : lista) {
            totale += numero.doubleValue(); //converto il numero in un valore double
        }
        return totale;
    }

}


