
package estudiantes;
import java.io.*;
import java.util.*;

public class RegistroEstudiantes {
    private ArrayList<baseEstudiante> estudiantes;
    private final String archivo = "estudiantes.txt";

    public RegistroEstudiantes() {
        estudiantes = new ArrayList<>();
    }

    // Sobrecarga 1: recibe objeto Estudiante
    public void agregarEstudiante(baseEstudiante e) {
        estudiantes.add(e);
        System.out.println("Estudiante agregado: " + e);
    }

    // Sobrecarga 2: recibe datos generales
    public void agregarEstudiante(String id, String nombre, String carrera) {
        EstudianteGeneral eg = new EstudianteGeneral(id, nombre, carrera);
        agregarEstudiante(eg);
    }

    // Sobrecarga 3: recibe datos con beca
    public void agregarEstudiante(String id, String nombre, String carrera, double porcentajeBeca) {
        try {
            EstudianteBecado eb = new EstudianteBecado(id, nombre, carrera, porcentajeBeca);
            agregarEstudiante(eb);
        } catch(Exception ex) {
            System.out.println("Error al agregar estudiante becado: " + ex.getMessage());
        }
    }

    // Guardar en archivo
    public void guardarArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (baseEstudiante e : estudiantes) {
                bw.write(e.toString());
                bw.newLine();
            }
            System.out.println("Datos guardados en " + archivo);
        } catch (IOException ex) {
            System.out.println("Error al guardar archivo: " + ex.getMessage());
        }
    }
    String Id1;

    // Leer desde archivo
    public void cargarArchivo() {
        estudiantes.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 3) {
                    agregarEstudiante(partes[0], partes[1], partes[2]);
                } else if (partes.length == 4) {
                    agregarEstudiante(partes[0], partes[1], partes[2], Double.parseDouble(partes[3]));
                }
            }
            System.out.println("Datos cargados desde " + archivo);
        } catch (IOException ex) {
            System.out.println("Error al leer archivo: " + ex.getMessage());
        }
    }

    public void mostrarEstudiantes() {
        System.out.println("Lista de estudiantes:");
        for (baseEstudiante e : estudiantes) {
            System.out.println(e);
        }
    }
    
}
