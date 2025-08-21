
package estudiantes;


public class Estudiantes {

   
    public static void main(String[] args) {
        
          RegistroEstudiantes registro = new RegistroEstudiantes();

        // Agregar estudiantes
        registro.agregarEstudiante("001", "Juan Perez", "Ingenieria");
        registro.agregarEstudiante("002", "Ana Lopez", "Medicina", 50);
        registro.agregarEstudiante("003", "Luis Gomez", "Derecho", 120); // Error: beca inválida

        // Mostrar estudiantes
        registro.mostrarEstudiantes();

        // Guardar y cargar archivo
        registro.guardarArchivo();
        registro.cargarArchivo();

        // Mostrar después de cargar
        registro.mostrarEstudiantes();
       
    }
    
}
