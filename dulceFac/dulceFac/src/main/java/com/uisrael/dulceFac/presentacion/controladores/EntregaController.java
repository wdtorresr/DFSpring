package com.uisrael.dulceFac.presentacion.controladores;

import java.util.Date;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IEntregaUseCase;
import com.uisrael.dulceFac.dominio.entidades.Entrega;
import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.dominio.entidades.Ruta;
import com.uisrael.dulceFac.presentacion.dto.request.EntregaRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.EntregaResponseDTO;

@RestController
@RequestMapping("/api/entregas")
public class EntregaController {

    private final IEntregaUseCase useCase;

    public EntregaController(IEntregaUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public EntregaResponseDTO crear(@RequestBody EntregaRequestDTO dto) {
        Entrega e = new Entrega();

        Ruta r = new Ruta();
        r.setIdRuta(dto.idRuta);
        e.setRuta(r);

        Pedido p = new Pedido();
        p.setIdPedido(dto.idPedido);
        e.setPedido(p);

        e.setHoraEntrega(new Date());
        e.setObservaciones(dto.observaciones);
        e.setEvidenciaFoto(dto.evidenciaFoto);

        return toResponse(useCase.crear(e));
    }

    @GetMapping
    public List<EntregaResponseDTO> listar() {
        return useCase.listar().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public EntregaResponseDTO obtener(@PathVariable int id) {
        return toResponse(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        useCase.eliminar(id);
    }

    private EntregaResponseDTO toResponse(Entrega e) {
        EntregaResponseDTO r = new EntregaResponseDTO();
        r.idEntrega = e.getIdEntrega();
        r.idRuta = (e.getRuta() != null) ? e.getRuta().getIdRuta() : 0;
        r.idPedido = (e.getPedido() != null) ? e.getPedido().getIdPedido() : 0;
        r.horaEntrega = e.getHoraEntrega();
        r.observaciones = e.getObservaciones();
        r.evidenciaFoto = e.getEvidenciaFoto();
        return r;
    }
}
