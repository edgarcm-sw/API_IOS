
package org.lasalle.controller;

import java.util.ArrayList;
import java.util.List;
import org.lasalle.model.Persona;

/**
 *
 * @author edgar
 */
public class ControllerPersona {
    
    public List<Persona> getAllPeople() {
        List<Persona> lista = new ArrayList<>();
        Persona persona1 = new Persona(1, "Edgar", "Masculino", 20);
        Persona persona2 = new Persona(2, "Sandra", "Mujer", 25);
        lista.add(persona1);
        lista.add(persona2);
        return lista;
    }
}

// acuarema.com/calcular-litros-acuario/
