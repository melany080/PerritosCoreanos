package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Perros Coreanos 🌭");
        System.out.println("1. Perro lobo: Salchicharanchera doble y papas picantes--> 20000");
        System.out.println("2. Perro hermafrodita: triple tosineta y salchicha XL--> 30000");
        System.out.println("3. Perro marinero: Salchicha de langosta--> 40000");
        System.out.println("4. Perro montañero: platanitos y mayonesa deaguardiente--> 25000");
        System.out.println("5. Perro caleño: Salchicha con salsa de chontaduro--> 20000");
        System.out.println("6. Perro barranquilllero: butifara y suero costeño--> 18000");
        System.out.println("7. Perro Venezolano: salchicha empanizada en harinapan y diablito --> 10000");
        System.out.println("8. Perro infiel: carne mixta con salsa picante--> 5000");
        System.out.println("9. Perro vegetariano: chalchina de carve con salsa soya--> 30000");
        System.out.println("10.Perro Africano: longanisa chocoana--> 15000");
        System.out.println("11. Terminar orden");

        Scanner leerOrden= new Scanner(System.in);

        Integer opcion=0;

        while(opcion!=11){
            System.out.println("Vienvenido a perritos Coreanos 👲👹");
            System.out.println("Registro de pedido");
            System.out.println("Que perro deseas ordenar");
            opcion=leerOrden.nextInt();
            System.out.println("Cuantos perros desea");
            Integer cantidadDePerros=leerOrden.nextInt();

            // Evaluando el pedido
            System.out.println("Su perro elegido fue........"+opcion);
            System.out.println("La cantidad de perros fue......."+cantidadDePerros);
        }
    }
}