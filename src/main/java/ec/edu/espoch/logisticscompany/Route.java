package ec.edu.espoch.logisticscompany;

public class Route {

    public String date;
    public double distanceTraveled;
    public int numberPackages;
    public String estimatedTime;

    public Route(String date, double distanceTraveled, int numberPackages, String estimatedTime) {
        this.date = date;
        this.distanceTraveled = distanceTraveled;
        this.numberPackages = numberPackages;
        this.estimatedTime = estimatedTime;
    }

    public void startRoute() {

        System.out.println("Ruta iniciada el " + date);
    }

    public void endRoute() {

        System.out.println("Ruta finalizada. Distancia: " + distanceTraveled + " km");
    }

    public String getRoute() {

        return "Ruta del " + date + " - " + distanceTraveled + " km";
    }

    public int amountPackages() {

        return numberPackages;
    }

    public void MostrarIp() {

        System.out.println("Fecha: " + date);
        System.out.println("Distancia: " + distanceTraveled + " km");
        System.out.println("Numero de paquetes: " + numberPackages);
        System.out.println("Tiempo estimado: " + estimatedTime);

    }
}
