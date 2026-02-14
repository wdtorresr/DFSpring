package com.uisrael.consumoDulceFac.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.PedidoRequestDTO;
import com.uisrael.consumoDulceFac.service.IPedidoServicio;
import com.uisrael.consumoDulceFac.service.impl.ClienteServicioImpl;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/pedido")
public class PedidoControlador {

    private final ClienteServicioImpl clienteServicioImpl;

    private final IPedidoServicio servicio;

    public PedidoControlador(IPedidoServicio servicio, ClienteServicioImpl clienteServicioImpl) {
        this.servicio = servicio;
        this.clienteServicioImpl = clienteServicioImpl;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaPedidos", servicio.listar());
        return "pedidos/listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("pedido", new PedidoRequestDTO());
        model.addAttribute("clientes", clienteServicioImpl.listar());
        return "pedidos/nuevo";
    }


    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("pedido") PedidoRequestDTO dto,
                          BindingResult result) {

        if (result.hasErrors()) {
            return "pedidos/nuevo";
        }

        servicio.crear(dto);
        return "redirect:/pedido";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/pedido";
    }
}
