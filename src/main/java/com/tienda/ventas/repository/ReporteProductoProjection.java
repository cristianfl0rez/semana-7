package com.tienda.ventas.repository;

import java.math.BigDecimal;

public interface ReporteProductoProjection {
    Long getProductoId();

    String getNombreProducto();

    Long getCantidadVendida();

    BigDecimal getMontoTotal();
}
