package com.uisrael.dulceFac.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IDetallePedidoUseCase;
import com.uisrael.dulceFac.dominio.entidades.DetallePedido;
import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.dominio.entidades.Producto;
import com.uisrael.dulceFac.presentacion.dto.request.DetallePedidoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.DetallePedidoResponseDTO;

@RestController
@RequestMapping("/api/detalles-pedido")
public class DetallePedidoController {

    private final IDetallePedidoUseCase useCase;

    public DetallePedidoController(IDetallePedidoUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public DetallePedidoResponseDTO crear(@RequestBody DetallePedidoRequestDTO dto) {
        DetallePedido d = new DetallePedido();

        Pedido p = new Pedido();
        p.setIdPedido(dto.idPedido);
        d.setPedido(p);

        Producto pr = new Producto();
        pr.setIdProducto(dto.idProducto);
        d.setProducto(pr);

        d.setCantidad(dto.cantidad);
        d.setPrecioUnitario(dto.precioUnitario);
        d.setSubtotal(dto.subtotal);

        return toResponse(useCase.crear(d));
    }

    @GetMapping
    public List<DetallePedidoResponseDTO> listar() {
        return useCase.listar().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public DetallePedidoResponseDTO obtener(@PathVariable int id) {
        return toResponse(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        useCase.eliminar(id);
    }

    private DetallePedidoResponseDTO toResponse(DetallePedido d) {
        DetallePedidoResponseDTO r = new DetallePedidoResponseDTO();
        r.idDetalle = d.getIdDetalle();
        r.idPedido = (d.getPedido() != null) ? d.getPedido().getIdPedido() : 0;
        r.idProducto = (d.getProducto() != null) ? d.getProducto().getIdProducto() : 0;
        r.cantidad = d.getCantidad();
        r.precioUnitario = d.getPrecioUnitario();
        r.subtotal = d.getSubtotal();
        return r;
    }
}
