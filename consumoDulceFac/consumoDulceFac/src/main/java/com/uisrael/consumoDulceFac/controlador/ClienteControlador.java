package com.uisrael.consumoDulceFac.controlador;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.uisrael.consumoDulceFac.modelo.dto.request.ClienteRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.ClienteResponseDTO;
import com.uisrael.consumoDulceFac.service.IClienteServicio;

@Controller
@RequestMapping("/cliente")
public class ClienteControlador {

    private final IClienteServicio servicio;

    public ClienteControlador(IClienteServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String listar(Model model) {
        List<ClienteResponseDTO> lista = servicio.listar();
        model.addAttribute("listaClientes", lista);
        return "/clientes/listar";
    }

    @GetMapping("/nueva")
    public String nueva() {
        return "/clientes/nueva";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String nombres,
            @RequestParam String apellidos,
            @RequestParam String identificacion,
            @RequestParam String telefono,
            @RequestParam String correo,
            @RequestParam String direccion,
            @RequestParam String categoria,
            @RequestParam double latitud,
            @RequestParam double longitud
    ) {
        ClienteRequestDTO dto = new ClienteRequestDTO();
        dto.setNombres(nombres);
        dto.setApellidos(apellidos);
        dto.setIdentificacion(identificacion);
        dto.setTelefono(telefono);
        dto.setCorreo(correo);
        dto.setDireccion(direccion);
        dto.setCategoria(categoria);
        dto.setLatitud(latitud);
        dto.setLongitud(longitud);

        servicio.crear(dto);
        return "redirect:/cliente";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/cliente";
    }
}
