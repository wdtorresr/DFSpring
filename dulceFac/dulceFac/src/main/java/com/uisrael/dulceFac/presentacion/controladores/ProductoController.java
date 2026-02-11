package com.uisrael.dulceFac.presentacion.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IProductoUseCase;
import com.uisrael.dulceFac.dominio.entidades.Producto;
import com.uisrael.dulceFac.presentacion.dto.request.ProductoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.ProductoResponseDTO;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final IProductoUseCase useCase;

    public ProductoController(IProductoUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ProductoResponseDTO crear(@RequestBody ProductoRequestDTO dto) {
        Producto p = new Producto();
        p.setNombre(dto.nombre);
        p.setCategoria(dto.categoria);
        p.setPrecioMayorista(dto.precioMayorista);
        p.setPrecioMinorista(dto.precioMinorista);
        p.setStock(dto.stock);
        p.setStockMinimo(dto.stockMinimo);
        p.setActivo(dto.activo);

        return toResponse(useCase.crear(p));
    }

    @GetMapping
    public List<ProductoResponseDTO> listar() {
        return useCase.listar().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ProductoResponseDTO obtener(@PathVariable int id) {
        return toResponse(useCase.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        useCase.eliminar(id);
    }

    private ProductoResponseDTO toResponse(Producto p) {
        ProductoResponseDTO r = new ProductoResponseDTO();
        r.idProducto = p.getIdProducto();
        r.nombre = p.getNombre();
        r.categoria = p.getCategoria();
        r.precioMayorista = p.getPrecioMayorista();
        r.precioMinorista = p.getPrecioMinorista();
        r.stock = p.getStock();
        r.stockMinimo = p.getStockMinimo();
        r.activo = p.isActivo();
        return r;
    }
}
