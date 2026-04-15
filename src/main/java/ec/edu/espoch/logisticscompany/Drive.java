package ec.edu.espoch.logisticscompany;

public class Drive {

    public String firstName;
    public String lastName;
    public String idNumber;
    public String licenseNumber;
    public int yearsExperience;

    public Drive(String firstName, String lastName, String idNumber, String licenseNumber, int yearsExperience) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNumber = idNumber;
        this.licenseNumber = licenseNumber;
        this.yearsExperience = yearsExperience;
    }

    public String assignVehicle() {
        return "Vehiculo asignado al conductor: " + firstName + " " + lastName;
    }

    public void startRoute() {
        System.out.println("Ruta iniciada por: " + firstName + " " + lastName);
    }

    public void endRoute() {
        System.out.println("Ruta finalizada por: " + firstName + " " + lastName);
    }

    public String getDriverInfo() {
        return "Conductor: " + firstName + " " + lastName;
    }

    public void Mostrar() {
        System.out.println("Nombre       : " + firstName);
        System.out.println("Apellido     : " + lastName);
        System.out.println("Cedula       : " + idNumber);
        System.out.println("Licencia     : " + licenseNumber);
        System.out.println("Experiencia  : " + yearsExperience + " años");
    }

}
