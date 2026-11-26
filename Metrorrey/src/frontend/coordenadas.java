package frontend;

public class coordenadas {

    //limites de coordenadas para el mapa
    private static final double MIN_LAT = 25.667760; // gral. I. zaragoza (sur)
    private static final double MAX_LAT = 25.768600; // sendero (norte)
    private static final double MIN_LON = -100.368365; // talleres (oeste)
    private static final double MAX_LON = -100.245372; // exposicion (este)

    //calculo de la escala
    private static final double COS_LAT = Math.cos(Math.toRadians((MIN_LAT + MAX_LAT) / 2.0));
    private static final double ESCALA = Math.min(800.0/(MAX_LON - MIN_LON)*COS_LAT, 600.0/(MAX_LAT - MIN_LAT));

    private double latitud; //norte o sur
    private double longitud; //este u oeste
    private double escalaLatitud; //latitud corregida, eje y
    private double escalaLongitud; //longitud corregida, eje x

    public coordenadas(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.escalaLatitud = (longitud - MIN_LON)*COS_LAT*ESCALA; //eje x: izquierda (oeste) a derecha(este)
        this.escalaLongitud = (MAX_LAT - latitud)*ESCALA;//eje y: invertido para swing, arriba (norte) a abajo (sur)
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public double getEscalaLatitud() {
        return escalaLatitud; //pasar a estacion.x
    }

    public double getEscalaLongitud() {
        return escalaLongitud; //pasar a estacion.y
    }
}
