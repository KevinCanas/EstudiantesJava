package estudiantes;

public class EstudianteBecado extends baseEstudiante {

    private double porcentajeBeca;

    public EstudianteBecado(String id, String Nombre, String Carrera, double porcentajeBeca) throws Exception {
        super(id, Nombre, Carrera);

        if (porcentajeBeca <= 0 || porcentajeBeca > 100) {
            throw new Exception("Porcentaje de beca invalido (0-100)");

        }
        this.porcentajeBeca = porcentajeBeca;

    }
    
    @Override
    public String toString(){
    
    return super.toString()+" , "+porcentajeBeca;
    }

}
