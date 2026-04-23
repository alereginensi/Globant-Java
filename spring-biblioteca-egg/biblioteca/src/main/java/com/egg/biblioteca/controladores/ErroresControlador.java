package com.egg.biblioteca.controladores;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class ErroresControlador {


    @RequestMapping("/error")
    public String manejarError(Model model) {
        // Verificamos que el código de estado esté presente
        Object statusCode = model.asMap().get("javax.servlet.error.status_code");
        if (statusCode == null) {
            statusCode = "Error desconocido";
        }
        
        // Dependiendo del código de error, asignamos un mensaje
        String errorMessage = "Ocurrió un error.";
        if ("404".equals(statusCode.toString())) {
            errorMessage = "Recurso no encontrado.";
        } else if ("500".equals(statusCode.toString())) {
            errorMessage = "Error interno del servidor.";
        }
        
        // Agregamos el código y el mensaje al modelo
        model.addAttribute("statusCode", statusCode);
        model.addAttribute("errorMessage", errorMessage);
        
        // Aseguramos que la vista error.html se renderice
        return "error";
    }
}

