package com.uisrael.dulceFac.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IRutaUseCase;
import com.uisrael.dulceFac.dominio.entidades.Ruta;
import com.uisrael.dulceFac.presentacion.dto.request.RutaRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.RutaResponseDTO;

@RestController
@RequestMapping("/api/rutas")
public class RutaController {

    private final IRutaUseCase useCase;

    public RutaController(IRutaUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public RutaResponseDTO crear(@RequestBody RutaRequestDTO dto) {
        Ruta r = new Ruta();
        r.setNombreZona(dto.nombreZona);
        r.setDescripcion(dto.descripcion);
        r.setVehiculo(dto.vehiculo);
        r.setConductor(dto.conductor);
        r.setEstado(dto.estado);

        return toResponse(useCase.crear(r));
    }

    @GetMapping
    public List<RutaResponseDTO> listar() {
        return useCase.listar().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public RutaResponseDTO obtener(@PathVariable int id) {
        return toResponse(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        useCase.eliminar(id);
    }

    private RutaResponseDTO toResponse(Ruta ruta) {
        RutaResponseDTO r = new RutaResponseDTO();
        r.idRuta = ruta.getIdRuta();
        r.nombreZona = ruta.getNombreZona();
        r.descripcion = ruta.getDescripcion();
        r.vehiculo = ruta.getVehiculo();
        r.conductor = ruta.getConductor();
        r.estado = ruta.getEstado();
        return r;
    }
}
