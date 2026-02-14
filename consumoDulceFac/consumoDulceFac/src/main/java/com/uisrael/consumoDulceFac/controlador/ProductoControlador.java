package com.uisrael.consumoDulceFac.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoDulceFac.service.IProductoServicio;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/producto")
public class ProductoControlador {

    private final IProductoServicio servicio;

    public ProductoControlador(IProductoServicio servicio) {
        this.servicio = servicio;
    }

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaProductos", servicio.listar());
        return "productos/listar";
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        // 
        model.addAttribute("producto", new ProductoRequestDTO());
        return "productos/nuevo";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("producto") ProductoRequestDTO dto,
                          BindingResult result,
                          Model model) {

        if (result.hasErrors()) {
            
            return "productos/nuevo";
        }

        servicio.crear(dto);
        return "redirect:/producto";
    }

   
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/producto";
    }
}
