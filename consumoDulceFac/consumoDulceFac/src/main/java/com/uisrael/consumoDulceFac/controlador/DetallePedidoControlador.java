package com.uisrael.consumoDulceFac.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.DetallePedidoRequestDTO;
import com.uisrael.consumoDulceFac.service.IDetallePedidoServicio;
import com.uisrael.consumoDulceFac.service.IProductoServicio;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/detalle-pedido")
public class DetallePedidoControlador {

    private final IDetallePedidoServicio servicio;
    private final IProductoServicio productoServicio;

    public DetallePedidoControlador(IDetallePedidoServicio servicio, IProductoServicio productoServicio) {
        this.servicio = servicio;
        this.productoServicio = productoServicio;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaDetalles", servicio.listar());
        return "detallepedido/listar";
    }

    // ✅ pedidoId viene por query param: /detalle-pedido/nuevo?pedidoId=5
    @GetMapping("/nuevo")
    public String nuevo(@RequestParam(name = "pedidoId", required = false) Integer pedidoId, Model model) {
        DetallePedidoRequestDTO dto = new DetallePedidoRequestDTO();

        if (pedidoId != null) {
            dto.setIdPedido(pedidoId); // se envía oculto en el form
        }

        model.addAttribute("detalle", dto);
        model.addAttribute("productos", productoServicio.listar()); // para el <select>
        return "detallepedido/nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("detalle") DetallePedidoRequestDTO dto,
                          BindingResult result,
                          Model model) {

        if (result.hasErrors()) {
            // si hay errores, hay que volver a mandar productos para que no se rompa el select
            model.addAttribute("productos", productoServicio.listar());
            return "detallepedido/nuevo";
        }

        servicio.crear(dto);
        return "redirect:/detalle-pedido";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/detalle-pedido";
    }
}
