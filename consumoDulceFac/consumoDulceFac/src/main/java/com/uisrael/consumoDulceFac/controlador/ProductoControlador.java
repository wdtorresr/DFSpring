package com.uisrael.consumoDulceFac.controlador;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.ProductoResponseDTO;
import com.uisrael.consumoDulceFac.service.IProductoServicio;

@Controller
@RequestMapping("/producto")
public class ProductoControlador {

    private final IProductoServicio servicio;

    public ProductoControlador(IProductoServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String listar(Model model) {
        List<ProductoResponseDTO> lista = servicio.listar();
        model.addAttribute("listaProductos", lista);
        return "/productos/listar";
    }

    @GetMapping("/nueva")
    public String nueva() {
        return "/productos/nueva";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String nombre,
            @RequestParam String categoria,
            @RequestParam double precioMayorista,
            @RequestParam double precioMinorista,
            @RequestParam int stock,
            @RequestParam int stockMinimo,
            @RequestParam(required = false) String activo
    ) {
        ProductoRequestDTO dto = new ProductoRequestDTO();
        dto.setNombre(nombre);
        dto.setCategoria(categoria);
        dto.setPrecioMayorista(precioMayorista);
        dto.setPrecioMinorista(precioMinorista);
        dto.setStock(stock);
        dto.setStockMinimo(stockMinimo);
        dto.setActivo(activo != null);

        servicio.crear(dto);
        return "redirect:/producto";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/producto";
    }
}
