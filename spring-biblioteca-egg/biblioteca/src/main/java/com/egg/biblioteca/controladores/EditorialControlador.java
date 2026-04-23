package com.egg.biblioteca.controladores;

import com.egg.biblioteca.entidades.Editorial;
import com.egg.biblioteca.excepciones.MiException;
import com.egg.biblioteca.servicios.EditorialServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@Controller
@RequestMapping("/editorial")
public class EditorialControlador {
  @Autowired
  EditorialServicio editorialServicio;

  @GetMapping("/registrar")
  public String registrar(){
    return "editorial_form.html";
  }

  @PostMapping("registro")
  public String registro(@RequestParam String nombre, ModelMap modelo){
    try {
      editorialServicio.crearEditorial(nombre);
      modelo.put("exito", "La editorial fue cargada correctamente.");
    } catch (MiException e) {
      modelo.put("error", e.getMessage());
      Logger.getLogger(AutorControlador.class.getName()).log(Level.SEVERE, null, e);
      return "editorial_form.html";
    }
    return "index.html";
  }

      @PostMapping("crear")
    public ResponseEntity<Object> crearEditorial(String nombre) {
        try {
            editorialServicio.crearEditorial(nombre);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

  @GetMapping("/lista")
  public String listar(ModelMap modelo){
    List<Editorial> editoriales = editorialServicio.listarEditoriales();
    modelo.addAttribute("editoriales", editoriales);
    return "editorial_list.html";
  }
   @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable UUID id, ModelMap modelo) {
        modelo.put("editorial", editorialServicio.buscarPorID(id));
        return "editorial_modificar.html";
    }


    @PostMapping("/modificar/{id}")
    public String modificar(@PathVariable UUID id, String nombre, ModelMap modelo) {
        try {
            editorialServicio.modificarEditorial(nombre, id);

            return "redirect:../lista";
        } catch (MiException ex) {
            modelo.put("error", ex.getMessage());
            return "autor_modificar.html";
        }
    }
}
