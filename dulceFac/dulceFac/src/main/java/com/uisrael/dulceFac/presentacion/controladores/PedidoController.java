package com.uisrael.dulceFac.presentacion.controladores;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IPedidoUseCase;
import com.uisrael.dulceFac.dominio.entidades.Cliente;
import com.uisrael.dulceFac.dominio.entidades.DetallePedido;
import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.dominio.entidades.Producto;
import com.uisrael.dulceFac.presentacion.dto.request.PedidoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.request.DetallePedidoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.PedidoResponseDTO;
import com.uisrael.dulceFac.presentacion.mapeadores.IPedidoDtoMapper;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final IPedidoUseCase useCase;
    private final IPedidoDtoMapper mapper;

    public PedidoController(IPedidoUseCase useCase, IPedidoDtoMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    public PedidoResponseDTO crear(@RequestBody PedidoRequestDTO dto) {

        // 1) MapStruct convierte lo básico
        Pedido pedido = mapper.toDomain(dto);

        // 2) Campos que NO puede armar MapStruct por ser relaciones / ids
        // Cliente desde idCliente
        Cliente c = new Cliente();
        c.setIdCliente(dto.getIdCliente());
        pedido.setCliente(c);

        // fechaPedido (tu DTO no la trae, así que la seteamos)
        pedido.setFechaPedido(new Date());

        // 3) Detalles: tu DTO ahora es List<DetallePedidoRequestDTO>
        List<DetallePedido> detalles = new ArrayList<>();
        if (dto.getDetalles() != null) {
            for (DetallePedidoRequestDTO d : dto.getDetalles()) {

                DetallePedido det = new DetallePedido();

                // relación con el pedido
                det.setPedido(pedido);

                // producto desde idProducto
                Producto p = new Producto();
                p.setIdProducto(d.getIdProducto());
                det.setProducto(p);

                det.setCantidad(d.getCantidad());
                det.setPrecioUnitario(d.getPrecioUnitario());
                det.setSubtotal(d.getSubtotal());

                detalles.add(det);
            }
        }
        pedido.setDetalles(detalles);

        // 4) Guardar
        Pedido creado = useCase.crear(pedido);

        // 5) Response usando tu mapper (no modifico tu ResponseDTO)
        return mapper.toResponseDto(creado);
    }

    @GetMapping
    public List<PedidoResponseDTO> listar() {
        return useCase.listar().stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @GetMapping("/{id}")
    public PedidoResponseDTO obtener(@PathVariable int id) {
        return mapper.toResponseDto(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        useCase.eliminar(id);
    }
}
