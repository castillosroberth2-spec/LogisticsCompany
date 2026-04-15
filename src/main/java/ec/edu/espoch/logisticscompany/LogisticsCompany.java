/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.logisticscompany;

import java.util.Scanner;

public class LogisticsCompany {

    public static void main(String[] args) {
        Scanner Ingresar = new Scanner(System.in);

        
        Drive con1 = new Drive("Roberth", "Manchay", "0034578", "77747273", 15);
        con1.Mostrar();

        
        Route ru1 = new Route("12/03/2026", 34.0, 23, "9.40 h");
        ru1.MostrarIp();

       
        Vehicle ve1 = new Vehicle("123256", "ABC-001", 100, 85);
        ve1.Imprimir();
        
        System.out.println("Ingrese nombre:");
        String name = Ingresar.nextLine();
        System.out.println("Ingrese apellido:");
        String lastname = Ingresar.nextLine();
        System.out.println("Ingrese cedula:");
        String idnumber = Ingresar.nextLine();
        System.out.println("Ingrese licencia:");
        String license = Ingresar.nextLine();
        System.out.println("Ingrese años de experiencia:");
        int yearsexperience = Ingresar.nextInt();
        Ingresar.nextLine();

        Drive con2 = new Drive(name, lastname, idnumber, license, yearsexperience);
        con2.Mostrar();

        System.out.println("Ingrese codigo interno:");
        String code = Ingresar.nextLine();
        System.out.println("Ingrese placa:");
        String plate = Ingresar.nextLine();
        System.out.println("Ingrese capacidad maxima (kg):");
        double capacity = Ingresar.nextDouble();
        System.out.println("Ingrese nivel de bateria (%):");
        double battery = Ingresar.nextDouble();
        Ingresar.nextLine();

        if (battery < 70) {
            System.out.println("El vehiculo no se puede usar, la bateria esta baja.");
        } else {
            Vehicle ve2 = new Vehicle(code, plate, capacity, battery);
            ve2.Imprimir();
        }

        System.out.println("Ingrese fecha (dd/mm/aaaa):");
        String date = Ingresar.nextLine();
        System.out.println("Ingrese distancia recorrida (km):");
        double distance = Ingresar.nextDouble();
        System.out.println("Ingrese numero de paquetes:");
        int numberpack = Ingresar.nextInt();
        Ingresar.nextLine();
        System.out.println("Ingrese tiempo estimado:");
        String time = Ingresar.nextLine();

        Route ru2 = new Route(date, distance, numberpack, time);
        ru2.MostrarIp();

        Ingresar.close();
    }
}
