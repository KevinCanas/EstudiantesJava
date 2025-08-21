
package estudiantes;


public class baseEstudiante {
    protected String id;
    protected String Nombre;
    protected String Carrera;
    
    public baseEstudiante(String id,String Nombre, String Carrera){
        this.id=id;
        this.Nombre=Nombre;
        this.Carrera=Carrera;
    
    }
    
    @Override
    public String toString(){
    
    return id+" , "+Nombre+" , "+Carrera;
    }
   
}
