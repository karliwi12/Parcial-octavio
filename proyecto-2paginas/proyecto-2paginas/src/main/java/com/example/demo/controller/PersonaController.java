package com.example.demo.controller;


import com.example.demo.model.Persona;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

// Ana: @CrossOrigin permite que el navegador llame a la API sin errores
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class PersonaController {

   
    private List<Persona> obtenerListaCompleta() {

        List<Persona> lista = new ArrayList<>();

        // new Persona(id, nombre, correo)
        lista.add(new Persona(1,  "Ana García",        "ana.garcia@gmail.com"));
        lista.add(new Persona(2,  "Karla Martínez",    "karla.martinez@hotmail.com"));
        lista.add(new Persona(3,  "Luis Rodríguez",    "luis.rodriguez@outlook.com"));
        lista.add(new Persona(4,  "María López",       "maria.lopez@yahoo.com"));
        lista.add(new Persona(5,  "Carlos Herrera",    "carlos.herrera@gmail.com"));
        lista.add(new Persona(6,  "Sofía Torres",      "sofia.torres@hotmail.com"));
        lista.add(new Persona(7,  "Jorge Ramírez",     "jorge.ramirez@gmail.com"));
        lista.add(new Persona(8,  "Valentina Cruz",    "valentina.cruz@outlook.com"));
        lista.add(new Persona(9,  "Andrés Morales",    "andres.morales@gmail.com"));
        lista.add(new Persona(10, "Daniela Flores",    "daniela.flores@yahoo.com"));
        lista.add(new Persona(11, "Miguel Vargas",     "miguel.vargas@hotmail.com"));
        lista.add(new Persona(12, "Camila Jiménez",    "camila.jimenez@gmail.com"));
        lista.add(new Persona(13, "Ricardo Castillo",  "ricardo.castillo@outlook.com"));
        lista.add(new Persona(14, "Isabella Ramos",    "isabella.ramos@gmail.com"));
        lista.add(new Persona(15, "Felipe Mendoza",    "felipe.mendoza@hotmail.com"));
        lista.add(new Persona(16, "Natalia Ortega",    "natalia.ortega@yahoo.com"));
        lista.add(new Persona(17, "Diego Navarro",     "diego.navarro@gmail.com"));
        lista.add(new Persona(18, "Gabriela Rojas",    "gabriela.rojas@outlook.com"));
        lista.add(new Persona(19, "Sebastián Peña",    "sebastian.pena@gmail.com"));
        lista.add(new Persona(20, "Laura Sánchez",     "laura.sanchez@hotmail.com"));
        lista.add(new Persona(21, "Pablo Guerrero",    "pablo.guerrero@gmail.com"));
        lista.add(new Persona(22, "Andrea Núñez",      "andrea.nunez@yahoo.com"));
        lista.add(new Persona(23, "Tomás Aguilar",     "tomas.aguilar@outlook.com"));
        lista.add(new Persona(24, "Verónica Medina",   "veronica.medina@gmail.com"));
        lista.add(new Persona(25, "Alejandro Ruiz",    "alejandro.ruiz@hotmail.com"));
        lista.add(new Persona(26, "Paola Vega",        "paola.vega@gmail.com"));
        lista.add(new Persona(27, "Cristian Mora",     "cristian.mora@outlook.com"));
        lista.add(new Persona(28, "Juliana Reyes",     "juliana.reyes@yahoo.com"));
        lista.add(new Persona(29, "Esteban Silva",     "esteban.silva@gmail.com"));
        lista.add(new Persona(30, "Mariana Delgado",   "mariana.delgado@hotmail.com"));
        lista.add(new Persona(31, "Nicolás Ibáñez",    "nicolas.ibanez@gmail.com"));
        lista.add(new Persona(32, "Sara Fuentes",      "sara.fuentes@outlook.com"));
        lista.add(new Persona(33, "Mateo Ríos",        "mateo.rios@gmail.com"));
        lista.add(new Persona(34, "Luciana Paredes",   "luciana.paredes@yahoo.com"));
        lista.add(new Persona(35, "Joaquín Cabrera",   "joaquin.cabrera@hotmail.com"));

        return lista;
    }

    
    @GetMapping("/personas")
    public List<Persona> getAllPersonas() {
        return obtenerListaCompleta();
    }

    @GetMapping("/personas/{id}")
    public Persona getPersonaPorId(@PathVariable int id) {

        for (Persona persona : obtenerListaCompleta()) {
            if (persona.getId() == id) {
                return persona;
            }
        }

        // si no se encontró el id, devuelve null
        return null;
    }

   
    @GetMapping("/personas/buscar/{texto}")
    public List<Persona> buscarPersonas(@PathVariable String texto) {

        List<Persona> resultados = new ArrayList<>();
        String textoBuscado = texto.toLowerCase();

        for (Persona persona : obtenerListaCompleta()) {

            boolean enNombre  = persona.getNombre().toLowerCase().contains(textoBuscado);
            boolean enCorreo  = persona.getCorreo().toLowerCase().contains(textoBuscado);

            if (enNombre || enCorreo) {
                resultados.add(persona);
            }
        }

        return resultados;
    }
}
