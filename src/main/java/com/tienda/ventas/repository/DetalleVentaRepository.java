package com.tienda.ventas.repository;

import com.tienda.ventas.model.DetalleVenta;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    @Query(value = """
            SELECT
                p.id AS productoId,
                p.nombre AS nombreProducto,
                SUM(dv.cantidad) AS cantidadVendida,
                SUM(dv.cantidad * dv.precio_unitario) AS montoTotal
            FROM detalle_ventas dv
            JOIN productos p ON p.id = dv.producto_id
            JOIN ventas v ON v.id = dv.venta_id
            WHERE DATE(v.fecha_hora) = :fecha
            GROUP BY p.id, p.nombre
            ORDER BY cantidadVendida DESC
            """, nativeQuery = true)
    List<ReporteProductoProjection> obtenerReportePorFecha(@Param("fecha") LocalDate fecha);
}
