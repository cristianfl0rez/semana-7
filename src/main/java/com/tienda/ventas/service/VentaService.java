package com.tienda.ventas.service;

import com.tienda.ventas.dto.ItemVentaRequest;
import com.tienda.ventas.dto.ReporteProductoResponse;
import com.tienda.ventas.dto.VentaRequest;
import com.tienda.ventas.model.DetalleVenta;
import com.tienda.ventas.model.Producto;
import com.tienda.ventas.model.Venta;
import com.tienda.ventas.repository.DetalleVentaRepository;
import com.tienda.ventas.repository.ProductoRepository;
import com.tienda.ventas.repository.ReporteProductoProjection;
import com.tienda.ventas.repository.VentaRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final DetalleVentaRepository detalleVentaRepository;

    public VentaService(VentaRepository ventaRepository,
                        ProductoRepository productoRepository,
                        DetalleVentaRepository detalleVentaRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
        this.detalleVentaRepository = detalleVentaRepository;
    }

    @Transactional
    public Venta registrarVenta(VentaRequest request) {
        Venta venta = new Venta();
        venta.setFechaHora(LocalDateTime.now());
        Venta ventaGuardada = ventaRepository.save(venta);

        for (ItemVentaRequest item : request.items()) {
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new NoSuchElementException("Producto no encontrado: " + item.productoId()));

            DetalleVenta detalle = new DetalleVenta();
            detalle.setVenta(ventaGuardada);
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalleVentaRepository.save(detalle);
        }

        return ventaGuardada;
    }

    @Transactional(readOnly = true)
    public List<ReporteProductoResponse> obtenerReportePorFecha(LocalDate fecha) {
        List<ReporteProductoProjection> filas = detalleVentaRepository.obtenerReportePorFecha(fecha);
        return filas.stream()
                .map(fila -> new ReporteProductoResponse(
                        fila.getProductoId(),
                        fila.getNombreProducto(),
                        fila.getCantidadVendida(),
                        fila.getMontoTotal()))
                .toList();
    }
}
