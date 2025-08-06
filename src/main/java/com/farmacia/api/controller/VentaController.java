package com.farmacia.api.controller;

import com.farmacia.api.model.Producto;
import com.farmacia.api.model.Venta;
import com.farmacia.api.repository.ProductoRepository;
import com.farmacia.api.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public List<Venta> getAll() {
        return ventaRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Venta> create(@RequestBody Venta venta) {
        // Si no trae fecha, poner la fecha actual
        if (venta.getFecha() == null) {
            venta.setFecha(LocalDateTime.now());
        }

        // Obtener IDs de los productos y buscarlos en la base de datos
        List<Long> ids = venta.getProductos().stream()
                .map(Producto::getId)
                .toList();

        List<Producto> productos = productoRepository.findAllById(ids);

        // Validar que se encontraron todos los productos
        if (productos.size() != ids.size()) {
            return ResponseEntity.badRequest().build();
        }

        // Asignar productos reales a la venta
        venta.setProductos(productos);

        Venta ventaGuardada = ventaRepository.save(venta);

        return ResponseEntity
                .created(URI.create("/api/ventas/" + ventaGuardada.getId()))
                .body(ventaGuardada);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> getById(@PathVariable Long id) {
        return ventaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return ventaRepository.findById(id).map(venta -> {
            ventaRepository.delete(venta);
            return ResponseEntity.ok().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }
}

