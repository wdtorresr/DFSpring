package com.uisrael.dulceFac.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IClienteUseCase;
import com.uisrael.dulceFac.dominio.entidades.Cliente;
import com.uisrael.dulceFac.presentacion.dto.request.ClienteRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.ClienteResponseDTO;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final IClienteUseCase useCase;

    public ClienteController(IClienteUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ClienteResponseDTO crear(@RequestBody ClienteRequestDTO dto) {
        Cliente c = new Cliente();
        c.setNombres(dto.nombres);
        c.setApellidos(dto.apellidos);
        c.setIdentificacion(dto.identificacion);
        c.setTelefono(dto.telefono);
        c.setCorreo(dto.correo);
        c.setDireccion(dto.direccion);
        c.setCategoria(dto.categoria);
        c.setLatitud(dto.latitud);
        c.setLongitud(dto.longitud);

        return toResponse(useCase.crear(c));
    }

    @GetMapping
    public List<ClienteResponseDTO> listar() {
        return useCase.listar().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ClienteResponseDTO obtener(@PathVariable int id) {
        return toResponse(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        useCase.eliminar(id);
    }

    private ClienteResponseDTO toResponse(Cliente c) {
        ClienteResponseDTO r = new ClienteResponseDTO();
        r.idCliente = c.getIdCliente();
        r.nombres = c.getNombres();
        r.apellidos = c.getApellidos();
        r.identificacion = c.getIdentificacion();
        r.telefono = c.getTelefono();
        r.correo = c.getCorreo();
        r.direccion = c.getDireccion();
        r.categoria = c.getCategoria();
        r.latitud = c.getLatitud();
        r.longitud = c.getLongitud();
        return r;
    }
}
