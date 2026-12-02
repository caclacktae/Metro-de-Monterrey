package backend;

public class Estacion {
    public String nombre; // nombre de la estación
    public int [] lineas;
    private Par<Double,Double> coords;
    private Par<Double,Double> coordsReales;


    
    public Estacion(String nombre, int[] lineas, double x, double y) {
        this.nombre = nombre;
        this.lineas = lineas;
        this.coordsReales = new Par<>(x,y);
        coordenadas c = new coordenadas(x,y);
        this.coords = new Par<>(c.getEscalaLatitud(),c.getEscalaLongitud());
    }
    

    public String nombre()  { return this.nombre; }
    
    @Override 
    public String toString() { return this.nombre;}

    public Par<Double,Double> getCoordenadas(){ return this.coords; }
    
    public Par<Double,Double> getCoordenadasReales(){ return this.coordsReales; }

    public int [] getLineas() {return lineas; }

}
