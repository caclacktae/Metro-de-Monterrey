package backend;

public class Par <X,Y> {
    private X izq;
    private Y dch;
    
  

    public Par (X izq, Y dch){
        this.izq = izq;
        this.dch = dch;
    }

    public Par (Par<X,Y> par){
        this.izq = par.izq();
        this.dch = par.dch();
    }

    public X izq (){
        return this.izq; 
    }

    public Y dch (){
        return this.dch;
    }
    
    public void setIzq(X izq){
        this.izq = izq;
    }

    public void setDch(Y dch){
        this.dch = dch;
    }

}