package com.taller.crud_productos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // GET /productos
    @GetMapping
    public List<Producto> listarTodos() {
        return productoService.listarTodos();
    }

    // GET /productos/{codigo}
    @GetMapping("/{codigo}")
    public ResponseEntity<Producto> buscarPorCodigo(@PathVariable String codigo) {
        Optional<Producto> producto = productoService.buscarPorCodigo(codigo);
        return producto.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    // POST /productos
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        Producto nuevo = productoService.crear(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // PUT /productos/{codigo}
    @PutMapping("/{codigo}")
    public ResponseEntity<Producto> actualizar(@PathVariable String codigo,
                                               @RequestBody Producto producto) {
        Optional<Producto> actualizado = productoService.actualizar(codigo, producto);
        return actualizado.map(ResponseEntity::ok)
                          .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /productos/{codigo}
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> eliminar(@PathVariable String codigo) {
        boolean eliminado = productoService.eliminar(codigo);
        return eliminado ? ResponseEntity.noContent().build()
                        : ResponseEntity.notFound().build();
    }
}