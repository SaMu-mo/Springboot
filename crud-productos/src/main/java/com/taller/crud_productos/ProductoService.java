package com.taller.crud_productos;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    // Aquí se guardan los productos en memoria
    private List<Producto> productos = new ArrayList<>();

    // Listar todos
    public List<Producto> listarTodos() {
        return productos;
    }

    // Buscar por código
    public Optional<Producto> buscarPorCodigo(String codigo) {
        return productos.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst();
    }

    // Crear
    public Producto crear(Producto producto) {
        productos.add(producto);
        return producto;
    }

    // Actualizar
    public Optional<Producto> actualizar(String codigo, Producto nuevo) {
        Optional<Producto> existente = buscarPorCodigo(codigo);
        if (existente.isPresent()) {
            Producto p = existente.get();
            p.setNombre(nuevo.getNombre());
            p.setPrecio(nuevo.getPrecio());
            p.setStock(nuevo.getStock()); // Agregado a mano
            return Optional.of(p);
        }
        return Optional.empty();
    }

    // Eliminar
    public boolean eliminar(String codigo) {
        return productos.removeIf(p -> p.getCodigo().equals(codigo));
    }
}