package com.uisrael.consumoDulceFac.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.RutaRequestDTO;
import com.uisrael.consumoDulceFac.service.IRutaServicio;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/ruta")
public class RutaControlador {

    private final IRutaServicio servicio;

    public RutaControlador(IRutaServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaRutas", servicio.listar());
        return "rutas/listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("ruta", new RutaRequestDTO());
        return "rutas/nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("ruta") RutaRequestDTO dto,
                          BindingResult result,
                          Model model) {

        if (result.hasErrors()) {
            return "rutas/nuevo";
        }

        servicio.crear(dto);
        return "redirect:/ruta";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/ruta";
    }
}
