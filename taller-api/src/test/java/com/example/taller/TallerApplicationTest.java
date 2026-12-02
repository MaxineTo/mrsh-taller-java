package com.example.taller;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class TallerApplicationTest {
    @Test void contextoArranca() {}
    @Test void operacionesProductos() {
        var controlador = new ProductoController();
        assertEquals(2, controlador.listar().size());
        assertEquals(200, controlador.buscar(1).getStatusCode().value());
        assertEquals(404, controlador.buscar(999).getStatusCode().value());
        var respuesta = controlador.crear(new ProductoController.NuevoProducto("Regla"));
        assertEquals(201, respuesta.getStatusCode().value());
        assertEquals("Regla", respuesta.getBody().nombre());
        assertEquals(3, controlador.listar().size());
        assertEquals(400, controlador.crear(new ProductoController.NuevoProducto(" ")).getStatusCode().value());
    }
}
