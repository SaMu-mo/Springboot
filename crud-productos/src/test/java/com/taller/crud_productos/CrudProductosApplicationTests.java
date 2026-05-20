package com.taller.crud_productos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class ProductoServiceTest {

	//Cambiar las instancias
	
    private ProductoService service;

    @BeforeEach
    void setUp() {
        service = new ProductoService();
    }

    @Test
    void testCrearProducto() {
        Producto p = new Producto("P001", "Laptop", 1500.0, 10);
        service.crear(p);
        assertEquals(1, service.listarTodos().size());
    }

    @Test
    void testBuscarPorCodigo() {
        service.crear(new Producto("P001", "Laptop", 1500.0, 10));
        Optional<Producto> resultado = service.buscarPorCodigo("P001");
        assertTrue(resultado.isPresent());
        assertEquals("Laptop", resultado.get().getNombre());
    }

    @Test
    
    void testActualizar() {
        service.crear(new Producto("P001", "Laptop", 1500.0, 10));
        service.actualizar("P001", new Producto("P001", "Laptop Gamer", 2000.0, 15));
        Optional<Producto> resultado = service.buscarPorCodigo("P001");
        assertEquals("Laptop Gamer", resultado.get().getNombre());
    }

    @Test
    void testEliminar() {
        service.crear(new Producto("P001", "Laptop", 1500.0, 10));
        service.eliminar("P001");
        assertEquals(0, service.listarTodos().size());
    }

    @Test
    void testProductoNoExiste() {
        Optional<Producto> resultado = service.buscarPorCodigo("X999");
        assertFalse(resultado.isPresent());
    }
}