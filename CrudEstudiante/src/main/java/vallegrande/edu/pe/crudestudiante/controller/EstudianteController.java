package vallegrande.edu.pe.crudestudiante.controller;

import vallegrande.edu.pe.crudestudiante.model.Estudiante;

import java.util.ArrayList;

public class EstudianteController {

    private ArrayList<Estudiante> list = new ArrayList<>();

    public void agregarEstudiante(String nombre, int edad, String carrera,
                                  String correo, String telefono, String direccion){

        Estudiante e = new Estudiante(nombre, edad, carrera, correo, telefono, direccion);
        list.add(e);
    }

    public ArrayList<Estudiante> listar(){
        return list;
    }
}