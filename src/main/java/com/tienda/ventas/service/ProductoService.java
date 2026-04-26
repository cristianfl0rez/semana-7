package com.tienda.ventas.service;

import com.tienda.ventas.dto.ProductoRequest;
import com.tienda.ventas.model.Producto;
import com.tienda.ventas.repository.ProductoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public Producto crearProducto(ProductoRequest request) {
        Producto producto = new Producto();
        producto.setNombre(request.nombre().trim());
        producto.setPrecio(request.precio());
        return productoRepository.save(producto);
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
}
