package Tarea2;

import java.util.ArrayList;

public class TiendaDebug {

    public static void main(String[] args) {

        ArrayList<Double> precios = new ArrayList<>();

        precios.add(40.0);
        precios.add(60.0);
        precios.add(100.0);

        double total = calcularTotal(precios);
        total = aplicarDescuento(total, true);

        double media = calcularMedia(precios);

        System.out.println("TOTAL FINAL: " + total);
        System.out.println("PRECIO MEDIO: " + media);
    }

    public static double calcularTotal(ArrayList<Double> precios) {
        double total = 0;

        //quito <= y pongo <
        for (int i = 0; i < precios.size(); i++) {
            total += precios.get(i);
        }

        return total;
    }

    public static double aplicarDescuento(double total, boolean vip) {

    	
    	// añado los == en vez de solo poner un =
        if (vip==true) {
            total = total - total * 15 / 100;
        }

        if (total > 150) {
            total = total - 20;
        }

        return total;
    }

    public static double calcularMedia(ArrayList<Double> precios) {

        double suma = 0;

        for (Double p : precios) {
            suma += p;
        }

        return suma / precios.size();// quito el -1 ya que etsoy dividiendo entre 2, saldria la media incorrecta
    }
}


		
		