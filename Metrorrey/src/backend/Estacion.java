package backend;

public class Estacion {
    public String nombre; // nombre de la estación
    private int [] lineas;
    private Par<Double,Double> coords;


    
    public Estacion(String nombre, int[] lineas, double x, double y) {
        this.nombre = nombre;
        this.lineas = lineas;
        this.coords = new Par<>(x,y);
    }
    

    public String nombre()  { return this.nombre; }
    
    public String getNombreE() { return this.nombre; }
   
    public Par<Double,Double> getCoordenadas(){ return this.coords; }

    public int [] getLineas() {return lineas; }

}
