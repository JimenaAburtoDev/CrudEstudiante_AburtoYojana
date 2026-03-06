package vallegrande.edu.pe.crudestudiante.model;

public class Estudiante {

    private String nombre;
    private int edad;
    private String carrera;
    private String correo;
    private String telefono;
    private String direccion;

    public Estudiante(String nombre, int edad, String carrera, String correo, String telefono, String direccion) {

        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getNombre(){
        return nombre;
    }

    public int getEdad(){
        return edad;
    }

    public String getCarrera(){
        return carrera;
    }

    public String getCorreo(){
        return correo;
    }

    public String getTelefono(){
        return telefono;
    }

    public String getDireccion(){
        return direccion;
    }
}