package com.uisrael.consumoDulceFac.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.EntregaRequestDTO;
import com.uisrael.consumoDulceFac.service.IEntregaServicio;
import com.uisrael.consumoDulceFac.service.IPedidoServicio;
import com.uisrael.consumoDulceFac.service.IRutaServicio;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/entrega")
public class EntregaControlador {

    private final IEntregaServicio servicio;
    private final IRutaServicio rutaServicio;
    private final IPedidoServicio pedidoServicio;

    public EntregaControlador(IEntregaServicio servicio,
                              IRutaServicio rutaServicio,
                              IPedidoServicio pedidoServicio) {
        this.servicio = servicio;
        this.rutaServicio = rutaServicio;
        this.pedidoServicio = pedidoServicio;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaEntregas", servicio.listar());
        return "entregas/listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(@RequestParam(name="rutaId", required=false) Integer rutaId,
                        @RequestParam(name="pedidoId", required=false) Integer pedidoId,
                        Model model) {

        EntregaRequestDTO dto = new EntregaRequestDTO();
        if (rutaId != null) dto.setIdRuta(rutaId);
        if (pedidoId != null) dto.setIdPedido(pedidoId);

        model.addAttribute("entrega", dto);
        model.addAttribute("rutas", rutaServicio.listar());
        model.addAttribute("pedidos", pedidoServicio.listar());
        return "entregas/nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("entrega") EntregaRequestDTO dto,
                          BindingResult result,
                          Model model) {

        if (result.hasErrors()) {
            model.addAttribute("rutas", rutaServicio.listar());
            model.addAttribute("pedidos", pedidoServicio.listar());
            return "entregas/nuevo";
        }

        servicio.crear(dto);
        return "redirect:/entrega";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/entrega";
    }
}
