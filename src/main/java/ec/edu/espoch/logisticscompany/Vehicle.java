package ec.edu.espoch.logisticscompany;

public class Vehicle {

    public String internalCode;
    public String licensePlate;
    public double batteryLevel;
    public double loadCapacity;
    public boolean operatingCondition;

    public Vehicle(String internalCode, String licensePlate, double loadCapacity, double batteryLevel) {
        this.internalCode = internalCode;
        this.licensePlate = licensePlate;
        this.loadCapacity = loadCapacity;
        this.batteryLevel = batteryLevel;
        this.operatingCondition = batteryLevel >= 70;
    }

    public void startVehicle() {
        System.out.println("Vehiculo " + licensePlate + " encendido.");
    }

    public void stopVehicle() {
        System.out.println("Vehiculo " + licensePlate + " apagado.");
    }

    public String assignDriver() {
        return "Conductor asignado al vehiculo: " + licensePlate;
    }

    public int levelBattery() {
        return (int) batteryLevel;
    }

    public String checkStateVehicle() {
        return "Operativo" + operatingCondition + "Fuera de servicio";
    }

    public void Imprimir() {

        System.out.println("Codigo interno : " + internalCode);
        System.out.println("Placa          : " + licensePlate);
        System.out.println("Capacidad      : " + loadCapacity + " kg");
        System.out.println("Bateria        : " + batteryLevel + "%");
        System.out.println("Estado         : " + checkStateVehicle());
    }
}
