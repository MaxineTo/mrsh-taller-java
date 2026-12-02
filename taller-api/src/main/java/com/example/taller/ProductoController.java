package com.example.taller;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    public record Producto(long id, String nombre) {}
    public record NuevoProducto(String nombre) {}
    private final AtomicLong secuencia = new AtomicLong(2);
    private final Map<Long, Producto> productos = new ConcurrentSkipListMap<>(Map.of(
        1L, new Producto(1, "Cuaderno"), 2L, new Producto(2, "Lapiz")));

    @GetMapping
    public List<Producto> listar() { return List.copyOf(productos.values()); }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscar(@PathVariable("id") long id) {
        return ResponseEntity.of(java.util.Optional.ofNullable(productos.get(id)));
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody NuevoProducto entrada) {
        if (entrada.nombre() == null || entrada.nombre().isBlank()) return ResponseEntity.badRequest().build();
        long id = secuencia.incrementAndGet();
        Producto producto = new Producto(id, entrada.nombre().strip());
        productos.put(id, producto);
        return ResponseEntity.status(201).body(producto);
    }
}
