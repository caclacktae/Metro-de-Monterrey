package frontend;

public class coordenadas {
    private double latitud; //norte o sur
    private double longitud; //este u oeste
    private double escalaLatitud; //latitud corregida, eje y
    private double escalaLongitud; //longitud corregida, eje x

    public coordenadas(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.escalaLatitud = latitud;
        this.escalaLongitud = longitud;
    }
}
